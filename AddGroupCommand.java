package org.example;

// AddGroupCommand class implementing the Command interface
public class AddGroupCommand implements Command {
    // Final variable for database
    private final Database database;
    // Final variable for group
    private final Group group;

    // AddGroupCommand constructor
    public AddGroupCommand(Database database, Group group) {
        // Initialize database with the received parameter object
        this.database = database;
        // Initialize group with the received parameter object
        this.group = group;
    }

    // Override execute() method defined in Command interface
    @Override
    public void execute() {
        // Check if the museum associated with the group exists in the database
        if (database.getMuseumsSet().stream().noneMatch(m -> m.getCode() == group.getMuseumCode())) {
            // If museum does not exist, throw GroupNotExistsException
            throw new GroupNotExistsException();
        }
        // Add group to database
        database.addGroup(group);
        // Print console message confirming group addition
        System.out.println("Added group for museum " + group.getMuseumCode());
    }
}
