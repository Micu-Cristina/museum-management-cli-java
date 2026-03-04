package org.example;

// Professor class extending Person and implementing Observer interface
public class Professor extends Person implements Observer {
    private final int experience; // Professor's experience in years
    private final String school; // School where the professor works

    // Constructor for initializing professor attributes
    public Professor(String surname, String name, String role, int experience, String school) {
        super(surname, name, role);
        this.experience = experience;
        this.school = school;
    }

    // Returns professor's experience
    public int getExperience() {
        return experience;
    }

    // Returns professor's school
    public String getSchool() {
        return school;
    }

    // Implementation of update method from Observer interface
    @Override
    public void update(String message) {
        System.out.println("To: " + getEmail() + " ## " + message);
    }

    // Override toString to display professor information
    @Override
    public String toString() {
        return "surname=" + getSurname() +
                ", name=" + getName() +
                ", role=" + getRole() +
                ", age=" + (getAge() != null ? getAge() : "null") +
                ", email=" + (getEmail() != null ? getEmail() : "null") +
                ", school=" + school +
                ", experience=" + experience;
    }
}
