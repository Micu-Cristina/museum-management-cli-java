package org.example;

public class GuideTypeException extends RuntimeException {
    public GuideTypeException() {
        super("GuideTypeException: Guide must be a professor.");
    }
}
