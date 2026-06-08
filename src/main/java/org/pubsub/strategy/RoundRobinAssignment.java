package org.pubsub.strategy;

import org.pubsub.model.PartitionOffset;
import org.pubsub.model.Subscriber;
import org.pubsub.model.Topic;
import org.pubsub.repository.TopicDb;

import java.util.List;

public class RoundRobinAssignment implements SubscriberAssignmentStrategy {
    TopicDb topicDb;
    public RoundRobinAssignment(TopicDb topicDb) {
        this.topicDb = topicDb;
    }

    @Override
    public List<Subscriber> assignSubscriberToTopic(String topicId, List<Subscriber> subscribers) {
        Topic topic = topicDb.getTopic(topicId);
        int partitionSize = topic.getPartitions().size();
        int subscriberIdx = 0, partitionIdx = 0;
        while(partitionIdx < partitionSize) {
            subscribers.get(subscriberIdx).getPartitionOffsets()
                    .add(new PartitionOffset(topic.getPartitions().get(partitionIdx).getId()));
            partitionIdx++;
            subscriberIdx = (subscriberIdx + 1)% subscribers.size();
        }

        return subscribers;
    }
}
