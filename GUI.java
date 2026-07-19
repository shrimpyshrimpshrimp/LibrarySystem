import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*; 
import java.util.List;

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
        JPanel userBorrowPanel = createUserBorrowPanel();
        JPanel borrowResultPanel = createBorrowResultPanel();
        JPanel borrowCheckPanel = createBorrowCheckPanel();
        JPanel userReturnPanel = createUserReturnPanel();
        JPanel userInfoPanel = createUserInfoPanel();
        JPanel adminLoginPanel = createAdminLoginPanel();
        

        mainPanel.add(loginHomePanel, "Login Home");
        mainPanel.add(userLoginPanel, "User Login");
        mainPanel.add(userHomePanel, "User Home");
        mainPanel.add(userBorrowPanel, "User Borrow");
        mainPanel.add(borrowResultPanel, "Borrow Result");
        mainPanel.add(borrowCheckPanel, "Borrow Check");
        mainPanel.add(userReturnPanel, "User Return");
        mainPanel.add(userInfoPanel, "User Info");
        mainPanel.add(adminLoginPanel, "Admin Login");
        cardLayout.show(mainPanel, "Login Home");

        return mainPanel;
    }

    private JPanel createLoginHomePanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(100, 100, 100, 100));

        JButton goUserLoginButton = new JButton("User");
        JButton goAdminLoginButton = new JButton("Admin");

        Dimension buttonSize = new Dimension(200, 60);
        goUserLoginButton.setMaximumSize(buttonSize);
        goAdminLoginButton.setMaximumSize(buttonSize);

        goUserLoginButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        goAdminLoginButton.setAlignmentX(Component.CENTER_ALIGNMENT);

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
        panel.add(Box.createVerticalStrut(20));
        panel.add(goAdminLoginButton);

        return panel;
    }

    private JPanel createUserLoginPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));

        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.WEST;

        JLabel nameLabel = new JLabel("Name:");
        JLabel nameExample = new JLabel("ex. Taro Keio");
        JTextField nameField = new JTextField(20);
        nameField.setPreferredSize(new Dimension(400, 35));

        JLabel idLabel = new JLabel("ID:");
        JLabel idExample = new JLabel("ex. 012345678");
        JTextField idField = new JTextField(20);
        idField.setPreferredSize(new Dimension(400, 35));

        JButton loginButton = new JButton("Login");
        JLabel errorLabel = new JLabel(" ");
        errorLabel.setForeground(Color.RED);

        loginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText();
                String id = idField.getText();
                try {
                    currentMember = library.tryUserLogin(name, id);
                    nameField.setText("");
                    idField.setText("");
                    errorLabel.setText(" ");
                    cardLayout.show(mainPanel, "User Home");
                }
                catch (IllegalArgumentException ex) {
                    errorLabel.setText(ex.getMessage());
                }
            }
        });

        gbc.gridy = 0; formPanel.add(nameLabel, gbc);
        gbc.gridy = 1; formPanel.add(nameExample, gbc);
        gbc.gridy = 2; formPanel.add(nameField, gbc);
        gbc.gridy = 3; formPanel.add(idLabel, gbc);
        gbc.gridy = 4; formPanel.add(idExample, gbc);
        gbc.gridy = 5; formPanel.add(idField, gbc);

        gbc.gridy = 6;
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(loginButton, gbc);

        gbc.gridy = 7;
        gbc.anchor = GridBagConstraints.WEST;
        formPanel.add(errorLabel, gbc);

        JPanel centerWrapper = new JPanel(new GridBagLayout());
        centerWrapper.add(formPanel);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton backButton = new JButton("Back");
        backButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                nameField.setText("");
                idField.setText("");
                errorLabel.setText(" ");
                cardLayout.show(mainPanel, "Login Home");

            }
        });
        bottomPanel.add(backButton);

        panel.add(centerWrapper, BorderLayout.CENTER);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createUserHomePanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));

        JButton goUserBorrowButton = new JButton("Borrow");
        JButton goUserReturnButton = new JButton("Return");
        JButton goUserInfoButton = new JButton("User Info");
        JButton logOutButton = new JButton("Log Out");

        Dimension buttonSize = new Dimension(200, 60);
        goUserBorrowButton.setMaximumSize(buttonSize);
        goUserReturnButton.setMaximumSize(buttonSize);
        goUserInfoButton.setMaximumSize(buttonSize);
        logOutButton.setMaximumSize(buttonSize);

        goUserBorrowButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        goUserReturnButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        goUserInfoButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        logOutButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        goUserBorrowButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(mainPanel, "User Borrow");
            }
        });

        goUserReturnButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(mainPanel, "User Return");
            }
        });

        goUserInfoButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(mainPanel, "User Info");
            }
        });

        logOutButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(mainPanel, "User Login");
            }
        });

        panel.add(goUserBorrowButton);
        panel.add(Box.createVerticalStrut(20));
        panel.add(goUserReturnButton);
        panel.add(Box.createVerticalStrut(20));
        panel.add(goUserInfoButton);
        panel.add(Box.createVerticalStrut(20));
        panel.add(logOutButton);
        
        return panel;
    }

    private JPanel createUserBorrowPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));

        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.CENTER;

        JLabel searchLabel = new JLabel("Title or ISBN");

        JTextField searchField = new JTextField(20);
        searchField.setPreferredSize(new Dimension(350, 35));

        JButton searchButton = new JButton("🔍");
        searchButton.setPreferredSize(new Dimension(50,35));

        searchButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String keyword = searchField.getText();
                searchField.setText("");
                List<Book> searchResult = library.searchBooks(keyword);
                updateBorrowResultPanel(searchResult);
                cardLayout.show(mainPanel, "Borrow Result");
            }
        });

        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        formPanel.add(searchLabel, gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(searchField, gbc);

        gbc.gridx = 1; gbc.gridy = 1;
        formPanel.add(searchButton, gbc);

        JPanel centerWrapper = new JPanel(new GridBagLayout());
        centerWrapper.add(formPanel);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton backButton = new JButton("Back");
        backButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                searchField.setText("");
                cardLayout.show(mainPanel, "User Home");
            }
        });
        bottomPanel.add(backButton);

        panel.add(centerWrapper, BorderLayout.CENTER);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel borrowResultListPanel;

    private JPanel createBorrowResultPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        borrowResultListPanel = new JPanel();
        borrowResultListPanel.setLayout(new BoxLayout(borrowResultListPanel, BoxLayout.Y_AXIS));

        JScrollPane scrollPane = new JScrollPane(borrowResultListPanel);
        scrollPane.setPreferredSize(new Dimension(400,250));

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton backButton = new JButton("Back");
        backButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(mainPanel, "User Borrow");
            }
        });
        bottomPanel.add(backButton);

        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        return panel;
    }

    private void updateBorrowResultPanel(List<Book> searchResults) {
        borrowResultListPanel.removeAll();

        if (searchResults.isEmpty()) {
            borrowResultListPanel.add(new JLabel("No books found."));
        } else {
            for (Book book : searchResults) {
                JButton bookButton = new JButton(book.getTitle());
                bookButton.setAlignmentX(Component.LEFT_ALIGNMENT);
                bookButton.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        updateBorrowCheckPanel(book);
                        cardLayout.show(mainPanel, "Borrow Check");
                    }
                });
                borrowResultListPanel.add(bookButton);
            }
        }

        borrowResultListPanel.revalidate();
        borrowResultListPanel.repaint();
    }

    private JLabel titleLabel;
    private JLabel authorLabel;
    private JLabel publisherLabel;
    private JLabel publicationDateLabel;
    private JLabel isbnLabel;
    private JLabel categoryLabel;
    private JLabel availabilityLabel;
    private JButton borrowButton;
    private JLabel borrowCheckErrorLabel;

    private JPanel createBorrowCheckPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));

        titleLabel = new JLabel();
        authorLabel = new JLabel();
        publisherLabel = new JLabel();
        publicationDateLabel = new JLabel();
        isbnLabel = new JLabel();
        categoryLabel = new JLabel();
        availabilityLabel = new JLabel();

        borrowButton = new JButton("Borrow");
        JButton backButton = new JButton("Back");

        backButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(mainPanel, "Borrow Result");
            }
        });

        JPanel buttonRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        buttonRow.add(backButton);
        buttonRow.add(borrowButton);


        borrowCheckErrorLabel = new JLabel();

        panel.add(titleLabel);
        panel.add(authorLabel);
        panel.add(publisherLabel);
        panel.add(publicationDateLabel);
        panel.add(isbnLabel);
        panel.add(categoryLabel);
        panel.add(availabilityLabel);
        panel.add(buttonRow);
        panel.add(borrowCheckErrorLabel);

        return panel;
    }

    private void updateBorrowCheckPanel(Book book) {
        titleLabel.setText("Title: " + book.getTitle());
        authorLabel.setText("Author: " + book.getAuthor());
        publisherLabel.setText("Publisher: " + book.getPublisher());
        publicationDateLabel.setText("Publication Date: " + book.getPublicationDate());
        isbnLabel.setText("ISBN: " + book.getISBN());
        categoryLabel.setText("Category: " + book.getCategory());
        availabilityLabel.setText(book.getAvailableQuantity() + "/" + book.getQuantity() + " available");

        for (ActionListener al : borrowButton.getActionListeners()) {
            borrowButton.removeActionListener(al);
        }
        
        borrowButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    library.borrowBook(book.getISBN(), currentMember.getID());
                    cardLayout.show(mainPanel, "User Home");
                } catch(IllegalStateException ex) {
                    borrowCheckErrorLabel.setText(ex.getMessage());
                }
            }
        });
    }

    private JPanel createUserReturnPanel() {
        JPanel panel = new JPanel();
        panel.add(new JLabel("UserReturn (not implemented yet)"));
        return panel;
    }

    private JPanel createUserInfoPanel() {
        JPanel panel = new JPanel();
        panel.add(new JLabel("UserInfo (not implemented yet)"));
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
        frame.setSize(600, 400);
        frame.setVisible(true);
    }
}