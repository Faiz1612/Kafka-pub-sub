package org.pubsub.observer;

import org.pubsub.model.Message;

public interface MessageObserver {
    void execute(Message message);
}
