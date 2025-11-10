package com.reportcardpro;

//import swing and java awt packages//

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.border.BevelBorder;
import javax.swing.border.Border;

//opens Login class//

public class Login implements ActionListener {
    
//List needed elements//

    JFrame frame = new JFrame();
    JTextField user = new JTextField();
    JLabel label_user = new JLabel("Username");
    JPasswordField pass = new JPasswordField();
    JLabel label_pass = new JLabel("Password");
    JButton logButton = new JButton("Sign In");
    JLabel incorrect = new JLabel("Invaild Username or Password ");
    JLabel title = new JLabel("Enter your login");
    JLabel title1 = new JLabel("Welcome to ReportCard Pro");
    JCheckBox showPass = new JCheckBox("Show Password");

    //Login screen design//
    
    Login() {
        Color lightBlue =  new Color (173, 216, 230);
        Border blueLine = BorderFactory.createLineBorder(lightBlue);
        Border button =  BorderFactory.createSoftBevelBorder(BevelBorder.RAISED);
        Font labelFont = new Font(Font.DIALOG,Font.BOLD,12);

        title.setBounds(190,100,200,100);
        title.setFont(new Font (Font.DIALOG, Font.PLAIN,18));

        title1.setBounds(100,20,400,100);
        title1.setFont(new Font (Font.DIALOG, Font.BOLD,25));

        logButton.setBounds(330,390,80,40);
        logButton.setFocusable(false);
        logButton.addActionListener(this);
        logButton.setBorder(button);
        logButton.setBackground(lightBlue);

        user.setBounds(160,200,200,30);
        user.addActionListener(this);
        user.setBackground(Color.white);
        user.setBorder(blueLine);

        pass.setBounds(160,280,200,30);
        pass.addActionListener(this);
        pass.setBackground(Color.white);
        pass.setBorder(blueLine);

        label_user.setBounds(170,180,100,15);
        label_user.setFont(labelFont);

        label_pass.setBounds(170,260,100,15);
        label_pass.setFont(labelFont);

        incorrect.setForeground(Color.red);
        incorrect.setFont(labelFont);
        incorrect.setBounds(170,350,250,15);
        incorrect.setVisible(false);

        showPass.setBounds(165,310,250,40);
        showPass.addActionListener(this);
        showPass.setBackground(Color.white);

        frame.setSize(600,520);
        frame.getContentPane().setBackground(Color.white);
        frame.setSize(600,520);
        frame.add(title);
        frame.add(title1);
        frame.add(logButton);
        frame.add(user);
        frame.add(pass);
        frame.add(label_pass);
        frame.add(label_user);
        frame.add(incorrect);
        frame.add(showPass);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        frame.setVisible(true);
        frame.setTitle("Report Card Pro");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==logButton){
            String userTxt = user.getText();
            String passTxt = new String(pass.getPassword());

            if(userTxt.equals("a") && passTxt.equals("123")){
                new MainScreen();
                frame.dispose();
            } else {
                incorrect.setVisible(true);
                user.setText("");
                pass.setText("");
            }
        }
        if (e.getSource()==showPass){
                if(showPass.isSelected()){
                    pass.setEchoChar((char) 0);
                } else {
                    pass.setEchoChar('*');
                }
        }
    }
}
