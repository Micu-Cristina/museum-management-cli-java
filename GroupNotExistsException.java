package org.example;

public class GroupNotExistsException extends RuntimeException {
    public GroupNotExistsException() {
        super("GroupNotExistsException: Group does not exist.");
    }
}
