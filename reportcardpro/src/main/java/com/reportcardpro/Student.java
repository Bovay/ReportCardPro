package com.reportcardpro;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;

public class Student implements Serializable {
    private static final long serialVersionUID = 1L;

    private int studentCode;
    private String firstName;
    private String lastName;
    List<Course> courses;
    Map<String, Double> grades;
    private LearningSkills learningSkills;

    Student(int studentCode, String firstName, String lastName, List<Course> courses, Map<String, Double> grades, LearningSkills learningSkills) {
        this.studentCode = studentCode;
        this.firstName = firstName;
        this.lastName = lastName;
        this.courses = courses;
        this.grades = grades;
        this.learningSkills = learningSkills;
    }

    public static void addStudent(Student newStudent) {
        List<Student> allStudents = getAllStudents();

        allStudents.add(newStudent);

        saveStudents(allStudents);
    }

    // Method to update an existing student
    public static void updateStudent(Student updatedStudent) {
        List<Student> allStudents = getAllStudents();

        // Find the existing student by studentCode
        for (int i = 0; i < allStudents.size(); i++) {
            if (allStudents.get(i).getStudentCode() == updatedStudent.getStudentCode()) {
                allStudents.set(i, updatedStudent);
                break;
            }
        }

        saveStudents(allStudents);
    }

    private static void saveStudents(List<Student> students) {
        try (FileWriter writer = new FileWriter("reportcardpro/students.json")) {
            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            Type type = new TypeToken<List<Student>>() {}.getType();
            gson.toJson(students, type, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static List<Student> getAllStudents() {
        List<Student> allStudents = new ArrayList<>();

        try (FileReader reader = new FileReader("reportcardpro/students.json")) {
            Gson gson = new Gson();
            Type type = new TypeToken<List<Student>>() {}.getType();
            allStudents = gson.fromJson(reader, type);

            if (allStudents == null) {
                allStudents = new ArrayList<>(); // Instantiate ArrayList if the file is empty or not present
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return allStudents;
    }

    public static List<Student> getStudents(List<String> studentNames) {
        List<Student> allStudents;

        try (FileReader reader = new FileReader("reportcardpro/students.json")) {
            Gson gson = new Gson();
            Type type = new TypeToken<List<Student>>() {}.getType();
            allStudents = gson.fromJson(reader, type);

            if (allStudents == null) {
                allStudents = new ArrayList<>(); // Instantiate ArrayList if the file is empty or not present
            }
        } catch (IOException e) {
            e.printStackTrace();
            allStudents = new ArrayList<>();
        }

        // Filter students based on the provided names
        List<Student> filteredStudents = new ArrayList<>();
        for (Student student : allStudents) {
            if (studentNames.contains(student.getName())) {
                filteredStudents.add(student);
            }
        }

        return filteredStudents;
    }

    public int getStudentCode() {
        return studentCode;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }


    public String getName() {
        return this.getFirstName() + " " + this.getLastName();

    }

    public List<Course> getCourses() {
        return courses;
    }

    public Map<String, Double> getGrades() {
        return grades;
    }

    public double getAverageGrade() {
        if (grades == null || grades.isEmpty()) {
            return 0.0; // Default to 0 if no grades are available
        }

        double sum = 0.0;
        for (Double grade : grades.values()) {
            sum += grade;
        }

        return sum / grades.size();
    }

    public LearningSkills getLearningSkills() {
        return learningSkills;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder("Student{" +
                "studentCode=" + studentCode +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", courses=[");
        for (Course course : courses) {
            stringBuilder.append("\n").append(course.toString());
            LearningSkills courseSkills = course.getLearningSkills();
            if (courseSkills != null) {
                stringBuilder.append("\nLearning Skills: ").append(courseSkills.toString());
            }
            stringBuilder.append("\n");
        }
        stringBuilder.append("], grades=").append(grades).append(", learningSkills=").append(learningSkills).append('}');

        return stringBuilder.toString();
    }

    public static class Course implements Serializable {
        private static final long serialVersionUID = 2L;

        private String courseCode;
        private String nickname;
        private List<Assignment> assignments;
        private LearningSkills learningSkills; // Added learningSkills field

        public Course(String courseCode, String nickname, List<Assignment> assignments, LearningSkills learningSkills) {
            this.courseCode = courseCode;
            this.nickname = nickname;
            this.assignments = assignments;
            this.learningSkills = learningSkills;
        }

        public String getCourseCode() {
            return courseCode;
        }

        public String getNickname() {
            return nickname;
        }

        public List<Assignment> getAssignments() {
            return assignments;
        }

        public LearningSkills getLearningSkills() {
            return learningSkills;
        }

        public int calculateAverageGrade() {
        if (assignments == null || assignments.isEmpty()) {
            return 0;
        }

        double sum = 0;
        for (Assignment assignment : assignments) {
            if (assignment.getGrade() != null) {
                sum += assignment.getGrade();
            }
        }

        return (int) Math.round(sum / assignments.size());
    }

        @Override
        public String toString() {
            return "Course{" +
                    "courseCode='" + courseCode + '\'' +
                    ", nickname='" + nickname + '\'' +
                    ", assignments=" + assignments +
                    '}';
        }
    }

    public static class Assignment implements Serializable {
        private static final long serialVersionUID = 3L;

        private String name;
        private Double grade;
        private String feedback;

        public Assignment(String name, Double grade, String feedback) {
            this.name = name;
            this.grade = grade;
            this.feedback = feedback;
        }

        public String getName() {
            return name;
        }

        public Double getGrade() {
            return grade;
        }

        public void setGrade(Double grade) {
            this.grade = grade;
        }

        public String getFeedback() {
            return feedback;
        }

        public void setFeedback(String feedback) {
            this.feedback = feedback;
        }

        @Override
        public String toString() {
            return "Assignment{" +
                    "name='" + name + '\'' +
                    ", grade=" + grade +
                    ", feedback='" + feedback + '\'' +
                    '}';
        }
    }

    public static class LearningSkills implements Serializable {
        private static final long serialVersionUID = 4L;

        private char initiative;
        private char collaboration;
        private char independentWork;
        private char responsibility;
        private char organization;
        private char selfRegulation;

        public LearningSkills(char initiative, char collaboration, char independentWork, char responsibility, char organization, char selfRegulation) {
            this.initiative = initiative;
            this.collaboration = collaboration;
            this.independentWork = independentWork;
            this.responsibility = responsibility;
            this.organization = organization;
            this.selfRegulation = selfRegulation;
        }

        public char getInitiative() {
            return initiative;
        }

        public char getCollaboration() {
            return collaboration;
        }

        public char getIndependentWork() {
            return independentWork;
        }

        public char getResponsibility() {
            return responsibility;
        }

        public char getOrganization() {
            return organization;
        }

        public char getSelfRegulation() {
            return selfRegulation;
        }

        @Override
        public String toString() {
            return "LearningSkills{" +
                    "initiative=" + initiative +
                    ", collaboration=" + collaboration +
                    ", independentWork=" + independentWork +
                    ", responsibility=" + responsibility +
                    ", organization=" + organization +
                    ", selfRegulation=" + selfRegulation +
                    '}';
        }
    }
}
