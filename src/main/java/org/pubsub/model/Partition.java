package org.pubsub.model;

public class Partition {
    public Partition(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    String id;
}
