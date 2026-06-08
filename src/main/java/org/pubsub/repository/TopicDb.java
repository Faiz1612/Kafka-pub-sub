package org.pubsub.repository;

import org.pubsub.model.Message;
import org.pubsub.model.Topic;

public interface TopicDb {
    boolean addTopic(Topic topic);
    boolean addMessage(Message message);
    Object getPartitionLock(String topicId, String partitionId);
    Topic getTopic(String topicId);
    int getNextOffset(String topicId, String partitionId, String subscriberId);
}
