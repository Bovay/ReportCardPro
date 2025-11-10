package com.reportcardpro;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;


public class SchoolClass implements Serializable {
    private static final long serialVersionUID = 1L;

    private String courseCode;
    private String nickname;
    private String description;
    private List<Assignment> assignments;  // Updated data structure
    private List<String> students;

    SchoolClass(String courseCode, String nickname, String description, List<Assignment> assignments, List<String> students) {
        this.courseCode = courseCode;
        this.nickname = nickname;
        this.description = description;
        this.assignments = assignments;
        this.students = students;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public String getNickname() {
        return nickname;
    }

    public String getDescription() {
        return description;
    }

    public List<Assignment> getAssignments() {
        return assignments;
    }

    public List<String> getStudents() {
        return students;
    }

    // Method to update the existing list of assignments
    public void updateAssignments(List<Assignment> updatedAssignments) {
        List<SchoolClass> allClasses = getAllClasses();
        for (int i = 0; i < allClasses.size(); i++) {
            if (allClasses.get(i).getCourseCode().equals(this.courseCode)) {
                allClasses.get(i).getAssignments().addAll(updatedAssignments);
                saveAllClasses(allClasses);
                break;
            }
        }
    }

    // Method to add a new assignment to the class
    public void addNewAssignment(Assignment newAssignment) {
        List<SchoolClass> allClasses = getAllClasses();
        for (int i = 0; i < allClasses.size(); i++) {
            if (allClasses.get(i).getCourseCode().equals(this.courseCode)) {
                allClasses.get(i).getAssignments().add(newAssignment);
                saveAllClasses(allClasses);
                break;
            }
        }
    }

    // Method to remove an assignment by name
public void removeAssignmentByName(String assignmentName) {
    assignments.removeIf(assignment -> assignment.getName().equals(assignmentName));
    saveUpdates();
}

// Method to add a student to the class
public void addStudent(String studentName) {
    students.add(studentName);
    saveUpdates();
}

// Method to remove a student from the class
public void removeStudent(String studentName) {
    students.remove(studentName);
    saveUpdates();
}

    // Static method to retrieve all school classes from the JSON file
    public static List<SchoolClass> getAllClasses() {
        List<SchoolClass> allClasses = new ArrayList<>();
        try (FileReader reader = new FileReader("reportcardpro/classes.json")) {
            Gson gson = new Gson();
            Type type = new TypeToken<List<SchoolClass>>() {}.getType();
            allClasses = gson.fromJson(reader, type);

            if (allClasses == null) {
                allClasses = new ArrayList<>(); // Instantiate ArrayList if the file is empty or not present
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return allClasses;
    }

    // Static method to save all school classes to the JSON file
    public static void saveAllClasses(List<SchoolClass> classes) {
        try (FileWriter writer = new FileWriter("reportcardpro/classes.json")) {
            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            Type type = new TypeToken<List<SchoolClass>>() {}.getType();
            gson.toJson(classes, type, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void saveUpdates() {
        List<SchoolClass> allClasses = getAllClasses();
        for (int i = 0; i < allClasses.size(); i++) {
            if (allClasses.get(i).getCourseCode().equals(this.courseCode)) {
                allClasses.set(i, this); // Update the current class in the list
                saveAllClasses(allClasses);
                break;
            }
        }
    }

    static Student findStudentByName(String studentName, SchoolClass schoolClass) {
        for (Student student : getStudentsInClass(schoolClass)) {
            if (student.getName().equals(studentName)) {
                return student;
            }
        }
        return null;
    }

    static List<Student> getStudentsInClass(SchoolClass schoolClass) {
        List<Student> students = new ArrayList<>();
        for (String studentName : schoolClass.getStudents()) {
            students.add(findStudentByName(studentName, schoolClass));
        }
        return students;
    }

    public List<String> getAssignmentNames() {
        List<String> assignmentNames = new ArrayList<>();
        for (Assignment assignment : assignments) {
            assignmentNames.add(assignment.getName());
        }
        return assignmentNames;
    }

    public List<String> getCourses() {
        List<String> courses = null;
        for (String studentName : students) {
            Student student = findStudentByName(studentName, this);
            if (student != null) {
                for (Student.Course course : student.getCourses()) {
                    if (!courses.contains(course.getCourseCode())) {
                        courses.add(course.getCourseCode());
                    }
                }
            }
        }
        return courses;
    }
    public void addAssignmentsToClass(List<Assignment> newAssignments) {
        this.assignments.addAll(newAssignments);
    }

    @Override
    public String toString() {
        return "SchoolClass{" +
                "courseCode='" + courseCode + '\'' +
                ", nickname='" + nickname +
                ", description='" + description +
                ", assignments=" + assignments +
                ", students=" + students +
                '}';
    }

    // Inner class to represent the Assignment data structure
    public static class Assignment implements Serializable {
        private static final long serialVersionUID = 2L;

        private String name;
        private double weight;
        private String description;

        public Assignment(String name, double double1, String description) {
            this.name = name;
            this.weight = double1;
            this.description = description;
        }


        public String getName() {
            return name;
        }

        public double getWeight() {
            return weight;
        }

        public String getDescription() {
            return description;
        }
    }
}
