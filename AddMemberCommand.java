package org.example;

// AddMemberCommand class implementing the Command interface
public class AddMemberCommand implements Command {
    // Final variable for group
    private final Group group;
    // Final variable for member
    private final Person member;

    // AddMemberCommand constructor
    public AddMemberCommand(Group group, Person member) {
        // Initialize group with the received parameter object
        this.group = group;
        // Initialize member with the received parameter object
        this.member = member;
    }

    // Override execute() method defined in Command interface
    @Override
    public void execute() {
        // Attempt to add member to group using methodAddMember()
        if (!group.addMember(member)) {
            // Print debug message if member already exists in group
            System.out.println("DEBUG: Member " + member.getSurname() + " " + member.getName() + " already exists.");
        } else {
            // Print debug message if member was added successfully
            System.out.println("DEBUG: Member " + member.getSurname() + " " + member.getName() + " was added successfully.");
        }
    }
}
