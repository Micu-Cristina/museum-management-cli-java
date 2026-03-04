package org.example;

import java.util.List;

// AddEventCommand class implementing the Command interface
public class AddEventCommand implements Command {
    // Attribute holding the museum associated with the event
    private final Museum museum;
    // Attribute holding the event message
    private final String eventMessage;
    // List of groups associated with the museum
    private final List<Group> groups;

    // Constructor initializing command attributes
    public AddEventCommand(Museum museum, String eventMessage, List<Group> groups) {
        this.museum = museum;
        this.eventMessage = eventMessage;
        this.groups = groups;
    }

    // Override execute() method from Command interface
    @Override
    public void execute() {
        // Iterate through the list of groups associated with the museum
        for (Group group : groups) {
            // Check if the group belongs to the museum and has an assigned guide
            if (group.getMuseumCode() != null && group.getMuseumCode().longValue() == museum.getCode() && group.getGuide() != null) {
                // If group has a guide, print message to guide
                System.out.println("To: " + group.getGuide().getEmail() + " ## Message: " + eventMessage);
            }
        }
    }
}
