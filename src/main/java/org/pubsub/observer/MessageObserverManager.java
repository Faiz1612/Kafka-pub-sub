package org.pubsub.observer;

import org.pubsub.model.Message;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class MessageObserverManager {
    ConcurrentHashMap<String, CopyOnWriteArrayList<MessageObserver>> observersMap;
    static volatile MessageObserverManager singletonManager;
    private MessageObserverManager() {
        this.observersMap = new ConcurrentHashMap<>();
    }

    public static MessageObserverManager getObserverInstance() {
        if(singletonManager == null) {
            synchronized (MessageObserverManager.class) {
                if(singletonManager == null) {
                    singletonManager = new MessageObserverManager();
                }
            }
        }
        return singletonManager;
    }

    public void addObserver(String topicId, String partitionId, MessageObserver messageObserver) {
        String key = topicId + "#" + partitionId;
        observersMap.computeIfAbsent(key, k-> new CopyOnWriteArrayList<>()).add(messageObserver);
    }

    public void removeObserver(String topicId, String partitionId, MessageObserver messageObserver) {
        String key = topicId + "#" + partitionId;
        observersMap.get(key).remove(messageObserver);
    }

    public void notify(String topicId, String partitionId, Message message) {
        String key = topicId + "#" + partitionId;
        observersMap.get(key).forEach(observer -> observer.execute(message));
    }
}
