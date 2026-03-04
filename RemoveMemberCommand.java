package org.example;

// RemoveMemberCommand class implementing the Command interface
public class RemoveMemberCommand implements Command {
    // Final variables for the group and member to be removed
    private final Group group;
    private final Person member;

    // Class constructor
    public RemoveMemberCommand(Group group, Person member) {
        this.group = group;
        this.member = member;
    }

    // Override execute() method defined in Command interface
    @Override
    public void execute() {
        // Check if the member does not exist in the group's member list
        if (!group.getMembers().contains(member)) {
            // If member is not found, throw PersonNotExistsException
            throw new PersonNotExistsException();
        }
        // Remove member from group using the corresponding method
        group.removeMember(member);
        // Print message confirming member removal
        System.out.println("Member removed: " + member.getName());
    }
}
