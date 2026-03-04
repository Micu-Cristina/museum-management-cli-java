package org.example;

// Subject interface for implementing the Observer pattern

public interface Subject {
    // Method for adding an observer to the observers list
    void addObserver(Observer observer);
    // Method for removing an observer from the observers list
    void removeObserver(Observer observer);
    // Method for notifying all observers with a message
    void notifyObservers(String message);
}
