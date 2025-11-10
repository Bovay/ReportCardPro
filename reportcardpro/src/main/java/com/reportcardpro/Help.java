package com.reportcardpro;

import java.net.MalformedURLException;
import java.net.URL;
import javax.swing.*;
import java.io.*;

public class Help{

  public static void openInBrowser(File go){

    JFrame frame = new JFrame("Help");
    frame.setSize(500, 500);
    frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

    JEditorPane editorPane = new JEditorPane();
    editorPane.setEditable(false);

    try {
      URL theURL = go.toURI().toURL();

      if (theURL != null) {
          try {
              editorPane.setPage(theURL);
          } catch (IOException e) {
              System.err.println("Attempted to read a bad URL: " + theURL);
          }
      }

    } catch (MalformedURLException e1) {
      e1.printStackTrace();
    }

    frame.add(editorPane);		

    frame.setLocationRelativeTo(null);
    frame.setVisible(true);	

  }	

}