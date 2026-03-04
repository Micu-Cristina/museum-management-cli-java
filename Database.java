package org.example;

import java.util.HashSet;
import java.util.Set;

// Database class implementing Singleton pattern for a single instance across the application
public class Database {
    // Unique database instance
    private static Database instance;

    // Set containing all museums
    private final Set<Museum> museumsSet;

    // Set containing all groups
    private final Set<Group> groupSet;

    // Private constructor to prevent external instantiation
    private Database() {
        museumsSet = new HashSet<>();
        groupSet = new HashSet<>();
    }

    // Static method for obtaining the unique database instance
    public static Database getInstance() {
        if (instance == null) {
            instance = new Database();
        }
        return instance;
    }

    // Add a museum to the set
    public void addMuseum(Museum museum) {
        museumsSet.add(museum);
    }

    // Add multiple museums to the set
    public void addMuseums(Set<Museum> museums) {
        this.museumsSet.addAll(museums);
    }

    // Return the set of museums
    public Set<Museum> getMuseumsSet() {
        return museumsSet;
    }

    // Add a group to the set (remove first to avoid duplication)
    public void addGroup(Group group) {
        groupSet.remove(group);
        groupSet.add(group);
    }

    // Add multiple groups to the set
    public void addGroups(Set<Group> groups) {
        for (Group group : groups) {
            addGroup(group);
        }
    }

    // Return the set of groups
    public Set<Group> getGroupSet() {
        return groupSet;
    }

    // Reset the database by clearing all museums and groups
    public void resetDatabase() {
        System.out.println("Resetting database...");
        museumsSet.clear();
        groupSet.clear();
    }
}
