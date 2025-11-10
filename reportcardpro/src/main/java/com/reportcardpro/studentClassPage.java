package com.reportcardpro;

import javax.swing.*;
import javax.swing.border.BevelBorder;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class studentClassPage {

    private JFrame frame = new JFrame();
    private JScrollPane scroll = new JScrollPane();
    private JPanel panel = new JPanel();
    private JLabel nameLbl;
    private JButton saveButton;
    private JTextField[] gradeFields;
    private JTextField[] feedbackFields;
    private Student student;
    private String courseCode;

    // Page design //
    public void StudentClassPage(Student student, String courseCode) {
        this.student = student;
        this.courseCode = courseCode;
        initializePageDesign(student, courseCode);
    }

    private void initializePageDesign(Student student, String courseCode) {
        // Colors/borders/fonts to be reused //
        Color lightBlue = new Color(173, 216, 230);
        Border blueLine = BorderFactory.createLineBorder(lightBlue);
        Font labelFont = new Font(Font.DIALOG, Font.BOLD, 14);

        // Title //
        nameLbl = new JLabel(student.getFirstName() + " " + student.getLastName());
        nameLbl.setBounds(100, 20, 400, 100);
        nameLbl.setFont(new Font(Font.DIALOG, Font.BOLD, 25));

        // Panel layout //
        scroll.setBackground(Color.white);
        scroll.setBorder(blueLine);
        scroll.setBounds(50, 150, 450, 300);

        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.white);

        if (student != null) {
            Student.Course studentCourse = getStudentCourse(student, courseCode);

            if (studentCourse != null) {
                nameLbl.setText(student.getFirstName() + " " + student.getLastName() + " - " + studentCourse.getNickname());

                List<Student.Assignment> assignments = studentCourse.getAssignments();

                if (assignments != null && !assignments.isEmpty()) {
                    gradeFields = new JTextField[assignments.size()];
                    feedbackFields = new JTextField[assignments.size()];

                    for (int i = 0; i < assignments.size(); i++) {
                        Student.Assignment assignment = assignments.get(i);
                        JLabel assignmentLabel = new JLabel(
                                assignment.getName() + "          " +
                                        assignment.getGrade() + "            " +
                                        "Comments: " + assignment.getFeedback()
                        );
                        assignmentLabel.setFont(labelFont);
                        panel.add(Box.createRigidArea(new Dimension(0, 10)));
                        panel.add(assignmentLabel);

                        // Create text fields for grades and feedback
                        gradeFields[i] = new JTextField(String.valueOf(assignment.getGrade()));
                        feedbackFields[i] = new JTextField(assignment.getFeedback());

                        panel.add(gradeFields[i]);
                        panel.add(feedbackFields[i]);
                    }
                } else {
                    JLabel noAssignmentsLabel = new JLabel("No assignments available for this course.");
                    noAssignmentsLabel.setFont(labelFont);
                    panel.add(Box.createRigidArea(new Dimension(0, 10)));
                    panel.add(noAssignmentsLabel);
                }
            } else {
                JLabel noClassLabel = new JLabel("No class found for the specified course code.");
                noClassLabel.setFont(labelFont);
                panel.add(Box.createRigidArea(new Dimension(0, 10)));
                panel.add(noClassLabel);
            }
        } else {
            JLabel noStudentLabel = new JLabel("Invalid student information.");
            noStudentLabel.setFont(labelFont);
            panel.add(Box.createRigidArea(new Dimension(0, 10)));
            panel.add(noStudentLabel);
        }

        scroll.setViewportView(panel);
        scroll.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);
        scroll.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);

        // Save button //
        saveButton = new JButton("Save");
        saveButton.setBounds(500, 500, 80, 30);
        saveButton.addActionListener(new SaveButtonListener());
        frame.add(saveButton);

        // Frame //
        frame.setLayout(new BorderLayout());
        frame.add(scroll, BorderLayout.CENTER);
        frame.add(nameLbl, BorderLayout.NORTH);
        frame.setTitle("Student Class Page");
        frame.getContentPane().setBackground(Color.white);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setVisible(true);
        frame.setSize(600, 600);
    }

    private Student.Course getStudentCourse(Student student, String courseCode) {
        for (Student.Course course : student.getCourses()) {
            if (course.getCourseCode().equals(courseCode)) {
                return course;
            }
        }
        return null;
    }

    private class SaveButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (gradeFields != null && feedbackFields != null) {
                for (int i = 0; i < gradeFields.length; i++) {
                    double newGrade = Double.parseDouble(gradeFields[i].getText());
                    String newFeedback = feedbackFields[i].getText();

                    // Update the assignments with the new grades and feedback
                    Student.Assignment assignment = getStudentCourseAssignment(student, courseCode, i);
                    if (assignment != null) {
                        assignment.setGrade(newGrade);
                        assignment.setFeedback(newFeedback);
                    }
                }

                // Save the updated student information
                Student.updateStudent(student);
                JOptionPane.showMessageDialog(frame, "Changes saved successfully!");
            }
        }
    }

    private Student.Assignment getStudentCourseAssignment(Student student, String courseCode, int index) {
        Student.Course course = getStudentCourse(student, courseCode);
        if (course != null) {
            List<Student.Assignment> assignments = course.getAssignments();
            if (assignments != null && index >= 0 && index < assignments.size()) {
                return assignments.get(index);
            }
        }
        return null;
    }
}