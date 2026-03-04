package org.example;

// Student class extending Person
public class Student extends Person {
    // Attribute storing student's school name
    private final String school;
    // Attribute storing student's study year
    private final int studyYear;

    // Student constructor initializing inherited and specific attributes
    public Student(String surname, String name, String role, String school, int studyYear) {
        super(surname, name, role);
        this.school = school;
        this.studyYear = studyYear;
    }

    // Returns student's school name
    public String getSchool() {
        return school;
    }

    // Returns student's study year
    public int getStudyYear() {
        return studyYear;
    }

    // Override toString to display student information
    @Override
    public String toString() {
        return "surname=" + getSurname() +
                ", name=" + getName() +
                ", role=" + getRole() +
                ", age=" + (getAge() != null ? getAge() : "null") +
                ", email=" + (getEmail() != null ? getEmail() : "null") +
                ", school=" + school +
                ", studyYear=" + studyYear;
    }

}
