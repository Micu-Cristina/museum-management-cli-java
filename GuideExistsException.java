package org.example;

public class GuideExistsException extends RuntimeException {
    public GuideExistsException() {
        super("GuideExistsException: Guide already exists.");
    }
}
