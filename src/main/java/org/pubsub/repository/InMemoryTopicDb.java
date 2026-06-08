package org.pubsub.repository;

import org.pubsub.model.Message;
import org.pubsub.model.Topic;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

public class InMemoryTopicDb implements TopicDb {
    ConcurrentHashMap<String, Topic> topicMap;
    ConcurrentHashMap<String, Object> topicLocks;
    ConcurrentHashMap<String, CopyOnWriteArrayList<Message>> messagesDb;
    ConcurrentHashMap<String, Integer> offsetMap;

    @Override
    public boolean addTopic(Topic topic) {
        topicMap.put(topic.getId(), topic);
        for (int i = 0; i < topic.getPartitions().size(); i++) {
            String key = topic.getId() + "#" + topic.getPartitions().get(i).getId();
            topicLocks.computeIfAbsent(key, _ -> new Object());
        }
        return true;
    }

    @Override
    public boolean addMessage(Message message) {
        String key = message.getTopicId() + "#" + message.getPartitionId();
        messagesDb.computeIfAbsent(key, _ -> new CopyOnWriteArrayList<>()).add(message);
        return true;
    }

    @Override
    public Object getPartitionLock(String topicId, String partitionId) {
        String key = topicId + "#" + partitionId;
        return topicLocks.get(key);
    }

    @Override
    public Topic getTopic(String topicId) {
        return topicMap.get(topicId);
    }

    @Override
    public int getNextOffset(String topicId, String partitionId, String subscriberId) {
        String key = topicId + "#" + partitionId + "#" + subscriberId;
        // in real kafka also only one consumer thread can read from kafka, so not making this thread safe
        offsetMap.put(key, offsetMap.getOrDefault(key, -1) + 1);
        return offsetMap.get(key);
    }
}
