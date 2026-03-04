# Museum Management System

A Java application for managing museums, visitor groups, guides, and events. The system supports adding museums to a central database, organizing guided visits into groups, assigning professors as guides, and notifying guides about museum events through an Observer pattern implementation.

---

## Project Overview

This project implements a museum management system that processes input files to perform various operations. It reads from `.in` files, executes commands based on the file type (museums, groups, or events), and writes results to corresponding `.out` files. The application uses design patterns such as **Singleton** for the database, **Builder** for museum creation, **Command** for encapsulating operations, and **Observer** for event notifications to guides.

The system can be run in two modes. With two command-line arguments, it processes a single test file. With four arguments, it processes entire directories of museum, group, and event files in sequence.

---

## Detailed Class Documentation

### Person (`Person.java`)

The base class representing any individual in the system. It holds essential identity and contact information that can be extended by specialized subclasses.

**Attributes:**
- `surname` — The person's family name (final, set at construction)
- `name` — The person's first name (final)
- `role` — A string describing the person's role, e.g. student, professor, visitor (final)
- `age` — Optional integer for age (mutable)
- `email` — Optional email address (mutable)
- `school` — Optional school or institution name (mutable)
- `studyYearOrExperience` — Optional field for study year or years of experience (mutable)

**Constructor:** `Person(String surname, String name, String role)` — Initializes the three required identity fields.

**Methods:**
- `getSurname()` — Returns the person's surname
- `getName()` — Returns the person's first name
- `getRole()` — Returns the person's role
- `getAge()` — Returns age, or null if not set
- `getEmail()` — Returns email, or null if not set
- `getSchool()` — Returns school, or null if not set
- `getStudyYearOrExperience()` — Returns study year or experience, or null
- `setAge(Integer age)` — Sets the age
- `setEmail(String email)` — Sets the email
- `setSchool(String school)` — Sets the school
- `setStudyYearOrExperience(Integer value)` — Sets study year or experience
- `equals(Object obj)` — Compares two Person objects by all fields (treats null and empty string equivalently for email and school)
- `hashCode()` — Consistent with equals for use in HashSet and HashMap
- `toString()` — Returns a string like "Person{name='...', role='...', age=..., email='...', school='...', studyYearOrExperience=...}"

---

### Student (`Student.java`)

Extends `Person` to represent a student visiting the museum. Students have a fixed school and study year set at construction.

**Attributes:**
- `school` — The name of the student's school (final)
- `studyYear` — The current year of study, e.g. 1, 2, 3 (final)

**Constructor:** `Student(String surname, String name, String role, String school, int studyYear)` — Calls super with surname, name, role, and initializes school and study year.

**Methods:**
- `getSchool()` — Returns the school name
- `getStudyYear()` — Returns the study year
- `toString()` — Returns a formatted string with surname, name, role, age, email, school, and studyYear

---

### Professor (`Professor.java`)

Extends `Person` and implements the `Observer` interface. Professors can serve as museum guides and receive event notifications.

**Attributes:**
- `experience` — Years of teaching or professional experience (final)
- `school` — The institution where the professor works (final)

**Constructor:** `Professor(String surname, String name, String role, int experience, String school)` — Calls super with surname, name, role, and initializes experience and school.

**Methods:**
- `getExperience()` — Returns years of experience
- `getSchool()` — Returns the school name
- `update(String message)` — Implements Observer; prints "To: [email] ## [message]" to the console
- `toString()` — Returns a formatted string with all person and professor fields

---

### Location (`Location.java`)

Represents a geographic location with administrative and coordinate data. Used to store museum addresses.

**Attributes:**
- `county` — The county or region
- `sirutaCode` — SIRUTA locality code (Romanian administrative coding)
- `locality` — Name of the locality
- `adminUnit` — Administrative unit
- `address` — Street address
- `latitude` — Optional latitude (Integer, can be null)
- `longitude` — Optional longitude (Integer, can be null)

**Constructor:** `Location(String county, int sirutaCode, String locality, String adminUnit, String address, Integer latitude, Integer longitude)` — Initializes all seven fields.

**Methods:**
- `getCounty()`, `getSirutaCode()`, `getLocality()`, `getAdminUnit()`, `getAddress()`, `getLatitude()`, `getLongitude()` — Return the corresponding attribute
- `toString()` — Returns a compact string: "Location{county='...', locality='...', address='...'}"

---

### Museum (`Museum.java`)

Implements the `Subject` interface and represents a museum entity. Uses the **Builder** pattern for flexible construction.

**Attributes:**
- `name`, `code`, `supervisorCode`, `location` — Required (final)
- `manager`, `foundingYear`, `phoneNumber`, `fax`, `email`, `url`, `profile` — Optional (mutable where applicable)
- `observers` — Set of Observer instances (typically Professor guides)

**Constructors:**
- Private constructor used by Builder
- Full constructor with all 11 parameters
- Minimal constructor with only name, code, supervisorCode, location (others null)

**Builder methods:** `setManager()`, `setFoundingYear()`, `setPhoneNumber()`, `setFax()`, `setEmail()`, `setUrl()`, `setProfile()`, `build()`

**Subject methods:**
- `addObserver(Observer observer)` — Registers an observer
- `removeObserver(Observer observer)` — Unregisters an observer
- `notifyObservers(String message)` — Calls `update(message)` on each observer

**Other methods:**
- `addEvent(String message)` — Formats a notification, prints it, and notifies all observers
- Getters: `getName()`, `getCode()`, `getSupervisorCode()`, `getLocation()`, `getManager()`, `getFoundingYear()`, `getPhoneNumber()`, `getFax()`, `getEmail()`, `getUrl()`, `getProfile()`, `getObservers()`
- `toString()` — Returns a detailed string representation of the museum

---

### Group (`Group.java`)

Represents a visitor group associated with a museum and a time slot. Each group has at most one guide and up to ten members.

**Attributes:**
- `members` — Set of Person objects
- `guide` — Professor assigned as guide, or null
- `museumCode` — Code of the associated museum
- `timetable` — Visit schedule or time slot

**Constructor:** `Group(Integer museumCode, String timetable)` — Initializes with empty members and null guide.

**Methods:**
- `addGuide(Professor guide)` — Assigns a guide; throws GuideExistsException if one already exists
- `addMember(Person member)` — Adds a member; returns false if already in set
- `removeMember(Person member)` — Removes a member; returns false if not found
- `resetGuide()` — Sets guide to null
- `getMembers()` — Returns a new ArrayList copy of members
- `getGuide()`, `getMuseumCode()`, `getTimetable()` — Getters
- `equals(Object obj)` — Two groups are equal if museumCode and timetable match
- `hashCode()` — Based on museumCode and timetable
- `toString()` — Returns a string with museumCode, timetable, guide name, and member count

---

### Database (`Database.java`)

Singleton class that holds all museums and groups.

**Attributes:**
- `museumsSet` — Set of Museum objects
- `groupSet` — Set of Group objects

**Methods:**
- `getInstance()` — Returns the single Database instance
- `addMuseum(Museum museum)` — Adds a museum to the set
- `addMuseums(Set<Museum> museums)` — Adds multiple museums
- `getMuseumsSet()` — Returns the museums set
- `addGroup(Group group)` — Removes existing group with same identity (if any), then adds the group
- `addGroups(Set<Group> groups)` — Adds multiple groups via addGroup
- `getGroupSet()` — Returns the groups set
- `resetDatabase()` — Clears both sets

---

### Command Interface and Implementations

**Command** defines `void execute()`.

- **AddMuseumCommand** — Takes Database and Museum; adds the museum via `database.addMuseum(museum)` and prints a confirmation.
- **AddGroupCommand** — Takes Database and Group; verifies the museum exists, then adds the group.
- **AddGuideCommand** — Takes Group and Professor; throws GuideExistsException if guide exists; otherwise calls `group.addGuide(guide)`.
- **AddMemberCommand** — Takes Group and Person; calls `group.addMember(member)` and prints debug output.
- **RemoveMemberCommand** — Takes Group and Person; throws PersonNotExistsException if member not in group; otherwise removes the member.
- **RemoveGuideCommand** — Takes Group; throws GroupNotExistsException if no guide; otherwise calls `group.resetGuide()`.
- **AddEventCommand** — Takes Museum, event message, and List of Groups; iterates groups belonging to the museum with a guide and prints messages to the guide's email.

---

### Exception Classes

- **GroupThresholdException** — "Group cannot have more than 10 members."
- **GuideExistsException** — "Guide already exists."
- **PersonNotExistsException** — "Person was not found in the group."
- **GroupNotExistsException** — "Group does not exist."
- **GuideTypeException** — "Guide must be a professor."

---

### Subject and Observer Interfaces

**Subject:** `addObserver(Observer)`, `removeObserver(Observer)`, `notifyObservers(String message)`

**Observer:** `update(String message)`

---

### PathTypes (`PathTypes.java`)

Enum with values `GROUPS`, `LISTENER`, `MUSEUMS`, each with a `getValue()` returning the corresponding string.

---

## Main Class — Detailed Function Documentation

### `main(String[] args)`

Entry point. Handles two execution modes:

**Two arguments:** `args[0]` = test folder, `args[1]` = file name (without extension). Resets the database, identifies entity type from file name prefix (`museums_`, `groups_`, `events_`), and processes the single file. If the entity type is unknown, prints "Unknown test" and exits.

**Four arguments:** `args[1]` = museums path, `args[2]` = groups path, `args[3]` = events path. Resets the database and processes museums, groups, and events in order.

**Otherwise:** Prints "Incorrect usage!".

---

### `identifyEntity(String fileName)`

Takes a full path or file name and extracts the base file name. Returns `"museums"` if the name starts with `museums_`, `"groups"` if it starts with `groups_`, `"events"` if it starts with `events_`, and `null` otherwise.

---

### `processFile(String entity, String fileName)`

Builds input path as `fileName + ".in"` and output path as `fileName + ".out"`. Reads all lines via `readLines`, dispatches to `processMuseums`, `processGroups`, or `processEvents` based on `entity`, and writes the result via `writeLines`. Handles IOException and prints error messages. Skips processing if the input is empty.

---

### `readLines(String filePath)`

Opens the file, skips the first line (header), ignores empty lines, trims each line, and returns a list of data lines. Returns an empty list if the file does not exist. Uses BufferedReader for reading.

---

### `writeLines(String filePath, List<String> outputLines)`

Writes each string in `outputLines` to the file, one per line, using BufferedWriter. Handles IOException.

---

### `processMuseums(List<String> lines, List<String> outputLines)`

For each line, splits by `|`. If fewer than 2 parts, adds an error to output and continues. Otherwise, checks the first part: if `"ADD MUSEUM"`, calls `addMuseum`; otherwise adds "Unknown command" error.

---

### `processGroups(List<String> lines, List<String> outputLines)`

For each line, splits by `|`. If fewer than 10 parts, adds a "Data is broken" error. Otherwise dispatches based on the first token: `ADD GUIDE`, `REMOVE GUIDE`, `ADD MEMBER`, `REMOVE MEMBER`, `FIND GUIDE`, `FIND MEMBER`. Unknown commands produce an error line.

---

### `processEvents(List<String> lines, List<String> outputLines)`

For each line, splits by `|`. If fewer than 2 parts, adds error. If first token is `ADD EVENT`, calls `addEvent`; otherwise adds "Unknown command" error.

---

### `addMuseum(String[] parts, Database database, List<String> outputLines)`

Expects at least 17 parts. Extracts museum code (long), name, supervisor code, county, locality, SIRUTA code, and optional fields (admin unit, address, latitude, founding year, phone, fax, URL, email, profile). Builds a Location and a Museum via Builder, executes AddMuseumCommand, and adds a success line to output. Catches NumberFormatException, IndexOutOfBoundsException, and general Exception, adding appropriate error lines.

---

### `addGroup(String[] parts, Database database, List<String> outputLines)`

Parses museum code (int) and timetable from parts[1] and parts[2], creates a Group, executes AddGroupCommand, and adds a success line. Handles exceptions by adding "Data is broken" error.

---

### `addGuide(String[] parts, Database database, List<String> outputLines)`

Expects at least 11 parts. Extracts surname, name, role, age, email, school, experience, museum code, timetable. Finds or creates the group. If role is not "profesor", adds GuideTypeException output and returns. If the group already has a guide, adds GuideExistsException output and returns. Otherwise creates a Professor, sets age and email, executes AddGuideCommand, finds the museum, registers the guide as observer, and adds success output.

---

### `addMember(String[] parts, Database database, List<String> outputLines)`

Extracts member data and group identifiers. Finds the group. If group is null, adds GroupNotExistsException. If group has no guide, adds GroupNotExistsException (no guide). If group has 10 or more members, adds GroupThresholdException. Creates a Student or Professor based on role, sets age and email, checks for duplicates, and if not duplicate executes AddMemberCommand and adds the member to the group's list, then adds success output.

---

### `deleteMember(String[] parts, Database database, List<String> outputLines)`

Extracts member and group data. Finds the group. If null, adds GroupNotExistsException. Removes duplicates from the member list (by creating a HashSet and repopulating). Searches for the member by matching all attributes. If not found, adds PersonNotExistsException. Otherwise executes RemoveMemberCommand, removes the member from the list, and adds success output.

---

### `deleteGuide(String[] parts, Database database, List<String> outputLines)`

Extracts museum code and timetable. Finds the group. If group or guide is null, adds GroupNotExistsException. Otherwise stores the guide, executes RemoveGuideCommand, and adds success output.

---

### `findMember(String[] parts, Database database, List<String> outputLines)`

Extracts member search criteria and group identifiers. Finds the group. If null, adds GroupNotExistsException. If the search criteria match the guide (not a member), adds "member not exists" with role=ghid. Otherwise searches the members list. If found, adds "member found" with details; if not found, adds "member not exists".

---

### `findGuide(String[] parts, Database database, List<String> outputLines)`

Extracts guide search criteria and group identifiers. Finds the group. If null, adds "guide not exists". If the group's guide matches the criteria, adds "guide found". Otherwise searches members; if the person is found as a member, adds "guide not exists" with their actual role; if not found at all, adds "guide not exists".

---

### `addEvent(String[] parts, Database database, List<String> outputLines)`

Extracts museum code and event message. Finds the museum. If null, adds "Museum not found". Otherwise calls `museum.addEvent(message)`, which notifies all observers. For each Professor observer, adds a line "To: [email] ## Message: [museum name] ([code]) [message]" to the output.

---
