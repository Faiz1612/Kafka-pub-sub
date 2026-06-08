package org.pubsub.model;

import java.util.List;

public class SubscriberGroup {
    String groupId;
    String topicId;

    public List<Subscriber> getSubscribers() {
        return subscribers;
    }

    public void setSubscribers(List<Subscriber> subscribers) {
        this.subscribers = subscribers;
    }

    public String getTopicId() {
        return topicId;
    }

    public void setTopicId(String topicId) {
        this.topicId = topicId;
    }

    public String getGroupId() {
        return groupId;
    }

    public void setGroupId(String groupId) {
        this.groupId = groupId;
    }

    List<Subscriber> subscribers;

    public SubscriberGroup(String groupId, String topicId, List<Subscriber> subscribers) {
        this.groupId = groupId;
        this.topicId = topicId;
        this.subscribers = subscribers;
    }
}
