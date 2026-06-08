package org.pubsub.model;

public class Message {
    Object content;
    String topicId;
    String partitionId;
    String messageId;

    public Object getContent() {
        return content;
    }

    public String getTopicId() {
        return topicId;
    }

    public String getPartitionId() {
        return partitionId;
    }

    public String getMessageId() {
        return messageId;
    }

    public Message(Object content, String topicId, String partitionId, String messageId) {
        this.content = content;
        this.topicId = topicId;
        this.partitionId = partitionId;
        this.messageId = messageId;
    }
}
