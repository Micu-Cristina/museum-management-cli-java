package org.example;

// Observer interface to be implemented by classes that wish to be notified
public interface Observer {
    // Method to be called when a subject notifies the observers
    void update(String message);
}
