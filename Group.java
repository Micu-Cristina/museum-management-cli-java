package org.example;

import java.util.Objects;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.ArrayList;

// Group class managing a group of people visiting a museum
public class Group {
    // Set to hold group members, without duplicates
    private final Set<Person> members;

    // Reference to the group's guide
    private Professor guide;

    // Museum code associated with the group
    private final Integer museumCode;

    // Group visit schedule
    private final String timetable;

    // Constructor initializes museum code and visit schedule
    public Group(Integer museumCode, String timetable) {
        this.members = new HashSet<>();
        this.museumCode = museumCode;
        this.timetable = timetable;
    }

    // Set a guide for the group
    public void addGuide(Professor guide) {
        if (this.guide != null) {
            System.out.println("DEBUG: Guide " + this.guide.getName() + " is already set for this group.");
            throw new GuideExistsException();
        }
        this.guide = guide;
    }

    // Add a member to the group, checking if already exists
    public boolean addMember(Person member) {
        boolean added = members.add(member);
        if (!added) {
            System.out.println("DEBUG: Member " + member.getSurname() + " " + member.getName() + " is already in group.");
        }
        return added;
    }

    // Remove a member from the group
    public boolean removeMember(Person member) {
        boolean removed = members.remove(member);
        if (!removed) {
            System.out.println("DEBUG: Member " + member.getSurname() + " " + member.getName() + " was NOT found in group.");
        }
        return removed;
    }

    // Clear the guide associated with the group
    public void resetGuide() {
        this.guide = null;
    }

    // Return the list of group members
    public List<Person> getMembers() {
        return new ArrayList<>(members);
    }

    // Return the group's guide
    public Professor getGuide() {
        return guide;
    }

    // Return the museum code associated with the group
    public Integer getMuseumCode() {
        return museumCode;
    }

    // Return the group's visit schedule
    public String getTimetable() {
        return timetable;
    }

    // Override toString to display group information
    @Override
    public String toString() {
        return "Group{museumCode=" + museumCode +
                ", timetable='" + timetable + "'" +
                ", guide=" + (guide != null ? guide.getName() : "None") +
                ", members=" + members.size() + " members}";
    }

    // Override equals to compare groups by museum code and schedule
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Group group = (Group) obj;
        return museumCode.equals(group.museumCode) &&
                timetable.equals(group.timetable);
    }

    // Override hashCode to generate a unique code for each group
    @Override
    public int hashCode() {
        return Objects.hash(museumCode, timetable);
    }
}
