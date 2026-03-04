package org.example;

// RemoveGuideCommand class implementing the Command interface
public class RemoveGuideCommand implements Command {
    // Final variable for the group from which we remove the guide
    private final Group group;

    // Class constructor
    public RemoveGuideCommand(Group group) {
        this.group = group;
    }

    // Override execute() method defined in Command interface
    @Override
    public void execute() {
        // Check if the group does not have an associated guide
        if (group.getGuide() == null) {
            // If group has no guide, throw GroupNotExistsException
            throw new GroupNotExistsException();
        }
        // Reset the group's guide, removing it
        group.resetGuide();
        // Print message confirming guide removal
        System.out.println("Guide removed from group.");
    }
}
