package org.pubsub.model;

public class PartitionOffset {
    String partitionId;

    public Integer getOffset() {
        return offset;
    }

    public void setOffset(Integer offset) {
        this.offset = offset;
    }

    public String getPartitionId() {
        return partitionId;
    }

    public void setPartitionId(String partitionId) {
        this.partitionId = partitionId;
    }

    Integer offset;

    public PartitionOffset(String partitionId) {
        this.partitionId = partitionId;
        this.offset = 0;
    }
}
