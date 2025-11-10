package com.reportcardpro;

import javax.swing.UIManager;

import com.formdev.flatlaf.FlatLightLaf;

//A report card program with a login screen, main screen, class page with access to student/assignment information within a class, student screen with the ability to download report cards.
//This program uses JSON files to store and access student and class information, that can then be written and rewritten using methods such as add/remove student or class. 
//Everything is fully documented in a help page accessible from the main page. 

public class Main {

    public static void main(String[] args) {
        try {
        UIManager.setLookAndFeel( new FlatLightLaf() );
    } catch( Exception ex ) {
        System.err.println( "Failed to initialize theme. Using fallback." );
    }
        new Login();
    }
}
