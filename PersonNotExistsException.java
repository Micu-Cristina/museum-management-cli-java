package org.example;

public class PersonNotExistsException extends RuntimeException {
    public PersonNotExistsException() {
        super("PersonNotExistsException: Person was not found in the group.");
    }
}
