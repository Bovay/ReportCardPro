package com.reportcardpro;

//import java util, swing, io, awt and GSON/JSON packages//

import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.HashMap;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Color;
import java.awt.Component;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.File;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.border.BevelBorder;
import javax.swing.border.Border;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JButton;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.reportcardpro.Student.Assignment;
import com.reportcardpro.Student.Course;
import com.reportcardpro.Student.LearningSkills;
import com.reportcardpro.SchoolClass.*;

//Main screen class//

public class MainScreen implements ActionListener, KeyListener {

    //List needed elemements// 

    private JFrame frame = new JFrame();
    private JPanel classJPanel = new JPanel();
    private JMenuBar menu = new JMenuBar();
    private JMenu fileMenu = new JMenu("File");
    private JMenu editMenu = new JMenu("Edit");
    private JMenu helpMenu = new JMenu("Help");
    private JMenuItem loadItem = new JMenuItem("Load");
    private JMenuItem saveItem = new JMenuItem("Save");
    private JMenuItem addStudentItem = new JMenuItem("Add Student");
    private JMenuItem removeStudentItem = new JMenuItem("Remove Student");
    private JMenuItem helpPage = new JMenuItem("Help Page");
    private JLabel searchStudentsLbl = new JLabel("Search Students");
    private JComboBox<String> studentComboBox;
    private static List<Student> students;

    private static List<SchoolClass> classes;

    private JButton class1 = new JButton ("Class 1");
    private JButton class2 = new JButton ("Class 2");
    private JButton class3 = new JButton ("Class 3");
    private JButton class4 = new JButton ("Class 4");
    private JButton class5 = new JButton ("Class 5");
    private JButton class6 = new JButton ("Class 6");
    private JLabel welcome = new JLabel ("Welcome User");
    private JLabel classLabel = new JLabel ("Classes");
    private JButton logout = new JButton("Logout"); 
    private JTextField searchField = new JTextField();
    private JButton viewDetails = new JButton("View");

    private SchoolClass lol;

    MainScreen(){

//Fonts/colours/borders to be reused//

        Color lightBlue =  new Color (173, 216, 230);
        Border blueLine = BorderFactory.createLineBorder(lightBlue);
        Border button =  BorderFactory.createSoftBevelBorder(BevelBorder.RAISED);
        Font labelFont = new Font(Font.DIALOG,Font.BOLD,14);

// Button actionListener // 

        class1.addActionListener(this);
        class2.addActionListener(this);
        class3.addActionListener(this);
        class4.addActionListener(this);
        class5.addActionListener(this);
        class6.addActionListener(this);

// Menu interface //

        menu.setVisible(true);

        menu.add(fileMenu);
        menu.add(editMenu);
        menu.add(helpMenu);

        fileMenu.add(loadItem);
        fileMenu.add(saveItem);

        editMenu.add(addStudentItem);
        editMenu.add(removeStudentItem);

        helpMenu.add(helpPage);

//Logout button//

        logout.setBorder(button);
        logout.setBackground(lightBlue);
        logout.setBounds(475,15,70,30);

        //load classes
        classes = SchoolClass.getAllClasses();
        lol = classes.get(0);
        

//Class buttons//
        class1.getPreferredSize();
        class1.setBorder(button);
        class1.setBackground(lightBlue);
        class2.getPreferredSize();
        class2.setBorder(button);
        class2.setBackground(lightBlue);
        class3.getPreferredSize();
        class3.setBorder(button);
        class3.setBackground(lightBlue);
        class4.getPreferredSize();
        class4.setBorder(button);
        class4.setBackground(lightBlue);
        class5.getPreferredSize();
        class5.setBorder(button);
        class5.setBackground(lightBlue);
        class6.getPreferredSize();  
        class6.setBorder(button);
        class6.setBackground(lightBlue);

//Label for class JPanel//

        classLabel.setBounds(95,140,200,15);
        classLabel.setFont(labelFont);

//Class JPanel // 

        classJPanel.setLayout(new BoxLayout(classJPanel, BoxLayout.Y_AXIS));
        classJPanel.setBackground(Color.white);
        classJPanel.setBorder(blueLine);
        classJPanel.setBounds(25,160,200,200);

//Add items to classJPanel//

        classJPanel.add(Box.createRigidArea(new Dimension(0, 5)));
            classJPanel.add(class1);
        classJPanel.add(Box.createRigidArea(new Dimension(0, 10)));
            classJPanel.add(class2);
        classJPanel.add(Box.createRigidArea(new Dimension(0, 10)));
            classJPanel.add(class3);
        classJPanel.add(Box.createRigidArea(new Dimension(0, 10)));
            classJPanel.add(class4);
        classJPanel.add(Box.createRigidArea(new Dimension(0, 10)));
            classJPanel.add(class5);
        classJPanel.add(Box.createRigidArea(new Dimension(0, 10)));
            classJPanel.add(class6);

// StudentComboBox (holds all the students, on main screen) //
   
        studentComboBox = new JComboBox<>();
        studentComboBox.setVisible(true);
        studentComboBox.setBorder(blueLine);
        studentComboBox.setBounds(325,195,250,35 );
        loadStudents();
        updateComboBox();
        studentComboBox.addActionListener(this);
        studentComboBox.getEditor().getEditorComponent().addKeyListener(this);
        studentComboBox.setEditable(true);

// Label for StudentComboBox //

        searchStudentsLbl.setVisible(true);
        searchStudentsLbl.setBounds(390,140,200,15);
        searchStudentsLbl.setFont(labelFont);

//Welcome label//

    welcome.setBounds(200,50,300,75);
    welcome.setFont(new Font(Font.DIALOG,Font.PLAIN,20));

//Search field for combo box//

    searchField.setBounds(325,160,180,35);
    searchField.setVisible(true);
    searchField.addKeyListener(this);

//View details button for combo box

    viewDetails.setBounds(505,160,70,35);
    viewDetails.setVisible(true);
    viewDetails.setBackground(lightBlue);
    viewDetails.setBorder(button);

//Add ActionListener to buttons//

    loadItem.addActionListener(this);
    saveItem.addActionListener(this);
    addStudentItem.addActionListener(this);
    removeStudentItem.addActionListener(this);
    helpPage.addActionListener(this);
    logout.addActionListener(this);
    viewDetails.addActionListener(this);

// JFrame //

        frame.add(viewDetails);
        frame.add(searchField);
        frame.setJMenuBar(menu);
        frame.add(studentComboBox);
        frame.add(searchStudentsLbl);
        frame.getContentPane().add(classJPanel);
        frame.add(welcome);
        frame.add(classLabel);
        frame.add(logout);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setBackground(Color.white);
        frame.setSize(600,600);
        frame.setLayout(null);
        frame.setVisible(true);
        frame.setTitle("ReportCard Pro");

    }
    @Override

//Method for actions (buttons)//

    public void actionPerformed(ActionEvent e) {

    //Logout (returns to login screen)//

        if(e.getSource()==logout){ 
            new Login();
            frame.dispose();
        }

    //Class button (goes to classPage)//

        if(e.getSource()==class1){
            classPage clPage = new classPage();
            clPage.ClassPage(lol);
            frame.dispose();
        }

    //save button (saves recent updates to JSON file)//

        if(e.getSource()==saveItem){
            saveUpdates();
        }

    //addStudent button (opens popup to add student to file)//

        if(e.getSource()==addStudentItem){
            addStudents();
        }

    //removeStudent button (opens popup to remove student from file)//

        if(e.getSource()==removeStudentItem){
            removeStudent();
        }

    //Help button (opens HELP.html (documentation))//

        if(e.getSource()==helpPage){
          Help.openInBrowser(new File("reportcardpro/HELP.html"));
        }

//Opens StudentScreen.java//

        if(e.getSource() == viewDetails){
            String selectedName = (String) studentComboBox.getSelectedItem();
            Student selectedStudent = findStudentByName(selectedName);
            new StudentScreen(selectedStudent);
            frame.dispose();
        }
    }

    //Loading student method (loads students from JSON file into ArrayList)//

    private void loadStudents() {
        try (FileReader reader = new FileReader("reportcardpro/students.json")) {
            Gson gson = new Gson();
            java.lang.reflect.Type type = new TypeToken<List<Student>>() {}.getType();
            students = gson.fromJson(reader, type);
            if (students == null) { //if there isn't one, create a new list
                students = new ArrayList<>();
            }
        } catch (IOException e) { //write students into arrayList (students)
            e.printStackTrace();
            students = new ArrayList<>();
        }
    }

//Updating combo box (loads students from studentList to combobox (main screen))//

    private void updateComboBox() {
        studentComboBox.removeAllItems(); //take everything out
    for (Student student : students) { //for as many students as there are, add an Item with their first and last name
        studentComboBox.addItem(student.getName());
    }
    }

// implementing filtering search by last name //

private void filterComboBox(String searchText) {
    // Clear existing items in the combo box
    studentComboBox.removeAllItems();

    // Add students that match the search text
    for (Student student : students) {
        if (student.getName().toLowerCase().contains(searchText.toLowerCase())) {
            studentComboBox.addItem(student.getName());
        }
    }
    studentComboBox.setPopupVisible(false);
}

//Adding student method (popup)//

    private void addStudents(){
       int studentCode = Integer.parseInt(JOptionPane.showInputDialog(frame, "Enter the Student's ID:")); //ask for studentCode
        String fullName = JOptionPane.showInputDialog(frame, "Enter the Student's full name:");//ask for full name
        String[] names = fullName.split(" "); //split full name into first and last name 
        String firstName = names[0];
        String lastName = names[1];

    if (firstName != null && !firstName.isEmpty() && lastName != null && !lastName.isEmpty()) { //if there's input for first&last name save data
        List<Course> courses = new ArrayList<>();
        Map<String, Double> grades = new HashMap<>();
        LearningSkills learningSkills = null;
        List<Assignment> assignments = null;

//ask for course codes/course names//

        for (int i = 1; i <= 4; i++) {
            String courseCode = JOptionPane.showInputDialog(frame, "Enter Course Code " + i + ":");
            String courseNickname = JOptionPane.showInputDialog(frame, "Enter Course Name " + i + ":");
            //Course course = new Course(courseCode,courseNickname,assignments);
            //courses.add(course);
        }

 //Create the student in the file, update the combo box and save the updates//

        Student newStudent = new Student(studentCode, firstName, lastName, courses, grades, learningSkills);
        students.add(newStudent);
        updateComboBox();
        saveUpdates();
    }
}

//Remove student from JSON file COMPLETELY//


private void removeStudent() {
    int check=1;
    String[] studentNames = new String[students.size()];
    for (int i = 0; i < students.size(); i++) {
        studentNames[i] = students.get(i).getFirstName() + " " + students.get(i).getLastName();
    }

    // Display a dialog with a list of students
    String selectedStudentName = (String) JOptionPane.showInputDialog(null,
            "Select a student to remove:", "Remove Student",
            JOptionPane.QUESTION_MESSAGE, null, studentNames, studentNames[0]);

    // If a student is selected, remove it
    if (selectedStudentName != null) {
        String[] nameParts = selectedStudentName.split(" ");
        String firstName = nameParts[0];
        String lastName = nameParts[1];

        Student selectedStudent = findStudentByFirstLastName(firstName, lastName);
        if (selectedStudent != null) {
            check = confirmChoice();
            if(check==0){
            students.remove(selectedStudent);
            updateComboBox();
            saveUpdates();
            JOptionPane.showMessageDialog(null, "Student removed successfully.");
            } else { 
                removeStudent();
            }
        } else {
            JOptionPane.showMessageDialog(null, "Selected student not found.");
        }
    }
}
//Popup that confirms choice to remove//

private int confirmChoice() {
    int choice = JOptionPane.showConfirmDialog(
            null,
            "Are you sure you want to proceed?",
            "Confirmation",
            JOptionPane.YES_NO_OPTION);

    // Check the user's choice

    if (choice == JOptionPane.YES_OPTION) { // User clicked yes, return 0 and proceed with chosen action in original method.
        return 0;
    } else { // User clicked "No" or closed the dialog, return 1 and DO NOT delete ANYTHING, return to original popup.
        return 1;
    }
}

//Save the updated files to JSON//

private void saveUpdates() { 
    try (FileWriter writer = new FileWriter("reportcardpro/students.json")) {
        Gson gson = new Gson();
        gson.toJson(students, writer);
    } 
    catch (IOException e) {
        e.printStackTrace();
    }
}

// alt search for full name (for removing students only)

private Student findStudentByFirstLastName(String firstName, String lastName) {
    for (Student student : students) {//for each student in the student list, check
        if (student.getFirstName().equals(firstName) && student.getLastName().equals(lastName)) { //check if name is equal to student.getName
            return student; //return this student to be used for searching
        }
    }
    return null; //if nothing matches, return nothing 
}

//Search for student by full name name//

private Student findStudentByName(String name) {
    for (Student student : students) {//for each student in the student list, check
        if (student.getName().equals(name)) { //check if name is equal to student.getName
            return student; //return this student to be used for searching
        }
    }
    return null; //if nothing matches, return nothing 
}
//Leave empty, lets key listener work//
@Override
public void keyTyped(KeyEvent e) {

}

//Leave empty, lets key listener work//
@Override
public void keyPressed(KeyEvent e) {

}


@Override
public void keyReleased(KeyEvent e) {
   filterComboBox(searchField.getText());
}
}