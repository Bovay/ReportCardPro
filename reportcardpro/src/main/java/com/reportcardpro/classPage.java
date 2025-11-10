package com.reportcardpro;

import javax.swing.*;
import javax.swing.border.BevelBorder;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.List;

public class classPage implements ActionListener {

    // List needed parts//

    private JFrame frame = new JFrame();
    private JScrollPane scrollPaneStudents = new JScrollPane();
    private JScrollPane scrollPaneAssign = new JScrollPane();
    private JPanel studentPanel = new JPanel();
    private JPanel assignPanel = new JPanel();
    private JButton backButton = new JButton("<--");
    private JLabel studentLabel = new JLabel("Students");
    private JLabel assignLabel = new JLabel("Assignments");
    private JLabel title = new JLabel("Programming");
    private JLabel subTitle = new JLabel("ICS4UI");
    private JMenuBar menu = new JMenuBar();
    private JMenu fileMenu = new JMenu("File");
    private JMenu editMenu = new JMenu("Edit");
    private JMenu helpMenu = new JMenu("Help");
    private JMenuItem loadItem = new JMenuItem("Load");
    private JMenuItem saveItem = new JMenuItem("Save");
    private JMenuItem addStudentItem = new JMenuItem("Add Student");
    private JMenuItem removeStudentItem = new JMenuItem("Remove Student");
    private JMenuItem removeAssignmentItem = new JMenuItem("Remove Assignment");
    private JMenuItem addAssignmentItem = new JMenuItem("Add Assignment");
    private JMenuItem helpPage = new JMenuItem("Help Page");

    private SchoolClass schoolClass; // Added field to hold the SchoolClass object

    // classPage design//

    public void ClassPage(SchoolClass schoolClass) {
        this.schoolClass = schoolClass; // Initialize the SchoolClass object



        // Colors / fonts to be reused //

        Color lightBlue = new Color(173, 216, 230);
        Border blueLine = BorderFactory.createLineBorder(lightBlue);
        Border button = BorderFactory.createSoftBevelBorder(BevelBorder.RAISED);
        Font labelFont = new Font(Font.DIALOG, Font.BOLD, 14);

        // Menu//

        menu.setVisible(true);

        menu.add(fileMenu);
        menu.add(editMenu);
        menu.add(helpMenu);

        fileMenu.add(loadItem);
        fileMenu.add(saveItem);

        editMenu.add(addStudentItem);
        editMenu.add(removeStudentItem);
        editMenu.add(addAssignmentItem);
        editMenu.add(removeAssignmentItem);

        helpMenu.add(helpPage);

        // backButton//

        backButton.setBackground(lightBlue);
        backButton.setBorder(button);
        backButton.setBounds(10, 15, 40, 30);

        // Labels//

        studentLabel.setFont(labelFont);
        studentLabel.setBounds(335, 160, 100, 40);

        assignLabel.setFont(labelFont);
        assignLabel.setBounds(60, 160, 100, 40);

        title.setFont(new Font(Font.DIALOG, Font.BOLD, 25));
        title.setBounds(200, 10, 400, 150);
        title.getPreferredSize();

        subTitle.setFont(new Font(Font.DIALOG, Font.PLAIN, 20));
        subTitle.setBounds(250, 70, 300, 100);
        subTitle.getPreferredSize();

        // studentPanel (holds buttons for students)//

        studentPanel.setBackground(Color.white);
        studentPanel.setBounds(325, 200, 200, 200);
        studentPanel.setBorder(blueLine);
        studentPanel.setLayout(new BoxLayout(studentPanel, BoxLayout.Y_AXIS));

        // assignPanel (holds buttons for assignments)//

        assignPanel.setBackground(Color.white);
        assignPanel.setBounds(50, 200, 200, 200);
        assignPanel.setBorder(blueLine);
        assignPanel.setLayout(new BoxLayout(assignPanel, BoxLayout.Y_AXIS));

        // scrollPaneStudents (holds student panel, only vertical scrollbar)//

        scrollPaneStudents.setViewportView(studentPanel);
        studentPanel.setVisible(true);
        scrollPaneStudents.setBounds(325, 200, 200, 200);
        scrollPaneStudents.setBackground(Color.white);
        scrollPaneStudents.setBorder(blueLine);
        scrollPaneStudents.setVerticalScrollBarPolicy(22);
        scrollPaneStudents.setHorizontalScrollBarPolicy(31);

        // scrollPaneAssign (holds assignment panel, only vertical scrollbar)//

        scrollPaneAssign.setViewportView(assignPanel);
        assignPanel.setVisible(true);
        scrollPaneAssign.setBounds(50, 200, 200, 200);
        scrollPaneAssign.setBackground(Color.white);
        scrollPaneAssign.setBorder(blueLine);
        scrollPaneAssign.setVerticalScrollBarPolicy(22);
        scrollPaneAssign.setHorizontalScrollBarPolicy(31);

        // add action listener to buttons//
        loadItem.addActionListener(this);
        saveItem.addActionListener(this);
        addStudentItem.addActionListener(this);
        removeStudentItem.addActionListener(this);
        addAssignmentItem.addActionListener(this);
        removeAssignmentItem.addActionListener(this);
        helpPage.addActionListener(this);
        backButton.addActionListener(this);

        // dynamically add student buttons
        List<String> students = schoolClass.getStudents();
        for (String student : students) {
            JButton studentButton = new JButton(student);
            studentButton.setBackground(lightBlue);
            studentButton.setBorder(button);
            studentButton.addActionListener(this);
            studentPanel.add(Box.createRigidArea(new Dimension(0, 5)));
            studentPanel.add(studentButton);
        }

        // dynamically add assignment buttons
        List<SchoolClass.Assignment> assignments = schoolClass.getAssignments();
        for (SchoolClass.Assignment assignment : assignments) {
            JButton assignmentButton = new JButton(assignment.getName());
            assignmentButton.setBackground(lightBlue);
            assignmentButton.setBorder(button);
            assignmentButton.addActionListener(this);
            assignPanel.add(Box.createRigidArea(new Dimension(0, 5)));
            assignPanel.add(assignmentButton);
        }

        // add parts to frame//

        frame.setJMenuBar(menu);
        frame.add(title);
        frame.add(subTitle);
        frame.add(studentLabel);
        frame.add(assignLabel);
        frame.add(backButton);
        frame.add(scrollPaneStudents);
        frame.add(scrollPaneAssign);
        frame.getContentPane().setBackground(Color.white);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(600, 600);
        frame.setLayout(null);
        frame.setVisible(true);
        frame.setTitle("ReportCard Pro");
    }

    // method for actions//

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() instanceof JButton) {
            JButton clickedButton = (JButton) e.getSource();
            String buttonText = clickedButton.getText();

            // Handle student button click
            if (schoolClass.getStudents().contains(buttonText)) {
                Student student = SchoolClass.findStudentByName(buttonText, schoolClass);
                String courseCode = SchoolClass.getAllClasses().get(0).getCourseCode(); // Replace with the actual course code
        
                if (student != null) {
                    new studentClassPage().StudentClassPage(student, courseCode);
                } else {
                    JOptionPane.showMessageDialog(frame, "Student not found.");
                }
            }
        
            // Handle assignment button click
            else if (schoolClass.getAssignmentNames().contains(buttonText)) {
                new assignmentPage().AssignmentPage(schoolClass, buttonText);
            
        
        
        } else if (e.getSource() == backButton) {
            new MainScreen();
            frame.dispose();
        } else if (e.getSource() == addAssignmentItem) {
            addAssignment();
        } else if (e.getSource() == removeAssignmentItem) {
            removeAssignment();
        } else if (e.getSource() == addStudentItem) {
            addStudentsClass();
        } else if (e.getSource() == removeStudentItem) {
            removeStudentsClass();
        } else if (e.getSource() == loadItem) {
            // Implement logic for loadItem
        } else if (e.getSource() == saveItem) {
            // Implement logic for saveItem
        } else if (e.getSource() == helpPage) {
            Help.openInBrowser(new File("reportcardpro/HELP.html"));
        }
    }}

    // Other methods...
    // Other methods...

    // Save the updated files to JSON//
    private void saveUpdates() {
        // Implement the logic to save updates to JSON
        // You can use the schoolClass object to access data and update the JSON file
        // Example: SchoolClass.saveAllClasses(updatedClasses);
    }

    // Adding an assignment to class JSON//
    private void addAssignment() {
        String name = JOptionPane.showInputDialog(frame, "Enter the assignment name");
        Double weight = Double.parseDouble(JOptionPane.showInputDialog(frame, "Enter the assignment weight"));
        String description = JOptionPane.showInputDialog(frame, "Enter assignment description");

        // Implement the logic to add the new assignment to the schoolClass object
        SchoolClass.Assignment newAssignment = new SchoolClass.Assignment(name, weight, description);
        schoolClass.addNewAssignment(newAssignment);
        saveUpdates(); // Save the updates to JSON
    }

    // Removing an assignment from the class JSON//
    private void removeAssignment() {
        int check = 1;
        while (check == 1) {
            String name = JOptionPane.showInputDialog(frame, "Enter the assignment name to remove");
            check = confirmChoice();
            if (check == 0) {
                // Implement the logic to remove the assignment from the schoolClass object
                schoolClass.removeAssignmentByName(name);
                saveUpdates(); // Save the updates to JSON
            }
        }
    }

    // Adding a preexisting student to a class//
    private void addStudentsClass() {
        String name = JOptionPane.showInputDialog(frame, "Enter the student's name");

        // Implement the logic to add the student to the schoolClass object
        schoolClass.addStudent(name);
        saveUpdates(); // Save the updates to JSON
    }

    // Removing a preexisting student from the CLASS only (does not remove from program)//
    private void removeStudentsClass() {
        int check = 1;
        while (check == 1) {
            String name = JOptionPane.showInputDialog(frame, "Enter the student's name to remove");
            check = confirmChoice();
            if (check == 0) {
                // Implement the logic to remove the student from the schoolClass object
                schoolClass.removeStudent(name);
                saveUpdates(); // Save the updates to JSON
            }
        }
    }

    // Confirm their choice to remove a student/assignment//
    private int confirmChoice() {
        int choice = JOptionPane.showConfirmDialog(
                null,
                "Are you sure you want to proceed?",
                "Confirmation",
                JOptionPane.YES_NO_OPTION);

        // Check the user's choice
        if (choice == JOptionPane.YES_OPTION) { // User clicked yes, return 0 and proceed with the chosen action in the original method.
            return 0;
        } else { // User clicked "No" or closed the dialog, return 1 and DO NOT delete or add ANYTHING, return to the original popup.
            return 1;
        }
    }

}

