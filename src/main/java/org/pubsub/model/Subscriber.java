package org.pubsub.model;

import java.util.List;

public class Subscriber {
    String subscriberId;

    public List<PartitionOffset> getPartitionOffsets() {
        return partitionOffsets;
    }

    public String getSubscriberId() {
        return subscriberId;
    }

    List<PartitionOffset> partitionOffsets;

    public Subscriber(String subscriberId) {
        this.subscriberId = subscriberId;
    }
}
