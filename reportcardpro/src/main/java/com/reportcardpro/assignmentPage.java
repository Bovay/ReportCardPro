package com.reportcardpro;

import javax.swing.border.Border;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class assignmentPage {

    private JFrame frame = new JFrame();
    private JScrollPane scroll = new JScrollPane();
    private JPanel panel = new JPanel();
    private JLabel nameLbl;

    public void AssignmentPage(SchoolClass schoolClass, String assignmentName) {
        initializePageDesign(schoolClass, assignmentName);
    }

    private void initializePageDesign(SchoolClass schoolClass, String assignmentName) {
        // Colors/borders/fonts to be reused //
        Color lightBlue = new Color(173, 216, 230);
        Border blueLine = BorderFactory.createLineBorder(lightBlue);
        Font labelFont = new Font(Font.DIALOG, Font.BOLD, 14);

        // Title //
        nameLbl = new JLabel("Assignment: " + assignmentName);
        nameLbl.setBounds(100, 20, 400, 100);
        nameLbl.setFont(new Font(Font.DIALOG, Font.BOLD, 25));

        // Panel layout //
        scroll.setBackground(Color.white);
        scroll.setBorder(blueLine);
        scroll.setBounds(50, 150, 450, 300);

        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.white);

        if (schoolClass != null) {
            SchoolClass.Assignment assignment = getAssignmentByName(schoolClass, assignmentName);

            if (assignment != null) {
                nameLbl.setText("Assignment: " + assignment.getName());

                List<String> students = schoolClass.getStudents();

                if (students != null && !students.isEmpty()) {
                    for (String studentName : students) {
                        Student student = SchoolClass.findStudentByName(studentName, schoolClass);

                        if (student != null) {
                            Student.Assignment studentAssignment = getStudentAssignment(student, assignmentName);

                            if (studentAssignment != null) {
                                JLabel studentLabel = new JLabel(
                                        student.getName() + "          " +
                                                studentAssignment.getGrade() + "            " +
                                                "Comments: " + studentAssignment.getFeedback()
                                );
                                studentLabel.setFont(labelFont);
                                panel.add(Box.createRigidArea(new Dimension(0, 10)));
                                panel.add(studentLabel);
                            }
                        }
                    }
                } else {
                    JLabel noStudentsLabel = new JLabel("No students available for this class.");
                    noStudentsLabel.setFont(labelFont);
                    panel.add(Box.createRigidArea(new Dimension(0, 10)));
                    panel.add(noStudentsLabel);
                }
            } else {
                JLabel noAssignmentLabel = new JLabel("No assignment found for the specified name.");
                noAssignmentLabel.setFont(labelFont);
                panel.add(Box.createRigidArea(new Dimension(0, 10)));
                panel.add(noAssignmentLabel);
            }
        } else {
            JLabel noClassLabel = new JLabel("Invalid class information.");
            noClassLabel.setFont(labelFont);
            panel.add(Box.createRigidArea(new Dimension(0, 10)));
            panel.add(noClassLabel);
        }

        scroll.setViewportView(panel);
        scroll.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);
        scroll.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);

        // Frame //
        frame.setLayout(new BorderLayout());
        frame.add(scroll, BorderLayout.CENTER);
        frame.add(nameLbl, BorderLayout.NORTH);
        frame.setTitle("Assignment Page");
        frame.getContentPane().setBackground(Color.white);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setVisible(true);
        frame.setSize(600, 600);
    }

    private SchoolClass.Assignment getAssignmentByName(SchoolClass schoolClass, String assignmentName) {
        List<SchoolClass.Assignment> assignments = schoolClass.getAssignments();
        if (assignments != null) {
            for (SchoolClass.Assignment assignment : assignments) {
                if (assignment.getName().equals(assignmentName)) {
                    return assignment;
                }
            }
        }
        return null;
    }

    private Student.Assignment getStudentAssignment(Student student, String assignmentName) {
        List<Student.Course> courses = student.getCourses();
        for (Student.Course course : courses) {
            List<Student.Assignment> assignments = course.getAssignments();
            if (assignments != null) {
                for (Student.Assignment assignment : assignments) {
                    if (assignment.getName().equals(assignmentName)) {
                        return assignment;
                    }
                }
            }
        }
        return null;
    }
}
