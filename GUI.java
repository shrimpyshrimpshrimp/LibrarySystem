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
    private String adminPassword;

    public GUI() {
        library = new Library();
        library.loadAll();
        currentMember = null;
        adminPassword = "admin";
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
        JPanel returnCheckPanel = createReturnCheckPanel();
        JPanel userInfoPanel = createUserInfoPanel();
        JPanel adminLoginPanel = createAdminLoginPanel();
        JPanel adminHomePanel = createAdminHomePanel();
        JPanel adminBookPanel = createAdminBookPanel();
        JPanel adminBookResultPanel = createAdminBookResultPanel();
        JPanel adminBookLogPanel = createAdminBookLogPanel();
        JPanel adminMemberPanel = createAdminMemberPanel();
        JPanel adminMemberResultPanel = createAdminMemberResultPanel();
        JPanel adminMemberLogPanel = createAdminMemberLogPanel();
        

        mainPanel.add(loginHomePanel, "Login Home");
        mainPanel.add(userLoginPanel, "User Login");
        mainPanel.add(userHomePanel, "User Home");
        mainPanel.add(userBorrowPanel, "User Borrow");
        mainPanel.add(borrowResultPanel, "Borrow Result");
        mainPanel.add(borrowCheckPanel, "Borrow Check");
        mainPanel.add(userReturnPanel, "User Return");
        mainPanel.add(returnCheckPanel, "Return Check");
        mainPanel.add(userInfoPanel, "User Info");
        mainPanel.add(adminLoginPanel, "Admin Login");
        mainPanel.add(adminHomePanel, "Admin Home");
        mainPanel.add(adminBookPanel, "Admin Book");
        mainPanel.add(adminBookResultPanel, "Admin Book Result");
        mainPanel.add(adminBookLogPanel,"Admin Book Log");
        mainPanel.add(adminMemberPanel, "Admin Member");
        mainPanel.add(adminMemberResultPanel, "Admin Member Result");
        mainPanel.add(adminMemberLogPanel,"Admin Member Log");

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
                    errorLabel.setText("");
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
                List<Log> myLogs = library.searchLogsFromID(currentMember.getID());
                updateUserReturnPanel(myLogs);
                cardLayout.show(mainPanel, "User Return");
            }
        });

        goUserInfoButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                updateUserInfoPanel();
                cardLayout.show(mainPanel, "User Info");
            }
        });

        logOutButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(mainPanel, "Login Home");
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

        if (searchResults == null) {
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

    private JPanel returnResultListPanel;

    private JPanel createUserReturnPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        returnResultListPanel = new JPanel();
        returnResultListPanel.setLayout(new BoxLayout(returnResultListPanel, BoxLayout.Y_AXIS));

        JScrollPane scrollPane = new JScrollPane(returnResultListPanel);
        scrollPane.setPreferredSize(new Dimension(400,250));

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton backButton = new JButton("Back");
        backButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(mainPanel, "User Home");
            }
        });
        bottomPanel.add(backButton);

        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        return panel;
    }

    private void updateUserReturnPanel(List<Log> myLogs) {
        returnResultListPanel.removeAll();

        if (myLogs.isEmpty()) {
            returnResultListPanel.add(new JLabel("No books to return."));
        } else {
            for (Log log : myLogs) {
                Book book = library.getBookFromISBN(log.getISBN());
                JButton logButton = new JButton(book.getTitle());
                logButton.setAlignmentX(Component.LEFT_ALIGNMENT);
                logButton.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        updateReturnCheckPanel(book, log);
                        cardLayout.show(mainPanel, "Return Check");
                    }
                });
                returnResultListPanel.add(logButton);
            }
        }

        returnResultListPanel.revalidate();
        returnResultListPanel.repaint();
    }

    private JLabel titleLabel2;
    private JLabel authorLabel2;
    private JLabel dateBorrowLabel;
    private JButton returnButton;
    private JLabel returnCheckErrorLabel;

    private JPanel createReturnCheckPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));

        titleLabel2 = new JLabel();
        authorLabel2 = new JLabel();
        dateBorrowLabel = new JLabel();

        returnButton = new JButton("Return");
        JButton backButton = new JButton("Back");

        backButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(mainPanel, "User Return");
            }
        });

        JPanel buttonRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        buttonRow.add(backButton);
        buttonRow.add(returnButton);


        returnCheckErrorLabel = new JLabel();

        panel.add(titleLabel2);
        panel.add(authorLabel2);
        panel.add(dateBorrowLabel);
        panel.add(buttonRow);
        panel.add(returnCheckErrorLabel);

        return panel;
    }

    private void updateReturnCheckPanel(Book book, Log log) {
        titleLabel2.setText("Title: " + book.getTitle());
        authorLabel2.setText("Author: " + book.getAuthor());
        dateBorrowLabel.setText("Date Borrowed: " + log.getDateBorrow());

        for (ActionListener al : returnButton.getActionListeners()) {
            returnButton.removeActionListener(al);
        }
        
        returnButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    library.returnBook(book.getISBN(), currentMember.getID());
                    cardLayout.show(mainPanel, "User Home");
                } catch(IllegalStateException ex) {
                    returnCheckErrorLabel.setText(ex.getMessage());
                }
            }
        });

    }

    private JLabel nameLabel2;
    private JLabel idLabel2;
    private JLabel phoneNumberLabel2;
    private JLabel emailLabel2;

    private JPanel createUserInfoPanel() {
        JPanel outerPanel = new JPanel();
        outerPanel.setLayout(new BorderLayout());

        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BorderLayout());

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));

        JLabel nameLabel = new JLabel("Name:");
        nameLabel2 = new JLabel();
        JTextField newNameField = new JTextField(20);
        newNameField.setPreferredSize(new Dimension(250,30));
        JLabel newNameErrorLabel = new JLabel();
        newNameErrorLabel.setForeground(Color.RED);

        JLabel idLabel1 = new JLabel("ID:");
        idLabel2 = new JLabel();
        JLabel idLabel3 = new JLabel("You cannot change this field.");
        idLabel3.setForeground(Color.RED);

        JLabel phoneNumberLabel = new JLabel("Phone Number:");
        phoneNumberLabel2 = new JLabel();
        JLabel phoneNumberLabel3 = new JLabel("type \"delete\" to remove info");
        JTextField newPhoneNumberField = new JTextField(20);
        newPhoneNumberField.setPreferredSize(new Dimension(250,30));
        JLabel newPhoneNumberErrorLabel = new JLabel();
        newPhoneNumberErrorLabel.setForeground(Color.RED);

        JLabel emailLabel = new JLabel("Email:");
        emailLabel2 = new JLabel();
        JLabel emailLabel3 = new JLabel("type \"delete\" to remove info");
        JTextField newEmailField = new JTextField(20);
        newEmailField.setPreferredSize(new Dimension(250,30));
        JLabel newEmailErrorLabel = new JLabel();
        newEmailErrorLabel.setForeground(Color.RED);

        nameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        nameLabel2.setAlignmentX(Component.LEFT_ALIGNMENT);
        newNameField.setAlignmentX(Component.LEFT_ALIGNMENT);
        newNameErrorLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        idLabel1.setAlignmentX(Component.LEFT_ALIGNMENT);
        idLabel2.setAlignmentX(Component.LEFT_ALIGNMENT);
        idLabel3.setAlignmentX(Component.LEFT_ALIGNMENT);
        newPhoneNumberField.setAlignmentX(Component.LEFT_ALIGNMENT);
        phoneNumberLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        phoneNumberLabel2.setAlignmentX(Component.LEFT_ALIGNMENT);
        phoneNumberLabel3.setAlignmentX(Component.LEFT_ALIGNMENT);
        newPhoneNumberErrorLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        emailLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        emailLabel2.setAlignmentX(Component.LEFT_ALIGNMENT);
        emailLabel3.setAlignmentX(Component.LEFT_ALIGNMENT);
        newEmailField.setAlignmentX(Component.LEFT_ALIGNMENT);
        newEmailErrorLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton updateUserInfoButton = new JButton("Update");
        updateUserInfoButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String newName = newNameField.getText();
                if (!newName.equals("")) {
                    if (newName.matches("[A-Z][a-z]+(\\s[A-Z][a-z]+)+")) {
                        currentMember.setName(newName);
                        nameLabel2.setText(newName);
                        newNameField.setText("");
                        newNameErrorLabel.setText("");
                    }
                    else {
                        newNameField.setText("");
                        newNameErrorLabel.setText("Incorrect Format(ex.Taro Keio)");
                    }
                }

                String newPhoneNumber = newPhoneNumberField.getText();
                String newEmail = newEmailField.getText();
                if (newPhoneNumber.equals("delete") && newEmail.equals("delete")) {
                    newPhoneNumberField.setText("");
                    newPhoneNumberErrorLabel.setText("Must provide a way to contact.");

                    newEmailField.setText("");
                    newEmailErrorLabel.setText("Must provide a way to contact.");
                }
                else if (newPhoneNumber.equals("delete") && currentMember.getEmail() == null) {
                    newPhoneNumberField.setText("");
                    newPhoneNumberErrorLabel.setText("Must provide a way to contact.");
                }
                else if (currentMember.getPhoneNumber() == null && newEmail.equals("delete")) {
                    newEmailField.setText("");
                    newEmailErrorLabel.setText("Must provide a way to contact.");
                }
                else {
                    if (newPhoneNumber.equals("delete")) {
                        currentMember.setPhoneNumber(null);
                        phoneNumberLabel2.setText("-");
                        newPhoneNumberField.setText("");
                        newPhoneNumberErrorLabel.setText("");
                    }
                    else if (!newPhoneNumber.equals("")) {
                        if (newPhoneNumber.matches("0\\d{1,4}-\\d{1,4}-\\d{4}")) {
                            currentMember.setPhoneNumber(newPhoneNumber);
                            phoneNumberLabel2.setText(newPhoneNumber);
                            newPhoneNumberField.setText("");
                            newPhoneNumberErrorLabel.setText("");
                        }
                        else {
                            newPhoneNumberField.setText("");
                            newPhoneNumberErrorLabel.setText("Incorrect Format(ex.090-1234-5678)");
                        }
                    }

                    if (newEmail.equals("delete")) {
                        currentMember.setEmail(null);
                        emailLabel2.setText("-");
                        newEmailField.setText("");
                        newEmailErrorLabel.setText("");
                    }
                    else if (!newEmail.equals("")) {
                        if (newEmail.matches("[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+")) {
                            currentMember.setEmail(newEmail);
                            emailLabel2.setText(newEmail);
                            newEmailField.setText("");
                            newEmailErrorLabel.setText("");
                        }
                        else {
                            newEmailField.setText("");
                            newEmailErrorLabel.setText("Incorrect Format(ex.taro@keio.jp)");
                        }
                    }
                }
            }
        });

        JButton backButton = new JButton("Back");
        backButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                newNameField.setText("");
                newNameErrorLabel.setText("");
                newPhoneNumberField.setText("");
                newPhoneNumberErrorLabel.setText("");
                newEmailField.setText("");
                newEmailErrorLabel.setText("");
                cardLayout.show(mainPanel, "User Home");
            }
        });

        JPanel buttonRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        buttonRow.add(backButton);
        buttonRow.add(updateUserInfoButton);

        panel.add(nameLabel);
        panel.add(nameLabel2);
        panel.add(Box.createVerticalStrut(5));
        panel.add(newNameField);
        panel.add(newNameErrorLabel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(idLabel1);
        panel.add(idLabel2);
        panel.add(idLabel3);
        panel.add(Box.createVerticalStrut(10));
        panel.add(phoneNumberLabel);
        panel.add(phoneNumberLabel2);
        panel.add(Box.createVerticalStrut(5));
        panel.add(phoneNumberLabel3);
        panel.add(newPhoneNumberField);
        panel.add(newPhoneNumberErrorLabel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(emailLabel);
        panel.add(emailLabel2);
        panel.add(Box.createVerticalStrut(5));
        panel.add(emailLabel3);
        panel.add(newEmailField);
        panel.add(newEmailErrorLabel);

        JPanel centerWrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
        centerWrapper.add(panel);

        contentPanel.add(centerWrapper, BorderLayout.CENTER);
        contentPanel.add(buttonRow, BorderLayout.SOUTH);

        JScrollPane scrollPane = new JScrollPane(contentPanel);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        outerPanel.add(scrollPane, BorderLayout.CENTER);

        return outerPanel;
    }

    private void updateUserInfoPanel() {
        nameLabel2.setText(currentMember.getName());
        idLabel2.setText(currentMember.getID());
        String currentPhoneNumber = currentMember.getPhoneNumber();
        if (currentPhoneNumber == null) {
            phoneNumberLabel2.setText("-");
        }
        else {
            phoneNumberLabel2.setText(currentPhoneNumber);
        }
        String currentEmail = currentMember.getEmail();
        if (currentEmail == null) {
            emailLabel2.setText("-");
        }
        else {
            emailLabel2.setText(currentEmail);
        }
    }

    private JPanel createAdminLoginPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));

        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.WEST;

        JLabel passwordLabel = new JLabel("Password:");
        JTextField passwordField = new JTextField(20);
        passwordField.setPreferredSize(new Dimension(400, 35));

        JButton loginButton = new JButton("Login");
        JLabel errorLabel = new JLabel(" ");
        errorLabel.setForeground(Color.RED);

        loginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String password = passwordField.getText();
                if (password.equals(adminPassword)) {
                    passwordField.setText("");
                    errorLabel.setText("");
                    cardLayout.show(mainPanel, "Admin Home");
                }
                else {
                    passwordField.setText("");
                    errorLabel.setText("wrong password");
                }
            }
        });

        gbc.gridy = 0; formPanel.add(passwordLabel, gbc);
        gbc.gridy = 1; formPanel.add(passwordField, gbc);

        gbc.gridy = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(loginButton, gbc);

        gbc.gridy = 3;
        gbc.anchor = GridBagConstraints.WEST;
        formPanel.add(errorLabel, gbc);

        JPanel centerWrapper = new JPanel(new GridBagLayout());
        centerWrapper.add(formPanel);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton backButton = new JButton("Back");
        backButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                passwordField.setText("");
                errorLabel.setText(" ");
                cardLayout.show(mainPanel, "Login Home");
            }
        });
        bottomPanel.add(backButton);

        panel.add(centerWrapper, BorderLayout.CENTER);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createAdminHomePanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));

        JButton goAdminBookButton = new JButton("Books");
        JButton goAdminMemberButton = new JButton("Members");
        JButton logOutButton = new JButton("Log Out");

        Dimension buttonSize = new Dimension(200, 60);
        goAdminBookButton.setMaximumSize(buttonSize);
        goAdminMemberButton.setMaximumSize(buttonSize);
        logOutButton.setMaximumSize(buttonSize);

        goAdminBookButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        goAdminMemberButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        logOutButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        goAdminBookButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(mainPanel, "Admin Book");
            }
        });

        goAdminMemberButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(mainPanel, "Admin Member");
            }
        });

        logOutButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(mainPanel, "Login Home");
            }
        });

        panel.add(goAdminBookButton);
        panel.add(Box.createVerticalStrut(20));
        panel.add(goAdminMemberButton);
        panel.add(Box.createVerticalStrut(20));
        panel.add(logOutButton);
        
        return panel;
    }

    private JPanel createAdminBookPanel() {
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
                updateAdminBookResultPanel(searchResult);
                cardLayout.show(mainPanel, "Admin Book Result");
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
                cardLayout.show(mainPanel, "Admin Home");
            }
        });
        bottomPanel.add(backButton);

        panel.add(centerWrapper, BorderLayout.CENTER);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel adminBookResultListPanel;

    private JPanel createAdminBookResultPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        adminBookResultListPanel = new JPanel();
        adminBookResultListPanel.setLayout(new BoxLayout(adminBookResultListPanel, BoxLayout.Y_AXIS));

        JScrollPane scrollPane = new JScrollPane(adminBookResultListPanel);
        scrollPane.setPreferredSize(new Dimension(400,250));

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton backButton = new JButton("Back");
        backButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(mainPanel, "Admin Book");
            }
        });
        bottomPanel.add(backButton);

        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        return panel;
    }

    private void updateAdminBookResultPanel(List<Book> searchResults) {
        adminBookResultListPanel.removeAll();

        if (searchResults == null) {
            adminBookResultListPanel.add(new JLabel("No books found."));
        } else {
            for (Book book : searchResults) {
                JButton bookButton = new JButton(book.getTitle());
                bookButton.setAlignmentX(Component.LEFT_ALIGNMENT);
                bookButton.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        List<Log> logs = library.searchLogsFromISBN(book.getISBN());
                        updateAdminBookLogPanel(logs);
                        cardLayout.show(mainPanel, "Admin Book Log");
                    }
                });
                adminBookResultListPanel.add(bookButton);
            }
        }

        adminBookResultListPanel.revalidate();
        adminBookResultListPanel.repaint();
    }

    private JPanel IndividualBookLogPanel;

    private JPanel createAdminBookLogPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        IndividualBookLogPanel = new JPanel();
        IndividualBookLogPanel.setLayout(new BoxLayout(IndividualBookLogPanel, BoxLayout.Y_AXIS));

        JScrollPane scrollPane = new JScrollPane(IndividualBookLogPanel);
        scrollPane.setPreferredSize(new Dimension(400,250));

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton backButton = new JButton("Back");
        backButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(mainPanel, "Admin Book Result");
            }
        });
        bottomPanel.add(backButton);

        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        return panel;
    }

    private void updateAdminBookLogPanel(List<Log> searchResults) {
        IndividualBookLogPanel.removeAll();

        if (searchResults.isEmpty()) {
            IndividualBookLogPanel.add(new JLabel("No logs found."));
        } else {
            IndividualBookLogPanel.add(new JLabel("Name, ID, Date Borrowed, Date Returned"));
            IndividualBookLogPanel.add(Box.createVerticalStrut(20));

            searchResults.sort(Comparator.comparing(Log::getDateBorrow));
            for (Log log : searchResults) {
                Member member = library.getMemberFromID(log.getID());
                JLabel logLabel = new JLabel(member.getName() + ", " + member.getID() + ", " + log.getDateBorrow() + ", " + (log.getDateReturn() != null ? log.getDateReturn() : "-"));
                if (log.isOverdue()) {
                    logLabel.setForeground(Color.RED);
                }
                IndividualBookLogPanel.add(logLabel);
            }
        }

        IndividualBookLogPanel.revalidate();
        IndividualBookLogPanel.repaint();
    }

    private JPanel createAdminMemberPanel() {
         JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));

        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.CENTER;

        JLabel searchLabel = new JLabel("Name or ID");

        JTextField searchField = new JTextField(20);
        searchField.setPreferredSize(new Dimension(350, 35));

        JButton searchButton = new JButton("🔍");
        searchButton.setPreferredSize(new Dimension(50,35));

        searchButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String keyword = searchField.getText();
                searchField.setText("");
                List<Member> searchResult = library.searchMembers(keyword);
                updateAdminMemberResultPanel(searchResult);
                cardLayout.show(mainPanel, "Admin Member Result");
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
                cardLayout.show(mainPanel, "Admin Home");
            }
        });
        bottomPanel.add(backButton);

        panel.add(centerWrapper, BorderLayout.CENTER);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel adminMemberResultListPanel;

    private JPanel createAdminMemberResultPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        adminMemberResultListPanel = new JPanel();
        adminMemberResultListPanel.setLayout(new BoxLayout(adminMemberResultListPanel, BoxLayout.Y_AXIS));

        JScrollPane scrollPane = new JScrollPane(adminMemberResultListPanel);
        scrollPane.setPreferredSize(new Dimension(400,250));

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton backButton = new JButton("Back");
        backButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(mainPanel, "Admin Member");
            }
        });
        bottomPanel.add(backButton);

        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        return panel;
    }

    private void updateAdminMemberResultPanel(List<Member> searchResults) {
        adminMemberResultListPanel.removeAll();

        if (searchResults == null) {
            adminMemberResultListPanel.add(new JLabel("No books found."));
        } else {
            for (Member member : searchResults) {
                JButton memberButton = new JButton(member.getName());
                memberButton.setAlignmentX(Component.LEFT_ALIGNMENT);
                memberButton.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        List<Log> logs = library.searchLogsFromID(member.getID());
                        updateAdminMemberLogPanel(logs);
                        cardLayout.show(mainPanel, "Admin Member Log");
                    }
                });
                adminMemberResultListPanel.add(memberButton);
            }
        }

        adminMemberResultListPanel.revalidate();
        adminMemberResultListPanel.repaint();
    }

    private JPanel IndividualMemberLogPanel;

    private JPanel createAdminMemberLogPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        IndividualMemberLogPanel = new JPanel();
        IndividualMemberLogPanel.setLayout(new BoxLayout(IndividualMemberLogPanel, BoxLayout.Y_AXIS));

        JScrollPane scrollPane = new JScrollPane(IndividualMemberLogPanel);
        scrollPane.setPreferredSize(new Dimension(400,250));

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton backButton = new JButton("Back");
        backButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(mainPanel, "Admin Member Result");
            }
        });
        bottomPanel.add(backButton);

        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        return panel;
    }

    private void updateAdminMemberLogPanel(List<Log> searchResults) {
        IndividualMemberLogPanel.removeAll();

        if (searchResults.isEmpty()) {
            IndividualMemberLogPanel.add(new JLabel("No logs found."));
        } else {
            IndividualMemberLogPanel.add(new JLabel("Book, ISBN, Date Borrowed, Date Returned"));
            IndividualMemberLogPanel.add(Box.createVerticalStrut(20));

            searchResults.sort(Comparator.comparing(Log::getDateBorrow));
            for (Log log : searchResults) {
                Book book = library.getBookFromISBN(log.getISBN());
                JLabel logLabel = new JLabel(book.getTitle() + ", " + book.getISBN() + ", " + log.getDateBorrow() + ", " + (log.getDateReturn() != null ? log.getDateReturn() : "-"));
                if (log.isOverdue()) {
                    logLabel.setForeground(Color.RED);
                }
                IndividualMemberLogPanel.add(logLabel);
            }
        }

        IndividualMemberLogPanel.revalidate();
        IndividualMemberLogPanel.repaint();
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