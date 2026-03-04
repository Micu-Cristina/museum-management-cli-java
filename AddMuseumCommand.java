package org.example;

// AddMuseumCommand class implementing the Command interface
public class AddMuseumCommand implements Command {
    // Final variable for database
    private final Database database;
    // Final variable for museum
    private final Museum museum;

    // AddMuseumCommand constructor
    public AddMuseumCommand(Database database, Museum museum) {
        // Initialize database with the received parameter object
        this.database = database;
        // Initialize museum with the received parameter object
        this.museum = museum;
    }

    // Override execute() method defined in Command interface
    @Override
    public void execute() {
        // Add museum to database using the corresponding method
        database.addMuseum(museum);
        // Print message to confirm museum addition
        System.out.println("Added museum: " + museum.getName());
    }
}
