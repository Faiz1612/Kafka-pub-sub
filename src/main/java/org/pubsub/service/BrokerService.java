package org.pubsub.service;

import org.pubsub.dto.MessageRequest;
import org.pubsub.dto.TopicRequest;
import org.pubsub.model.*;
import org.pubsub.observer.MessageObserverManager;
import org.pubsub.observer.SubscriberMessageObserver;
import org.pubsub.repository.TopicDb;
import org.pubsub.strategy.SubscriberAssignmentStrategy;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class BrokerService {
    TopicDb topicDb;
    MessageObserverManager messageObserverManager = MessageObserverManager.getObserverInstance();
    SubscriberAssignmentStrategy subscriberAssignmentStrategy;
    ExecutorService executorService;

    public BrokerService(TopicDb topicDb, MessageObserverManager messageObserverManager,
                         SubscriberAssignmentStrategy subscriberAssignmentStrategy) {
        this.topicDb = topicDb;
        this.messageObserverManager = messageObserverManager;
        this.subscriberAssignmentStrategy = subscriberAssignmentStrategy;
        this.executorService = Executors.newFixedThreadPool(10);
    }

    public Topic createTopic(TopicRequest topicRequest) {
        List<Partition> partitions = new ArrayList<>();
        for(int i = 0; i < topicRequest.getNumberOfPartitions(); i++) {
            partitions.add(new Partition(UUID.randomUUID().toString()));
        }

        Topic topic = new Topic(topicRequest.getName(), partitions);
        if(topicDb.addTopic(topic)) {
            return topic;
        }

        throw new RuntimeException("failed to create new topic");
    }

    public boolean addMessage(MessageRequest request) {
        String topicId = request.getTopicId();
        String partitionId = null;
        if(partitionId == null) {
            Topic topic = topicDb.getTopic(topicId);
            int size = topic.getPartitions().size();
            Random random = new Random();
            int idx = random.nextInt()%size;
            partitionId = topic.getPartitions().get(idx).getId();
        } else {
            partitionId = request.getPartitionId();
        }
        synchronized (topicDb.getPartitionLock(topicId, partitionId)) {
            Message message = new Message(request.getContent(), topicId, partitionId, UUID.randomUUID().toString());
            boolean added = topicDb.addMessage(message);
            if(!added) {
                throw new RuntimeException("unable to add message in partition");
            }
            String finalPartitionId = partitionId;
            executorService.execute(() -> messageObserverManager.notify(topicId, finalPartitionId, message));
            return true;
        }
    }

    public SubscriberGroup createSubscriberGroup(String topicId, int numberOfSubscribers) {
        List<Subscriber> subscribers = new ArrayList<>();
        for(int i = 0; i < numberOfSubscribers; i++) {
            subscribers.add(new Subscriber(UUID.randomUUID().toString()));
        }

        SubscriberGroup subscriberGroup = new SubscriberGroup(UUID.randomUUID().toString(), topicId, subscribers);
        subscriberGroup.setSubscribers(subscriberAssignmentStrategy.assignSubscriberToTopic(topicId, subscribers));

        subscriberGroup.getSubscribers()
                .forEach(subscriber -> subscriber.getPartitionOffsets()
                        .forEach(partitionOffset ->
                                messageObserverManager.addObserver(topicId, partitionOffset.getPartitionId(),
                new SubscriberMessageObserver(subscriber.getSubscriberId(), topicDb))));

        return subscriberGroup;
    }
}
