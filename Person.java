package org.example;

import java.util.Objects;

// Person class representing a generic person
public class Person {
    // Person's surname
    private final String surname;
    // Person's first name
    private final String name;
    // Person's role (student, professor, etc.)
    private final String role;
    // Optional attribute storing person's age
    private Integer age;
    // Optional attribute storing person's email
    private String email;
    // Optional attribute storing school where person is active
    private String school;
    // Optional attribute indicating person's study year or experience
    private Integer studyYearOrExperience;

    // Constructor for initializing essential attributes
    public Person(String surname, String name, String role) {
        this.surname = surname;
        this.name = name;
        this.role = role;
    }

    // Returns person's surname
    public String getSurname() {
        return surname;
    }

    // Returns person's first name
    public String getName() {
        return name;
    }

    // Returns person's role
    public String getRole() {
        return role;
    }

    // Returns person's age
    public Integer getAge() {
        return age;
    }

    // Returns person's email
    public String getEmail() {
        return email;
    }

    // Returns school where person is active
    public String getSchool() {
        return school;
    }

    // Returns person's study year or experience
    public Integer getStudyYearOrExperience() {
        return studyYearOrExperience;
    }

    // Sets person's age
    public void setAge(Integer age) {
        this.age = age;
    }

    // Sets person's email
    public void setEmail(String email) {
        this.email = email;
    }

    // Sets school where person is active
    public void setSchool(String school) {
        this.school = school;
    }

    // Sets person's study year or experience
    public void setStudyYearOrExperience(Integer studyYearOrExperience) {
        this.studyYearOrExperience = studyYearOrExperience;
    }

    // Override equals for comparing Person objects
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Person person = (Person) obj;
        return Objects.equals(surname, person.surname) &&
                Objects.equals(name, person.name) &&
                Objects.equals(role, person.role) &&
                Objects.equals(age, person.age) &&
                Objects.equals(email, person.email == null ? "" : person.email) &&
                Objects.equals(school, person.school == null ? "" : person.school) &&
                Objects.equals(studyYearOrExperience, person.studyYearOrExperience);
    }

    // Override hashCode to ensure correct object comparison
    @Override
    public int hashCode() {
        return Objects.hash(surname, name, role, age,
                email == null ? "" : email,
                school == null ? "" : school,
                studyYearOrExperience);
    }

    // Override toString to display person information
    @Override
    public String toString() {
        return "Person{name='" + name + "', role='" + role + "'" +
                (age != null ? ", age=" + age : "") +
                (email != null ? ", email='" + email + "'" : "") +
                (school != null ? ", school='" + school + "'" : "") +
                (studyYearOrExperience != null ? ", studyYearOrExperience=" + studyYearOrExperience : "") +
                "}";
    }
}
