import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*; 
import java.util.List;
import java.time.LocalDate;

import model.Book;
import model.Member;
import model.Log;

public class Main {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Library System");
        GUI app = new GUI();
        Component contents = app.createComponents();
        frame.getContentPane().add(contents, BorderLayout.CENTER);
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {

                app.getLibrary().saveAll();

                frame.dispose();
                System.exit(0);
            }
        });
        frame.setSize(600, 400);
        frame.setVisible(true);
    }
}
