package com.reportcardpro;

import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.*;
import com.itextpdf.text.Font;

import java.io.FileOutputStream;
import java.io.OutputStream;

public class pdf {

    pdf(String f1, String f2, String f3, String f4, String name, String c1, String c2, String c3, String c4, int g1, int g2, int g3, int g4, int aver, String c1l1, String c1l2, String c1l3, String c1l4, String c1l5, String c1l6, String c2l1, String c2l2, String c2l3, String c2l4, String c2l5, String c2l6, String c3l1, String c3l2, String c3l3, String c3l4, String c3l5, String c3l6, String c4l1, String c4l2, String c4l3, String c4l4, String c4l5, String c4l6) {
        try {
        //Create PDF to write to on computer //
        OutputStream pdfOutputStream = new FileOutputStream("StudentReport.pdf");
        Document pdfDoc = new Document();
        PdfWriter.getInstance(pdfDoc, pdfOutputStream);
        pdfDoc.open();
        //Font for titles// 
        Font titleFont = FontFactory.getFont(FontFactory.COURIER,50, BaseColor.BLACK);

        //Name with average for title//
        Paragraph title = new Paragraph("                                                        "+name+"                               "+String.valueOf(aver));
        title.setFont(titleFont);

        //Empty paragraph for spacing purposes//
        Paragraph space = new Paragraph("                                                                                                 ");
        space.setFont(titleFont);

        //Big overall table that holds courses, comments, grades and learning skills table//
        PdfPTable bigTable = new PdfPTable(4);

        //First learning skills table for class 1//
        PdfPTable smallTable1 = new PdfPTable(6);
        PdfPCell cells11=new PdfPCell(new Phrase("R"));
        smallTable1.addCell(cells11);
        PdfPCell cells12=new PdfPCell(new Phrase("O"));
        smallTable1.addCell(cells12);
        PdfPCell cells13=new PdfPCell(new Phrase("I"));
        smallTable1.addCell(cells13);
        PdfPCell cells14=new PdfPCell(new Phrase("C"));
        smallTable1.addCell(cells14);
        PdfPCell cells15=new PdfPCell(new Phrase("S"));
        smallTable1.addCell(cells15);
        PdfPCell cells16=new PdfPCell(new Phrase("IN"));
        smallTable1.addCell(cells16);
        
        smallTable1.addCell(c1l1);
        smallTable1.addCell(c1l2);
        smallTable1.addCell(c1l3);
        smallTable1.addCell(c1l4);
        smallTable1.addCell(c1l5);
        smallTable1.addCell(c1l6);

        //Second learning skills table for class 2//
        PdfPTable smallTable2 = new PdfPTable(6);
        PdfPCell cells21=new PdfPCell(new Phrase("R"));
        smallTable2.addCell(cells21);
        PdfPCell cells22=new PdfPCell(new Phrase("O"));
        smallTable2.addCell(cells22);
        PdfPCell cells23=new PdfPCell(new Phrase("I"));
        smallTable2.addCell(cells23);
        PdfPCell cells24=new PdfPCell(new Phrase("C"));
        smallTable2.addCell(cells24);
        PdfPCell cells25=new PdfPCell(new Phrase("S"));
        smallTable2.addCell(cells25);
        PdfPCell cells26=new PdfPCell(new Phrase("IN"));
        smallTable2.addCell(cells26);
        
        smallTable2.addCell(c2l1);
        smallTable2.addCell(c2l2);
        smallTable2.addCell(c2l3);
        smallTable2.addCell(c2l4);
        smallTable2.addCell(c2l5);
        smallTable2.addCell(c2l6);
        
        //Third learning skills table for class 3//
        PdfPTable smallTable3 = new PdfPTable(6);
        PdfPCell cells31=new PdfPCell(new Phrase("R"));
        smallTable3.addCell(cells31);
        PdfPCell cells32=new PdfPCell(new Phrase("O"));
        smallTable3.addCell(cells32);
        PdfPCell cells33=new PdfPCell(new Phrase("I"));
        smallTable3.addCell(cells33);
        PdfPCell cells34=new PdfPCell(new Phrase("C"));
        smallTable3.addCell(cells34);
        PdfPCell cells35=new PdfPCell(new Phrase("S"));
        smallTable3.addCell(cells35);
        PdfPCell cells36=new PdfPCell(new Phrase("IN"));
        smallTable3.addCell(cells36);
        
        smallTable3.addCell(c3l1);
        smallTable3.addCell(c3l2);
        smallTable3.addCell(c3l3);
        smallTable3.addCell(c3l4);
        smallTable3.addCell(c3l5);
        smallTable3.addCell(c3l6);

        //Fourth learning skills table for class 4//
        PdfPTable smallTable4 = new PdfPTable(6);
        PdfPCell cells41=new PdfPCell(new Phrase("R"));
        smallTable4.addCell(cells41);
        PdfPCell cells42=new PdfPCell(new Phrase("O"));
        smallTable4.addCell(cells42);
        PdfPCell cells43=new PdfPCell(new Phrase("I"));
        smallTable4.addCell(cells43);
        PdfPCell cells44=new PdfPCell(new Phrase("C"));
        smallTable4.addCell(cells44);
        PdfPCell cells45=new PdfPCell(new Phrase("S"));
        smallTable4.addCell(cells45);
        PdfPCell cells46=new PdfPCell(new Phrase("IN"));
        smallTable4.addCell(cells46);
        
        smallTable4.addCell(c4l1);
        smallTable4.addCell(c4l2);
        smallTable4.addCell(c4l3);
        smallTable4.addCell(c4l4);
        smallTable4.addCell(c4l5);
        smallTable4.addCell(c4l6);


        //Adding labels and cells/learning skills tables to the large table//
        PdfPCell course=new PdfPCell(new Phrase("Course"));
        bigTable.addCell(course);
        PdfPCell grade=new PdfPCell(new Phrase("Grade"));
        bigTable.addCell(grade);
        PdfPCell skill=new PdfPCell(new Phrase("Learning Skills"));
        bigTable.addCell(skill);
        PdfPCell comment = new PdfPCell(new Phrase("Comments"));
        bigTable.addCell(comment);

        bigTable.addCell(c1);
        bigTable.addCell(String.valueOf(g1));
        bigTable.addCell(smallTable1);
        bigTable.addCell(f1);

        bigTable.addCell(c2);
        bigTable.addCell(String.valueOf(g2));
        bigTable.addCell(smallTable2);
        bigTable.addCell(f2);

        bigTable.addCell(c3);
        bigTable.addCell(String.valueOf(g3));
        bigTable.addCell(smallTable3);
        bigTable.addCell(f3);

        bigTable.addCell(c4);
        bigTable.addCell(String.valueOf(g4));
        bigTable.addCell(smallTable4);
        bigTable.addCell(f4);

        //Empty paragraph for spacing//
        Paragraph space1 = new Paragraph("                                                                 ");
        space1.setFont(titleFont);
        
        //Legend for the short forms in learning skills tables//
        Paragraph re = new Paragraph("R - Responsibility");
        Paragraph or = new Paragraph("O - Organization");
        Paragraph iw = new Paragraph("I - Independent Work");
        Paragraph co = new Paragraph("C - Collaboration");
        Paragraph sr = new Paragraph("S - Self-Regulation");
        Paragraph in = new Paragraph("IN - Initiative");

        //Adding everything to the document//
        pdfDoc.add(title);
        pdfDoc.add(space);
        pdfDoc.add(bigTable);
        pdfDoc.add(space1);
        pdfDoc.add(re);
        pdfDoc.add(or);
        pdfDoc.add(iw);
        pdfDoc.add(co);
        pdfDoc.add(sr);
        pdfDoc.add(in);

        pdfDoc.close();

        } 

        catch (Exception e) {
            
        }
    }
   
}
