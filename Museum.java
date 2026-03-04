package org.example;

import java.util.HashSet;
import java.util.Set;

// Museum class implementing the Subject interface to manage observers
public class Museum implements Subject {
    // Museum name
    private final String name;

    // Unique museum code
    private final long code;

    // Museum supervisor code
    private final long supervisorCode;

    // Museum location
    private final Location location;

    // Museum manager (can be null)
    private Person manager;

    // Museum founding year (can be null)
    private Integer foundingYear;

    // Museum phone number (can be null)
    private String phoneNumber;

    // Museum fax (can be null)
    private String fax;

    // Museum email address (can be null)
    private String email;

    // Museum URL (can be null)
    private String url;

    // Museum profile (can be null)
    private String profile;

    // List of museum observers
    private Set<Observer> observers = new HashSet<>();

    // Private constructor used by builder to initialize Museum object
    private Museum(Builder builder) {
        this.name = builder.name;
        this.code = builder.code;
        this.supervisorCode = builder.supervisorCode;
        this.location = builder.location;
        this.manager = builder.manager;
        this.foundingYear = builder.foundingYear;
        this.phoneNumber = builder.phoneNumber;
        this.fax = builder.fax;
        this.email = builder.email;
        this.url = builder.url;
        this.profile = builder.profile;
    }

    // Explicit Museum constructor with all attributes
    public Museum(String name, long code, long supervisorCode, Location location,
                  Person manager, Integer foundingYear, String phoneNumber, String fax,
                  String email, String url, String profile) {
        this.name = name;
        this.code = code;
        this.supervisorCode = supervisorCode;
        this.location = location;
        this.manager = manager;
        this.foundingYear = foundingYear;
        this.phoneNumber = phoneNumber;
        this.fax = fax;
        this.email = email;
        this.url = url;
        this.profile = profile;
    }

    // Minimal Museum constructor with only essential attributes
    public Museum(String name, long code, long supervisorCode, Location location) {
        this(name, code, supervisorCode, location, null, null, null, null, null, null, null);
    }

    // Inner Builder class for constructing Museum objects
    public static class Builder {
        private final String name;
        private final long code;
        private final long supervisorCode;
        private final Location location;

        private Person manager;
        private Integer foundingYear;
        private String phoneNumber;
        private String fax;
        private String email;
        private String url;
        private String profile;

        // Builder constructor with essential attributes
        public Builder(String name, long code, long supervisorCode, Location location) {
            this.name = name;
            this.code = code;
            this.supervisorCode = supervisorCode;
            this.location = location;
        }

        // Set museum manager
        public Builder setManager(Person manager) {
            this.manager = manager;
            return this;
        }

        // Set museum founding year
        public Builder setFoundingYear(Integer foundingYear) {
            this.foundingYear = foundingYear;
            return this;
        }

        // Set museum phone number
        public Builder setPhoneNumber(String phoneNumber) {
            this.phoneNumber = phoneNumber;
            return this;
        }

        // Set museum fax
        public Builder setFax(String fax) {
            this.fax = fax;
            return this;
        }

        // Set museum email
        public Builder setEmail(String email) {
            this.email = email;
            return this;
        }

        // Set museum URL
        public Builder setUrl(String url) {
            this.url = url;
            return this;
        }

        // Set museum profile
        public Builder setProfile(String profile) {
            this.profile = profile;
            return this;
        }

        // Build Museum object using the builder
        public Museum build() {
            return new Museum(this);
        }
    }

    // Add an observer
    @Override
    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    // Remove an observer
    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    // Notify all observers with a message
    @Override
    public void notifyObservers(String message) {
        for (Observer observer : observers) {
            observer.update(message);
        }
    }

    // Add an event and notify observers
    public void addEvent(String message) {
        String notification = "Message: " + name + " (" + code + ") " + message;
        System.out.println("Notifying guides: " + notification);
        notifyObservers(notification);
    }

    // Return museum name
    public String getName() {
        return name;
    }

    // Return museum code
    public long getCode() {
        return code;
    }

    // Return museum supervisor code
    public long getSupervisorCode() {
        return supervisorCode;
    }

    // Return museum location
    public Location getLocation() {
        return location;
    }

    // Return museum manager
    public Person getManager() {
        return manager;
    }

    // Return museum founding year
    public Integer getFoundingYear() {
        return foundingYear;
    }

    // Return museum phone number
    public String getPhoneNumber() {
        return phoneNumber;
    }

    // Return museum fax
    public String getFax() {
        return fax;
    }

    // Return museum email
    public String getEmail() {
        return email;
    }

    // Return museum URL
    public String getUrl() {
        return url;
    }

    // Return museum profile
    public String getProfile() {
        return profile;
    }

    // Return museum observers list
    public Set<Observer> getObservers() {
        return observers;
    }

    // Override toString to return a text representation of the museum
    @Override
    public String toString() {
        return "Museum{name='" + name + "', code=" + code +
                ", supervisorCode=" + supervisorCode +
                ", location=" + location +
                (manager != null ? ", manager=" + manager.getName() : "") +
                (foundingYear != null ? ", foundingYear=" + foundingYear : "") +
                (phoneNumber != null ? ", phoneNumber=" + phoneNumber : "") +
                (fax != null ? ", fax=" + fax : "") +
                (email != null ? ", email=" + email : "") +
                (url != null ? ", url=" + url : "") +
                (profile != null ? ", profile=" + profile : "") +
                "}";
    }
}
