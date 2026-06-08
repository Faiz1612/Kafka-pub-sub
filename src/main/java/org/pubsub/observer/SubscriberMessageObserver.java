package org.pubsub.observer;

import org.pubsub.model.Message;
import org.pubsub.repository.TopicDb;

public class SubscriberMessageObserver implements MessageObserver {
    String subscriberId;
    TopicDb topicDb;

    public SubscriberMessageObserver(String subscriberId, TopicDb topicDb) {
        this.subscriberId = subscriberId;
        this.topicDb = topicDb;
    }

    @Override
    public void execute(Message message) {
        // get next offset from Db;
        int nextOffset = topicDb.getNextOffset(message.getTopicId(), message.getPartitionId(), this.subscriberId);
        // process message accordingly or use offset to relay data
    }
}
