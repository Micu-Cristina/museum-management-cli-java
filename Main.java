package org.example;

import java.io.*;
import java.util.*;

public class Main {
    private static String testFolder;
    private static String fileName;

    public static void main(String[] args) {
        // Check if we have exactly 2 arguments, meaning we process a single test
        if (args.length == 2) {
            testFolder = args[0]; // Save the folder where the test is located
            fileName = args[1]; // Save the test file name

            // Print a message to indicate we are processing a single test
            System.out.println("Processing single test: " + fileName);

            // Reset database before processing
            Database.getInstance().resetDatabase();

            // Identify entity type based on file name
            String entity = identifyEntity(fileName);
            if (entity == null) {
                // If entity is not recognized, print message and stop execution
                System.out.println("Unknown test: " + fileName);
                return;
            }

            // Process file based on identified entity
            processFile(entity, fileName);
            System.out.println("DEBUG: Processing file of type: " + entity + " with name " + fileName);

            // Check if we have exactly 4 arguments, meaning we process all tests from directories
        } else if (args.length == 4) {
            String museumsPath = args[1]; // Save path to museum files
            String groupsPath = args[2]; // Save path to group files
            String eventsPath = args[3]; // Save path to event files

            // Print messages to indicate processed directories
            System.out.println("Processing all tests from specified directories:");
            System.out.println("Museums: " + museumsPath);
            System.out.println("Groups: " + groupsPath);
            System.out.println("Events: " + eventsPath);

            // Reset database before processing
            Database.getInstance().resetDatabase();

            // Process museum, group and event files
            processFile("museums", museumsPath);
            processFile("groups", groupsPath);
            processFile("events", eventsPath);

            // Print message indicating completion of all file processing
            System.out.println("Processing complete for all test files!");

            // If number of arguments is neither 2 nor 4, print incorrect usage message
        } else {
            System.out.println("Incorrect usage!");
        }
    }


    private static String identifyEntity(String fileName) {
        // Extract only the file name from the full path
        String baseFileName = new File(fileName).getName();

        // Check if file name starts with a certain prefix and return corresponding entity type
        if (baseFileName.startsWith("museums_")) {
            return "museums"; // If file starts with "museums_", consider it a museum file
        } else if (baseFileName.startsWith("groups_")) {
            return "groups"; // If file starts with "groups_", consider it a group file
        } else if (baseFileName.startsWith("events_")) {
            return "events"; // If file starts with "events_", consider it an event file
        }

        // If none of the above conditions are met, return null
        return null;
    }


    private static void processFile(String entity, String fileName) {
        // Build input and output file names by adding appropriate extensions
        String inputFilePath = fileName + ".in";
        String outputFilePath = fileName + ".out";

        // Print message to indicate which file will be processed
        System.out.println("Processing file: " + inputFilePath);

        try {
            // Read lines from input file
            List<String> inputLines = readLines(inputFilePath);

            // Check if input file is empty and print error message if so
            if (inputLines.isEmpty()) {
                System.err.println("Input file is empty! Check the data.");
                return;
            }

            // List that will contain processing results
            List<String> outputLines = new ArrayList<>();

            // Determine entity type and call corresponding processing method
            switch (entity) {
                case "museums":
                    processMuseums(inputLines, outputLines);
                    break;
                case "groups":
                    processGroups(inputLines, outputLines);
                    break;
                case "events":
                    processEvents(inputLines, outputLines);
                    break;
                default:
                    // If entity is not recognized, print error message
                    System.err.println("Unknown entity type: " + entity);
                    return;
            }

            // Write results to output file
            writeLines(outputFilePath, outputLines);
            System.out.println("Result saved to: " + outputFilePath);

        } catch (IOException e) {
            // Handle any exceptions that may occur when reading or writing files
            System.err.println("Error processing file: " + e.getMessage());
        }
    }


    private static List<String> readLines(String filePath) throws IOException {
        // Initialize a list to store lines read from file
        List<String> lines = new ArrayList<>();

        // Create a File object representing the file to be read
        File file = new File(filePath);

        // Check if file exists, if not print error message and return empty list
        if (!file.exists()) {
            System.err.println("File does not exist: " + file.getAbsolutePath());
            return lines;
        }

        // Use BufferedReader to read the file line by line
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            boolean isFirstLine = true;

            // Read each line until end of file
            while ((line = reader.readLine()) != null) {
                // Remove whitespace from beginning and end of line
                line = line.trim();

                // Ignore first line of file
                if (isFirstLine) {
                    System.out.println("Ignoring first line (header): " + line);
                    isFirstLine = false;
                    continue;
                }

                // If line is empty, ignore it and print corresponding message
                if (line.isEmpty()) {
                    System.out.println("Empty line detected, ignoring.");
                    continue;
                }

                // Print read line and add it to results list
                System.out.println("Read: " + line);
                lines.add(line);
            }
        }

        // Return list with read lines
        return lines;
    }


    // Method that writes a list of lines to a specified file
    private static void writeLines(String filePath, List<String> outputLines) {
        // Open BufferedWriter to write to file
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            // Iterate through each line in outputLines list
            for (String line : outputLines) {
                // Write current line to file
                writer.write(line);
                // Add newline to separate lines
                writer.newLine();
            }
        } catch (IOException e) { // Handle any IO errors
            // Print error message to console in case of exception
            System.err.println("Error writing to file: " + e.getMessage());
        }
    }


    // Method that processes museum lines and adds them to the database
    private static void processMuseums(List<String> lines, List<String> outputLines) {
        // Get singleton database instance
        Database database = Database.getInstance();

        // Iterate through each line in the received list
        for (String line : lines) {
            // Print current line for debug
            System.out.println("Processing line: " + line);

            // Split line into components using "|" separator
            String[] parts = line.split("\\|");

            // Check if line contains enough fields
            if (parts.length < 2) {
                // Print error message and add message to outputLines
                System.out.println("Line is incorrect or empty, will be ignored.");
                outputLines.add("Exception: Data is broken. ## (" + line + ")");
                continue; // Move to next line
            }

            // Check which command type needs to be executed
            switch (parts[0]) {
                case "ADD MUSEUM":
                    // Call method that adds a museum to the database
                    addMuseum(parts, database, outputLines);
                    break;
                default:
                    // If command is unknown, add error message to outputLines
                    outputLines.add("Exception: Unknown command. ## (" + line + ")");
            }
        }
    }


    // Method that processes group lines and manages them accordingly
    private static void processGroups(List<String> lines, List<String> outputLines) {
        // Get singleton database instance
        Database database = Database.getInstance();

        // Iterate through each line in the received list
        for (String line : lines) {
            // Print current line for debug
            System.out.println("Processing group line: " + line);

            // Split line into components using "|" separator
            String[] parts = line.split("\\|");

            // Check if line contains enough fields
            if (parts.length < 10) {
                // If not enough fields, add error message to outputLines
                outputLines.add("Exception: Data is broken. ## (" + line + ")");
                continue; // Move to next line
            }

            // Extract command specified in first part of line
            String command = parts[0];

            // Execute operation corresponding to received command
            switch (command) {
                case "ADD GUIDE":
                    // Call method that adds a guide to the database
                    addGuide(parts, database, outputLines);
                    break;
                case "REMOVE GUIDE":
                    // Call method that removes a guide from the database
                    deleteGuide(parts, database, outputLines);
                    break;
                case "ADD MEMBER":
                    // Call method that adds a member to the database
                    addMember(parts, database, outputLines);
                    break;
                case "REMOVE MEMBER":
                    // Call method that removes a member from the database
                    deleteMember(parts, database, outputLines);
                    break;
                case "FIND GUIDE":
                    // Call method that searches for a guide in the database
                    findGuide(parts, database, outputLines);
                    break;
                case "FIND MEMBER":
                    // Call method that searches for a member in the database
                    findMember(parts, database, outputLines);
                    break;
                default:
                    // If command is unknown, add error message to outputLines
                    outputLines.add("Exception: Unknown command. ## (" + line + ")");
            }
        }
    }


    // Method that processes events and manages them accordingly
    private static void processEvents(List<String> lines, List<String> outputLines) {
        // Get singleton database instance
        Database database = Database.getInstance();

        // Iterate through each line in the received list
        for (String line : lines) {
            // Split line into components using "|" separator
            String[] parts = line.split("\\|");

            // Check if line contains enough fields for a valid event
            if (parts.length < 2) {
                // If not enough fields, add error message to outputLines
                outputLines.add("Exception: Data is broken. ## (" + line + ")");
                continue; // Move to next line
            }

            // Execute operation corresponding to received command
            switch (parts[0]) {
                case "ADD EVENT":
                    // Call method that adds an event to the database
                    addEvent(parts, database, outputLines);
                    break;
                default:
                    // If command is unknown, add error message to outputLines
                    outputLines.add("Exception: Unknown command. ## (" + line + ")");
            }
        }
    }

    // Method that adds a museum to the database
    private static void addMuseum(String[] parts, Database database, List<String> outputLines) {
        try {
            // Print processed line to console for debugging
            System.out.println("Processing museum line: " + String.join("|", parts));

            // Check if line contains enough fields to define a museum
            if (parts.length < 17) {
                throw new IndexOutOfBoundsException("Missing required fields for museum.");
            }

            // Extract museum code and convert to long
            long museumCode = Long.parseLong(parts[1]);
            // Extract museum name
            String museumName = parts[2];
            // Extract supervisor code if present
            long supervisorCode = parts[14].isEmpty() ? 0 : Long.parseLong(parts[14]);

            // Extract location information
            String county = parts[3];
            String locality = parts[4];

            // Convert SIRUTA code if present
            int sirutaCode = (parts[16].isEmpty()) ? 0 : Integer.parseInt(parts[16]);

            // Create Location object for museum
            Location location = new Location(
                    county,
                    sirutaCode,
                    locality,
                    parts[5].isEmpty() ? null : parts[5], // Administrative unit
                    parts[6].isEmpty() ? null : parts[6], // Address
                    parts[7].isEmpty() ? null : Integer.parseInt(parts[7]), // Latitude
                    null // Longitude (can be added later)
            );

            // Build Museum object using Builder Pattern
            Museum museum = new Museum.Builder(museumName, museumCode, supervisorCode, location)
                    .setFoundingYear(parts[10].isEmpty() ? null : Integer.parseInt(parts[10])) // Founding year
                    .setPhoneNumber(parts[8].isEmpty() ? null : parts[8]) // Phone number
                    .setFax(parts[9].isEmpty() ? null : parts[9]) // Fax
                    .setEmail(parts[12].isEmpty() ? null : parts[12]) // Email
                    .setUrl(parts[11].isEmpty() ? null : parts[11]) // URL
                    .setProfile(parts[15].isEmpty() ? null : parts[15]) // Museum profile
                    .build();

            // Execute command to add museum to database
            new AddMuseumCommand(database, museum).execute();

            // Add information about added museum to output list
            outputLines.add(museumCode + ": " + museumName);
            System.out.println("DEBUG: Museum " + museumName + " was added successfully.");

        } catch (NumberFormatException e) {
            // Handle numeric conversion errors and print error message
            System.out.println("DEBUG: Problem with number conversion -> " + e.getMessage());
            outputLines.add("Exception: Data is broken. ## (" + String.join("|", parts) + ")");
        } catch (IndexOutOfBoundsException e) {
            // Handle case when required fields are missing
            System.out.println("DEBUG: Missing fields in input! -> " + e.getMessage());
            outputLines.add("Exception: Data is broken. ## (" + String.join("|", parts) + ")");
        } catch (Exception e) {
            // Handle any other unexpected errors
            System.out.println("DEBUG: Unexpected error -> " + e.getMessage());
            outputLines.add("Exception: Data is broken. ## (" + String.join("|", parts) + ")");
        }
    }

    // Method that adds a group to the database
    private static void addGroup(String[] parts, Database database, List<String> outputLines) {
        try {
            // Convert museum code from String to Integer
            int museumCode = Integer.parseInt(parts[1]);
            // Extract group schedule
            String timetable = parts[2];

            // Create new Group object using museum code and schedule
            Group group = new Group(museumCode, timetable);

            // Execute command to add group to database
            new AddGroupCommand(database, group).execute();

            // Add information to output list to be written to file
            outputLines.add(museumCode + ": " + timetable);
        } catch (Exception e) {
            // Handle any error that occurs in process and add error message to output
            outputLines.add("Exception: Data is broken. ## (" + String.join("|", parts) + ")");
        }
    }

    // Method that adds a guide to the database and corresponding group
    private static void addGuide(String[] parts, Database database, List<String> outputLines) {
        try {
            // Check if input contains all required fields
            if (parts.length < 10) {
                throw new IndexOutOfBoundsException();
            }

            // Extract guide data from input
            String surname = parts[1];
            String name = parts[2];
            String role = parts[3];
            int age = Integer.parseInt(parts[4]);
            String email = parts[5].isEmpty() ? null : parts[5];
            String school = parts[6];
            int experience = Integer.parseInt(parts[7]);
            int museumCode = Integer.parseInt(parts[9]);
            String timetable = parts[10];

            System.out.println("DEBUG: Adding guide " + surname + " " + name + " for " + timetable);

            // Find group to which guide belongs, create if it does not exist
            Group group = database.getGroupSet().stream()
                    .filter(g -> g.getMuseumCode() == museumCode && g.getTimetable().equals(timetable))
                    .findFirst()
                    .orElseGet(() -> {
                        Group newGroup = new Group(museumCode, timetable);
                        database.addGroup(newGroup);
                        return newGroup;
                    });

            // Check if role is "profesor", otherwise generate exception
            if (!role.equals("profesor")) {
                outputLines.add(museumCode + " ## " + timetable +
                        " ## GuideTypeException: Guide must be a professor. ## (new guide: surname=" + surname +
                        ", name=" + name + ", role=vizitator, age=" + age +
                        ", email=" + (email != null ? email : "null") +
                        ", school=" + school +
                        (role.equals("student") ? ", studyYear=" + experience : ", experience=" + experience) + ")");
                return;
            }

            // Check if guide already exists in group, if so generate exception
            if (group.getGuide() != null) {
                System.out.println("DEBUG: A guide already exists in this time slot!");
                outputLines.add(museumCode + " ## " + timetable +
                        " ## GuideExistsException: Guide already exists. ## (new guide: surname=" + group.getGuide().getSurname() +
                        ", name=" + group.getGuide().getName() + ", role=" + group.getGuide().getRole() +
                        ", age=" + group.getGuide().getAge() + ", email=" +
                        (group.getGuide().getEmail() != null ? group.getGuide().getEmail() : "null") +
                        ", school=" + group.getGuide().getSchool() +
                        ", experience=" + group.getGuide().getExperience() + ")");
                return;
            }

            // Create guide object and add to group
            Professor guide = new Professor(surname, name, "ghid", experience, school);
            guide.setAge(age);
            guide.setEmail(email);
            new AddGuideCommand(group, guide).execute();

            // Find museum corresponding to guide and register as observer
            Museum museum = database.getMuseumsSet().stream()
                    .filter(m -> m.getCode() == museumCode)
                    .findFirst()
                    .orElse(null);

            if (museum != null) {
                museum.addObserver(guide);
            }

            // Add message to output list to be written to file
            outputLines.add(museumCode + " ## " + timetable + " ## new guide: surname=" + surname +
                    ", name=" + name + ", role=ghid, age=" + age +
                    ", email=" + (email != null ? email : "null") +
                    ", school=" + school + ", experience=" + experience);
            System.out.println("DEBUG: Guide " + surname + " added successfully and registered as observer.");

        } catch (Exception e) {
            // Handle any error that occurs in process and add error message to output
            outputLines.add("Exception: Data is broken. ## (" + String.join("|", parts) + ")");
        }
    }


    // Method that adds a member to the corresponding group
    private static void addMember(String[] parts, Database database, List<String> outputLines) {
        try {
            // Check if input contains all required fields
            if (parts.length < 10) {
                throw new IndexOutOfBoundsException();
            }

            // Extract member data from input
            String surname = parts[1];
            String name = parts[2];
            String role = parts[3];
            int age = Integer.parseInt(parts[4]);
            String email = parts[5].isEmpty() ? null : parts[5];
            String school = parts[6].isEmpty() ? null : parts[6];
            int studyYearOrExperience = Integer.parseInt(parts[7]);
            int museumCode = Integer.parseInt(parts[9]);
            String timetable = parts[10];

            System.out.println("DEBUG: Searching for group " + museumCode + " ## " + timetable + " to add member " + surname + " " + name);

            // Find group to which member belongs, if it does not exist, stop execution
            Group group = database.getGroupSet().stream()
                    .filter(g -> g.getMuseumCode() == museumCode && g.getTimetable().equals(timetable))
                    .findFirst()
                    .orElse(null);

            if (group == null) {
                outputLines.add(museumCode + " ## " + timetable + " ## GroupNotExistsException: Group does not exist. ## (new member: surname=" + surname +
                        ", name=" + name + ", role=vizitator, age=" + age +
                        ", email=" + (email != null ? email : "null") +
                        ", school=" + (school != null ? school : "null") +
                        (role.equals("student") ? ", studyYear=" + studyYearOrExperience : ", experience=" + studyYearOrExperience) + ")");
                return;
            }

            // Check if group has an assigned guide, otherwise members cannot be added
            if (group.getGuide() == null) {
                outputLines.add(museumCode + " ## " + timetable + " ## GroupNotExistsException: Group does not exist (no guide assigned). ## (new member: surname=" + surname +
                        ", name=" + name + ", role=vizitator, age=" + age +
                        ", email=" + (email != null ? email : "null") +
                        ", school=" + (school != null ? school : "null") +
                        (role.equals("student") ? ", studyYear=" + studyYearOrExperience : ", experience=" + studyYearOrExperience) + ")");
                return;
            }

            // Check if group has reached maximum number of members
            if (group.getMembers().size() >= 10) {
                outputLines.add(museumCode + " ## " + timetable + " ## GroupThresholdException: Group cannot have more than 10 members. ## (new member: surname=" + surname +
                        ", name=" + name + ", role=vizitator, age=" + age +
                        ", email=" + (email != null ? email : "null") +
                        ", school=" + (school != null ? school : "null") +
                        (role.equals("student") ? ", studyYear=" + studyYearOrExperience : ", experience=" + studyYearOrExperience) + ")");
                return;
            }

            // Create object for member based on their type
            Person member;
            if (role.equals("student")) {
                member = new Student(surname, name, "vizitator", school, studyYearOrExperience);
            } else {
                member = new Professor(surname, name, "vizitator", studyYearOrExperience, school);
            }

            // Set member age and email
            member.setAge(age);
            member.setEmail(email);

            // Check if member already exists in group
            boolean alreadyExists = group.getMembers().stream().anyMatch(m ->
                    m.getSurname().equals(surname) &&
                            m.getName().equals(name) &&
                            Objects.equals(m.getAge(), age) &&
                            Objects.equals(m.getEmail(), email) &&
                            Objects.equals(m.getSchool(), school) &&
                            Objects.equals(m.getStudyYearOrExperience(), studyYearOrExperience)
            );

            if (alreadyExists) {
                System.out.println("DEBUG: Member " + surname + " " + name + " already exists in group.");
                return;
            }

            // Execute command to add member to group
            new AddMemberCommand(group, member).execute();
            group.getMembers().add(member);

            // Add message to output list to be written to file
            outputLines.add(museumCode + " ## " + timetable + " ## new member: surname=" + surname +
                    ", name=" + name + ", role=vizitator, age=" + age +
                    ", email=" + (email != null ? email : "null") +
                    ", school=" + (school != null ? school : "null") +
                    (role.equals("student") ? ", studyYear=" + studyYearOrExperience : ", experience=" + studyYearOrExperience));
            System.out.println("DEBUG: Member " + surname + " added successfully.");

        } catch (Exception e) {
            // Handle any error that occurs in process and add error message to output
            outputLines.add("Exception: Data is broken. ## (" + String.join("|", parts) + ")");
        }
    }


    // Method that removes a member from a specific group
    private static void deleteMember(String[] parts, Database database, List<String> outputLines) {
        try {
            // Check if input contains all required fields
            if (parts.length < 10) {
                throw new IndexOutOfBoundsException();
            }

            // Extract data of member to be removed
            String surname = parts[1];
            String name = parts[2];
            String role = parts[3];
            int age = Integer.parseInt(parts[4]);
            String email = parts[5].isEmpty() ? null : parts[5];
            String school = parts[6];
            int studyYearOrExperience = Integer.parseInt(parts[7]);
            int museumCode = Integer.parseInt(parts[9]);
            String timetable = parts[10];

            System.out.println("DEBUG: Searching for group for museum " + museumCode + " and time slot " + timetable);

            // Find group in database
            Group group = database.getGroupSet().stream()
                    .filter(g -> g.getMuseumCode() == museumCode && g.getTimetable().equals(timetable))
                    .findFirst()
                    .orElse(null);

            // Check if group exists, otherwise return error
            if (group == null) {
                System.out.println("DEBUG: Group does not exist!");
                outputLines.add(museumCode + " ## " + timetable +
                        " ## GroupNotExistsException: Group does not exist. ## (removed member: " +
                        "surname=" + surname +
                        ", name=" + name +
                        ", role=vizitator" +
                        ", age=" + age +
                        ", email=" + (email != null ? email : "null") +
                        ", school=" + school +
                        (role.equals("student") ? ", studyYear=" + studyYearOrExperience : ", experience=" + studyYearOrExperience) +
                        ")");
                return;
            }

            // Remove any duplicates from member list
            Set<Person> uniqueMembers = new HashSet<>(group.getMembers());
            group.getMembers().clear();
            group.getMembers().addAll(uniqueMembers);

            System.out.println("DEBUG: Members in group (duplicates removed): " + group.getMembers());

            // Find member to be removed
            Optional<Person> memberToRemoveOpt = group.getMembers().stream()
                    .filter(m -> m.getSurname().equals(surname)
                            && m.getName().equals(name)
                            && m.getAge() == age
                            && Objects.equals(m.getEmail(), email)
                            && ((m instanceof Student && ((Student) m).getSchool().equals(school))
                            || (m instanceof Professor && ((Professor) m).getSchool().equals(school))))
                    .findFirst();

            // If member is not found, return error message
            if (!memberToRemoveOpt.isPresent()) {
                System.out.println("DEBUG: Member " + surname + " " + name + " was not found in group!");
                String errorMessage = museumCode + " ## " + timetable +
                        " ## PersonNotExistsException: Person was not found in the group. ## (surname=" + surname +
                        ", name=" + name +
                        ", role=vizitator" +
                        ", age=" + age +
                        ", email=" + (email != null ? email : "null") +
                        ", school=" + school +
                        (role.equals("student") ? ", studyYear=" + studyYearOrExperience : ", experience=" + studyYearOrExperience) +
                        ")";

                System.out.println(errorMessage);
                outputLines.add(errorMessage);
                return;
            }

            // Remove found member from group
            Person memberToRemove = memberToRemoveOpt.get();
            new RemoveMemberCommand(group, memberToRemove).execute();
            group.getMembers().remove(memberToRemove);

            // Add confirmation message to output list
            outputLines.add(museumCode + " ## " + timetable + " ## removed member: " + memberToRemove);
            System.out.println("DEBUG: Member " + memberToRemove.getSurname() + " removed successfully.");

        } catch (Exception e) {
            // Handle any error that occurs in process and add error message to output
            outputLines.add("Exception: Data is broken. ## (" + String.join("|", parts) + ")");
        }
    }


    // Method that removes a guide from a specific group
    private static void deleteGuide(String[] parts, Database database, List<String> outputLines) {
        try {
            // Check if input contains all required fields
            if (parts.length < 10) {
                throw new IndexOutOfBoundsException();
            }

            // Extract museum code and time slot associated with guide
            int museumCode = Integer.parseInt(parts[9]);
            String timetable = parts[10];

            System.out.println("DEBUG: Searching for group for museum " + museumCode + " and time slot " + timetable);

            // Find group in database
            Group group = database.getGroupSet().stream()
                    .filter(g -> g.getMuseumCode() == museumCode && g.getTimetable().equals(timetable))
                    .findFirst()
                    .orElse(null);

            // Check if group or guide does not exist, in that case return error message
            if (group == null || group.getGuide() == null) {
                outputLines.add(museumCode + " ## " + timetable + " ## GroupNotExistsException: Group does not exist. ## (removed guide)");
                return;
            }

            // Store guide to be removed
            Professor removedGuide = group.getGuide();

            // Execute guide removal command
            new RemoveGuideCommand(group).execute();

            // Add confirmation message to output list
            outputLines.add(museumCode + " ## " + timetable + " ## removed guide: " + removedGuide);
            System.out.println("DEBUG: Guide removed: " + removedGuide);

        } catch (Exception e) {
            // Handle any error that occurs in process and add error message to output
            outputLines.add("Exception: Data is broken. ## (" + String.join("|", parts) + ")");
        }
    }


    // Method that searches for a member in a specific group in the database
    private static void findMember(String[] parts, Database database, List<String> outputLines) {
        try {
            // Check if input contains all required fields (minimum 10)
            if (parts.length < 10) {
                throw new IndexOutOfBoundsException(); // Throw exception if data is missing
            }

            // Extract member surname from input
            String surname = parts[1];

            // Extract member first name from input
            String name = parts[2];

            // Extract member age and convert to integer
            int age = Integer.parseInt(parts[4]);

            // Check if email is empty, if so assign null
            String email = parts[5].isEmpty() ? null : parts[5];

            // Check if school is specified, if not assign null
            String school = parts[6].isEmpty() ? null : parts[6];

            // Extract study year or experience and convert to int
            int studyYearOrExperience = Integer.parseInt(parts[7]);

            // Extract museum code associated with group
            int museumCode = Integer.parseInt(parts[9]);

            // Extract group schedule
            String timetable = parts[10];

            // Print debug message to console to verify search data
            System.out.println("DEBUG: Searching for member " + surname + " " + name +
                    " in group " + museumCode + " ## " + timetable);

            // Find group in database by museum code and specified schedule
            Group group = database.getGroupSet().stream()
                    .filter(g -> g.getMuseumCode() == museumCode && g.getTimetable().equals(timetable))
                    .findFirst()
                    .orElse(null); // If group not found, return null

            // Check if group exists in database
            if (group == null) {
                // Print debug message if group does not exist
                System.out.println("DEBUG: Group " + museumCode + " ## " + timetable + " does NOT exist!");

                // Add error message to output list
                outputLines.add(museumCode + " ## " + timetable +
                        " ## GroupNotExistsException: Group does not exist. ## (find member: surname=" + surname +
                        ", name=" + name + ", role=vizitator, age=" + age +
                        ", email=" + (email != null ? email : "null") +
                        ", school=" + (school != null ? school : "null") +
                        ", experience=" + studyYearOrExperience);
                return; // Exit method if group does not exist
            }

            // Print group member list for debugging
            System.out.println("DEBUG: Member list in group " + museumCode + " ## " + timetable + ":");
            for (Person person : group.getMembers()) {
                System.out.println("   - " + person); // Print each group member
            }

            // Check if searched person is guide instead of member
            if (group.getGuide() != null &&
                    group.getGuide().getSurname().equals(surname) &&
                    group.getGuide().getName().equals(name) &&
                    group.getGuide().getAge() == age &&
                    Objects.equals(group.getGuide().getEmail(), email) &&
                    Objects.equals(group.getGuide().getSchool(), school) &&
                    group.getGuide().getExperience() == studyYearOrExperience) {

                // Print debug message if person is guide
                System.out.println("DEBUG: Searched person is guide, but searching as member!");

                // Add to output that member was not found because they are a guide
                outputLines.add(museumCode + " ## " + timetable +
                        " ## member not exists: surname=" + surname +
                        ", name=" + name + ", role=ghid, age=" + age +
                        ", email=" + (email != null ? email : "null") +
                        ", school=" + (school != null ? school : "null") +
                        ", experience=" + studyYearOrExperience);
                return; // Exit method
            }

            // Search for member in group list using filtering and attribute matching
            Optional<Person> foundMember = group.getMembers().stream()
                    .filter(m -> m.getSurname().equals(surname)
                            && m.getName().equals(name)
                            && m.getAge() == age
                            && Objects.equals(m.getEmail(), email)
                            && Objects.equals(m.getSchool(), school)
                            && ((m instanceof Student && ((Student) m).getStudyYear() == studyYearOrExperience) ||
                            (m instanceof Professor && ((Professor) m).getExperience() == studyYearOrExperience)))
                    .findFirst(); // Return first match found

            // Check if member was found in group
            if (foundMember.isPresent()) {
                Person member = foundMember.get(); // Extract found member

                // Print debug message to console
                System.out.println("DEBUG: Member found! " + surname + " " + name);

                // Determine member role (student or professor) and extra information
                String role = member.getRole();
                String extraField = (member instanceof Student)
                        ? ", studyYear=" + ((Student) member).getStudyYear()
                        : ", experience=" + ((Professor) member).getExperience();

                // Add member information to output
                outputLines.add(museumCode + " ## " + timetable +
                        " ## member found: surname=" + surname +
                        ", name=" + name + ", role=" + role + ", age=" + age +
                        ", email=" + (email != null ? email : "null") +
                        ", school=" + (school != null ? school : "null") +
                        extraField);
            } else {
                // Print debug message if member does not exist
                System.out.println("DEBUG: Member " + surname + " " + name + " does NOT exist in group!");

                // Determine extra field for output (study year or experience)
                String extraField = (studyYearOrExperience > 0)
                        ? ", studyYear=" + studyYearOrExperience
                        : ", experience=" + studyYearOrExperience;

                // Add message to output that member does not exist
                outputLines.add(museumCode + " ## " + timetable +
                        " ## member not exists: surname=" + surname +
                        ", name=" + name + ", role=vizitator, age=" + age +
                        ", email=" + (email != null ? email : "null") +
                        ", school=" + (school != null ? school : "null") +
                        extraField);
            }

        } catch (Exception e) {
            // Print error to console for debugging
            System.out.println("DEBUG: Error processing FIND MEMBER: " + e.getMessage());

            // Add error message to output list
            outputLines.add("Exception: Data is broken. ## (" + String.join("|", parts) + ")");
        }
    }


    // Method that searches for a guide in a specific group in the database
    private static void findGuide(String[] parts, Database database, List<String> outputLines) {
        try {
            // Check if input contains enough fields for processing (minimum 10)
            if (parts.length < 10) {
                throw new IndexOutOfBoundsException(); // Throw exception if required fields are missing
            }

            // Extract guide information from input
            String surname = parts[1]; // Guide surname
            String name = parts[2]; // Guide first name
            int age = Integer.parseInt(parts[4]); // Guide age (convert from String to int)
            String email = parts[5].isEmpty() ? null : parts[5]; // Check if email is empty
            String school = parts[6].isEmpty() ? null : parts[6]; // Check if school is specified
            int experience = Integer.parseInt(parts[7]); // Guide experience (convert from String to int)
            int museumCode = Integer.parseInt(parts[9]); // Museum code associated with group
            String timetable = parts[10]; // Group schedule

            // Print debug message to verify which guide we are searching for
            System.out.println("DEBUG: Searching for guide in group " + museumCode + " ## " + timetable);

            // Find group in database based on museum code and specified schedule
            Group group = database.getGroupSet().stream()
                    .filter(g -> g.getMuseumCode() == museumCode && g.getTimetable().equals(timetable))
                    .findFirst()
                    .orElse(null); // If group not found, return null

            // Check if group exists in database
            if (group == null) {
                System.out.println("DEBUG: Group does not exist!"); // Print debug message if group is not found

                // Add error message to outputLines to indicate that group does not exist
                outputLines.add(museumCode + " ## " + timetable +
                        " ## guide not exists: surname=" + surname +
                        ", name=" + name + ", role=ghid, age=" + age +
                        ", email=" + (email != null ? email : "null") +
                        ", school=" + school +
                        ", experience=" + experience);
                return; // Exit method
            }

            // Check if searched guide is already assigned to this group
            if (group.getGuide() != null &&
                    group.getGuide().getSurname().equals(surname) &&
                    group.getGuide().getName().equals(name) &&
                    Objects.equals(group.getGuide().getAge(), age) &&
                    Objects.equals(group.getGuide().getEmail(), email) &&
                    Objects.equals(group.getGuide().getSchool(), school) &&
                    Objects.equals(group.getGuide().getExperience(), experience)) {

                System.out.println("DEBUG: Guide found!"); // Print message to console if guide was found

                // Add message to outputLines to indicate that guide was found
                outputLines.add(museumCode + " ## " + timetable +
                        " ## guide found: surname=" + surname +
                        ", name=" + name + ", role=ghid, age=" + age +
                        ", email=" + (email != null ? email : "null") +
                        ", school=" + school +
                        ", experience=" + experience);
                return; // Exit method
            }

            // If guide is not found as guide, check if they are in group as regular member
            Optional<Person> foundMember = group.getMembers().stream()
                    .filter(m -> m.getSurname().equals(surname)
                            && m.getName().equals(name)
                            && Objects.equals(m.getAge(), age)
                            && Objects.equals(m.getEmail(), email)
                            && Objects.equals(m.getSchool(), school)
                            && ((m instanceof Student && ((Student) m).getStudyYear() == experience) ||
                            (m instanceof Professor && ((Professor) m).getExperience() == experience)))
                    .findFirst(); // Find first match in member list

            // If person is found in group but not as guide, add corresponding message
            if (foundMember.isPresent()) {
                Person person = foundMember.get(); // Extract found person
                System.out.println("DEBUG: Person exists in group but is NOT a guide!"); // Print debug message

                // Add message to outputLines to indicate that person exists but not as guide
                outputLines.add(museumCode + " ## " + timetable +
                        " ## guide not exists: surname=" + surname +
                        ", name=" + name + ", role=" + person.getRole() +
                        ", age=" + age +
                        ", email=" + (email != null ? email : "null") +
                        ", school=" + school +
                        (person instanceof Student ? ", studyYear=" + ((Student) person).getStudyYear()
                                : ", experience=" + ((Professor) person).getExperience()));
            } else {
                // If person is not found in group, add corresponding error message
                System.out.println("DEBUG: Person does NOT exist in group!"); // Print debug message

                // Add message to outputLines to indicate that person was not found
                outputLines.add(museumCode + " ## " + timetable +
                        " ## guide not exists: surname=" + surname +
                        ", name=" + name + ", role=ghid, age=" + age +
                        ", email=" + (email != null ? email : "null") +
                        ", school=" + school +
                        ", experience=" + experience);
            }

        } catch (Exception e) {
            // If an error occurs, print debug message to console
            System.out.println("DEBUG: Error processing FIND GUIDE: " + e.getMessage());

            // Add error message to outputLines to signal the problem
            outputLines.add("Exception: Data is broken. ## (" + String.join("|", parts) + ")");
        }
    }


    // Method that adds an event to a museum and notifies associated guides
    private static void addEvent(String[] parts, Database database, List<String> outputLines) {
        try {
            // Extract museum code from input and convert to long type
            long museumCode = Long.parseLong(parts[1]);

            // Extract event message from input
            String message = parts[2];

            // Find museum in database using museum code
            Museum museum = database.getMuseumsSet().stream()
                    .filter(m -> m.getCode() == museumCode) // Filter by museum code
                    .findFirst() // Take first museum found (if exists)
                    .orElse(null); // If no museum found, return null

            // Check if museum exists in database
            if (museum == null) {
                // Add error message to outputLines list
                outputLines.add("Exception: Museum not found ## (" + museumCode + ")");
                System.out.println("DEBUG: Museum does not exist, cannot add event.");
                return;
            }

            // Print to console message that event is being added to museum
            System.out.println("DEBUG: Adding event to museum " + museum.getName() +
                    " (" + museumCode + "): " + message);

            // Call museum method to add event
            museum.addEvent(message);

            // Format message to be sent to guides
            String formattedMessage = "Message: " + museum.getName() +
                    " (" + museumCode + ") " + message;

            // Iterate through museum's observers (guides) and send them notifications
            for (Observer observer : museum.getObservers()) {
                // Check if observer is of type Professor
                if (observer instanceof Professor professor) {
                    // Build notification message for guide
                    String emailMessage = "To: " + professor.getEmail() + " ## " + formattedMessage;

                    // Add message to outputLines list
                    outputLines.add(emailMessage);

                    // Print message to console for debugging
                    System.out.println("DEBUG: Notification sent to: " + professor.getEmail());
                }
            }

            // Print to console that event was processed successfully
            System.out.println("DEBUG: Event was processed successfully!");

        } catch (Exception e) { // Catch any exception that may occur during execution
            // Add error message to outputLines list
            outputLines.add("Exception: Data is broken. ## (" + String.join("|", parts) + ")");

            // Print error to console for debugging
            System.out.println("DEBUG: Error processing event: " + e.getMessage());
        }
    }

}