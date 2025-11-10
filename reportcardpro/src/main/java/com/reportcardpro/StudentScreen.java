package com.reportcardpro;

//import swing and java awt packages// 

import javax.swing.*;
import javax.swing.border.BevelBorder;
import javax.swing.border.Border;

import com.reportcardpro.Student.Course;
import com.reportcardpro.Student.LearningSkills;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class StudentScreen extends JFrame implements ActionListener {

    // Listing needed parts//

    private JFrame frame = new JFrame();
    private JLabel nameLabel;
    private JLabel courseLabel1=new JLabel();
    private JLabel courseLabel2=new JLabel();
    private JLabel courseLabel3=new JLabel();
    private JLabel courseLabel4=new JLabel();
    private JTextField course1Notes = new JTextField("");
    private JTextField course2Notes = new JTextField("");
    private JTextField course3Notes = new JTextField("");
    private JTextField course4Notes = new JTextField("");
    private JButton backButton = new JButton("<--");
    private JButton download = new JButton("Download Report Card");

    String c1 = "";
    String c2 = "";
    String c3 = "";
    String c4 = "";
    int g1 = 0;
    int g2 = 0;
    int g3 = 0;
    int g4 = 0;
    int aver = 0;
    String c1l1 = "";
    String c1l2 = "";
    String c1l3 = "";
    String c1l4 = "";
    String c1l5 = "";
    String c1l6 = "";
    String c2l1 = "";
    String c2l2 = "";
    String c2l3 = "";
    String c2l4 = "";
    String c2l5 = "";
    String c2l6 = "";
    String c3l1 = "";
    String c3l2 = "";
    String c3l3 = "";
    String c3l4 = "";
    String c3l5 = "";
    String c3l6 = "";
    String c4l1 = "";
    String c4l2 = "";
    String c4l3 = "";
    String c4l4 = "";
    String c4l5 = "";
    String c4l6 = "";
    String name = "";

    // StudentScreen design //

    public StudentScreen(Student student) {

        //get student data
    List<Course> stuCourses = student.getCourses();
    name = student.getName();
        // Assuming that there are at least 4 courses in the student's courses list
        if (stuCourses.size() >= 4) {
            Course course1 = stuCourses.get(0);
            Course course2 = stuCourses.get(1);
            Course course3 = stuCourses.get(2);
            Course course4 = stuCourses.get(3);

            // Course codes
            c1 = course1.getCourseCode();
            c2 = course2.getCourseCode();
            c3 = course3.getCourseCode();
            c4 = course4.getCourseCode();

            // Grades
            g1 = (int) Math.round(course1.calculateAverageGrade());
            g2 = (int) Math.round(course2.calculateAverageGrade());
            g3 = (int) Math.round(course3.calculateAverageGrade());
            g4 = (int) Math.round(course4.calculateAverageGrade());

            // Average grade
            aver = (g1 + g2 + g3 + g4) / 4;

            // Learning skills
            LearningSkills ls1 = course1.getLearningSkills();
            LearningSkills ls2 = course2.getLearningSkills();
            LearningSkills ls3 = course3.getLearningSkills();
            LearningSkills ls4 = course4.getLearningSkills();

            if (ls1 != null) {
                c1l1 = String.valueOf(ls1.getInitiative());
                c1l2 = String.valueOf(ls1.getCollaboration());
                c1l3 = String.valueOf(ls1.getIndependentWork());
                c1l4 = String.valueOf(ls1.getResponsibility());
                c1l5 = String.valueOf(ls1.getOrganization());
                c1l6 = String.valueOf(ls1.getSelfRegulation());
            }

            if (ls2 != null) {
                c2l1 = String.valueOf(ls2.getInitiative());
                c2l2 = String.valueOf(ls2.getCollaboration());
                c2l3 = String.valueOf(ls2.getIndependentWork());
                c2l4 = String.valueOf(ls2.getResponsibility());
                c2l5 = String.valueOf(ls2.getOrganization());
                c2l6 = String.valueOf(ls2.getSelfRegulation());
            }

            if (ls3 != null) {
                c3l1 = String.valueOf(ls3.getInitiative());
                c3l2 = String.valueOf(ls3.getCollaboration());
                c3l3 = String.valueOf(ls3.getIndependentWork());
                c3l4 = String.valueOf(ls3.getResponsibility());
                c3l5 = String.valueOf(ls3.getOrganization());
                c3l6 = String.valueOf(ls3.getSelfRegulation());
            }

            if (ls4 != null) {
                c4l1 = String.valueOf(ls4.getInitiative());
                c4l2 = String.valueOf(ls4.getCollaboration());
                c4l3 = String.valueOf(ls4.getIndependentWork());
                c4l4 = String.valueOf(ls4.getResponsibility());
                c4l5 = String.valueOf(ls4.getOrganization());
                c4l6 = String.valueOf(ls4.getSelfRegulation());
            }
        }
    


        
        

        Color lightBlue = new Color(173, 216, 230);
        Border blueLine = BorderFactory.createLineBorder(lightBlue);
        Border button = BorderFactory.createSoftBevelBorder(BevelBorder.RAISED);

        // Initialize/define buttons //

        backButton.setBackground(lightBlue);
        backButton.setBorder(button);
        backButton.setBounds(10, 15, 40, 30);
        backButton.addActionListener(this);
        download.setBackground(lightBlue);
        download.setBorder(button);
        download.setBounds(400, 10, 150, 40);
        download.addActionListener(this);

        // Initialize/define textfields//

        course1Notes.setBorder(blueLine);
        course1Notes.setText("Course test");
        course1Notes.setBounds(130, 150, 100, 50);
        course1Notes.getPreferredSize();
        course2Notes.setBorder(blueLine);
        course2Notes.setText("Course test");
        course2Notes.setBounds(130, 225, 100, 50);
        course2Notes.getPreferredSize();
        course3Notes.setBorder(blueLine);
        course3Notes.setText("Course test");
        course3Notes.setBounds(130, 300, 100, 50);
        course3Notes.getPreferredSize();
        course4Notes.setBorder(blueLine);
        course4Notes.setText("Course test");
        course4Notes.setBounds(130, 375, 100, 50);
        course4Notes.getPreferredSize();

        // Initialize/define labels(courses/grades)//

        nameLabel = new JLabel(student.getName());
        nameLabel.setBounds(200, 10, 200, 150);
        nameLabel.setFont(new Font(Font.DIALOG, Font.BOLD, 25));
        courseLabel1.setText(c1+"      "+String.valueOf(g1));
        courseLabel1.setBounds(25, 150, 100, 50);
        courseLabel2.setText(c2+"      "+String.valueOf(g2));
        courseLabel2.setBounds(25, 225, 100, 50);
        courseLabel3.setText(c3+"      "+String.valueOf(g3));
        courseLabel3.setBounds(25,300 , 100, 50);
        courseLabel4.setText(c4+"      "+String.valueOf(g4));
        courseLabel4.setBounds(25, 375, 100, 50);

        // Add labels/buttons to content pane//

        frame.getContentPane().setBackground(Color.white);
        frame.add(nameLabel);
        frame.add(courseLabel1);
        frame.add(courseLabel2);
        frame.add(courseLabel3);
        frame.add(courseLabel4);
        frame.add(course1Notes);
        frame.add(course2Notes);
        frame.add(course3Notes);
        frame.add(course4Notes);
        frame.add(download);
        frame.add(backButton);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(600, 600);
        frame.setLayout(null);
        frame.setVisible(true);
        frame.setTitle("ReportCard Pro - "+student.getFirstName() + " " + student.getLastName());
    }

    // Function method for buttons//

    public void actionPerformed(ActionEvent e) {

        // Back button (returns to main screen)//

        if (e.getSource() == backButton) {
            new MainScreen();
            frame.dispose();
        }

        if (e.getSource() == download){

            String f1 = course1Notes.getText();
            String f2 = course2Notes.getText();
            String f3 = course3Notes.getText();
            String f4 = course4Notes.getText();
            new pdf(f1,f2,f3,f4, name,c1,c2,c3,c4,g1,g2,g3,g4,aver,c1l1,c1l2,c1l3,c1l4,c1l5,c1l6,c2l1,c2l2,c2l3,c2l4,c2l5,c2l6,c3l1,c3l2,c3l3,c3l4,c3l5,c3l6,c4l1,c4l2,c4l3,c4l4,c4l5,c4l6);
        }
    }
}
