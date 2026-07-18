import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import model.Book;
import model.Member;
import model.Log;

public class GUI {
    private CardLayout cardLayout;
    private JPanel mainPanel;
    private Library library;
    private Member currentMember;

    public GUI() {
        library = new Library();
        library.loadAll();
        currentMember = null;
    }

    public Component createComponents() {
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        JPanel loginHomePanel = createLoginHomePanel();
        JPanel userLoginPanel = createUserLoginPanel();
        JPanel userHomePanel = createUserHomePanel();
        JPanel adminLoginPanel = createAdminLoginPanel();

        mainPanel.add(loginHomePanel, "Login Home");
        mainPanel.add(userLoginPanel, "User Login");
        mainPanel.add(adminLoginPanel, "Admin Login");
        mainPanel.add(userHomePanel, "User Home");

        cardLayout.show(mainPanel, "Login Home");

        return mainPanel;
    }

    private JPanel createLoginHomePanel() {
        JPanel panel = new JPanel();
        JButton goUserLoginButton = new JButton("User");
        JButton goAdminLoginButton = new JButton("Admin");

        goUserLoginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(mainPanel, "User Login");
            }
        });

        goAdminLoginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(mainPanel, "Admin Login");
            }
        });

        panel.add(goUserLoginButton);
        panel.add(goAdminLoginButton);
        return panel;
    }

    private JPanel createUserLoginPanel() {
        JPanel panel = new JPanel();
        JLabel errorLabel;
        JTextField nameField;
        JTextField idField;
        
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel nameLabel = new JLabel("Name:");
        JLabel nameExample = new JLabel("ex. Taro Keio");
        nameField = new JTextField(20);

        JLabel idLabel = new JLabel("ID:");
        JLabel idExample = new JLabel("ex. 012345678");
        idField = new JTextField(20);

        JButton loginButton = new JButton("Login");

        errorLabel = new JLabel(" ");
        errorLabel.setForeground(Color.RED);

        loginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText();
                String id = idField.getText();

                try {
                    currentMember = library.tryUserLogin(name, id);
                    cardLayout.show(mainPanel, "User Home");
                }
                catch(IllegalArgumentException ex) {
                    errorLabel.setText(ex.getMessage());
                }
            }
        });

        panel.add(nameLabel);
        panel.add(nameExample);
        panel.add(nameField);
        panel.add(Box.createVerticalStrut(10));
        panel.add(idLabel);
        panel.add(idExample);
        panel.add(idField);
        panel.add(Box.createVerticalStrut(10));
        panel.add(loginButton);
        panel.add(errorLabel);

        return panel;
    }

    private JPanel createUserHomePanel() {
        JPanel panel = new JPanel();
        panel.add(new JLabel("UserHome (not implemented yet)"));
        return panel;
    }

    private JPanel createAdminLoginPanel() {
        JPanel panel = new JPanel();
        panel.add(new JLabel("AdminLogin (not implemented yet)"));
        return panel;
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Library System");
        GUI app = new GUI();
        Component contents = app.createComponents();
        frame.getContentPane().add(contents, BorderLayout.CENTER);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setVisible(true);
    }
}