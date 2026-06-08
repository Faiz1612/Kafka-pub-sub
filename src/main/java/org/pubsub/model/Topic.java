package org.pubsub.model;

import java.util.List;
import java.util.UUID;

public class Topic {
    String id;
    String name;
    List<Partition> partitions;

    public Topic(String name, List<Partition> partitions) {
        this.name = name;
        this.partitions = partitions;
        this.id = UUID.randomUUID().toString();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<Partition> getPartitions() {
        return partitions;
    }
}
