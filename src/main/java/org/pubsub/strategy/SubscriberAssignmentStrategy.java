package org.pubsub.strategy;

import org.pubsub.model.Subscriber;

import java.util.List;

public interface SubscriberAssignmentStrategy {
    List<Subscriber> assignSubscriberToTopic(String topicId, List<Subscriber> subscribers);
}
