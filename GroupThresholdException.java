package org.example;

public class GroupThresholdException extends RuntimeException {
    public GroupThresholdException() {
        super("GroupThresholdException: Group cannot have more than 10 members.");
    }
}
