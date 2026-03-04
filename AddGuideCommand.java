package org.example;

// AddGuideCommand class implementing the Command interface
public class AddGuideCommand implements Command {
    // Final variable for group
    private final Group group;
    // Final variable for guide
    private final Professor guide;

    // AddGuideCommand constructor
    public AddGuideCommand(Group group, Professor guide) {
        // Initialize group with the received parameter object
        this.group = group;
        // Initialize guide with the received parameter object
        this.guide = guide;
    }

    // Override execute() method defined in Command interface
    @Override
    public void execute() {
        // Check if the group already has an associated guide
        if (group.getGuide() != null) {
            // Print debug message indicating that a guide already exists in the group
            System.out.println("DEBUG: Attempting to add a guide to a group that already has one: " + group.getGuide().getName());
            // Throw GuideExistsException if a guide already exists
            throw new GuideExistsException();
        }
        // Print debug message confirming guide addition to group
        System.out.println("DEBUG: Adding guide " + guide.getName() + " for group " + group.getMuseumCode() + " ## " + group.getTimetable());
        // Add guide to group
        group.addGuide(guide);
    }

}
