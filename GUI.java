import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*; 
import java.util.List;
import java.time.LocalDate;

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
        JPanel adminBookDetailsPanel = createAdminBookDetailsPanel();
        JPanel adminBookLogPanel = createAdminBookLogPanel();
        JPanel adminAddBookPanel = createAdminAddBookPanel();
        JPanel adminMemberPanel = createAdminMemberPanel();
        JPanel adminMemberResultPanel = createAdminMemberResultPanel();
        JPanel adminMemberDetailsPanel = createAdminMemberDetailsPanel();
        JPanel adminMemberLogPanel = createAdminMemberLogPanel();
        JPanel adminAddMemberPanel = createAdminAddMemberPanel();
        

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
        mainPanel.add(adminBookDetailsPanel, "Admin Book Details");
        mainPanel.add(adminBookLogPanel,"Admin Book Log");
        mainPanel.add(adminAddBookPanel, "Admin Add Book");
        mainPanel.add(adminMemberPanel, "Admin Member");
        mainPanel.add(adminMemberResultPanel, "Admin Member Result");
        mainPanel.add(adminMemberDetailsPanel, "Admin Member Details");
        mainPanel.add(adminMemberLogPanel,"Admin Member Log");
        mainPanel.add(adminAddMemberPanel, "Admin Add Member");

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
        JButton goAdminAddBookButton = new JButton("Add Book");
        JButton goAdminMemberButton = new JButton("Members");
        JButton goAdminAddMemberButton = new JButton("Add Member");
        JButton logOutButton = new JButton("Log Out");

        Dimension buttonSize = new Dimension(200, 60);
        goAdminBookButton.setMaximumSize(buttonSize);
        goAdminAddBookButton.setMaximumSize(buttonSize);
        goAdminMemberButton.setMaximumSize(buttonSize);
        goAdminAddMemberButton.setMaximumSize(buttonSize);
        logOutButton.setMaximumSize(buttonSize);

        goAdminBookButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        goAdminAddBookButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        goAdminMemberButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        goAdminAddMemberButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        logOutButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        goAdminBookButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(mainPanel, "Admin Book");
            }
        });

        goAdminAddBookButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(mainPanel, "Admin Add Book");
            }
        });

        goAdminMemberButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(mainPanel, "Admin Member");
            }
        });

        goAdminAddMemberButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(mainPanel, "Admin Add Member");
            }
        });

        logOutButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(mainPanel, "Login Home");
            }
        });

        panel.add(goAdminBookButton);
        panel.add(Box.createVerticalStrut(20));
         panel.add(goAdminAddBookButton);
        panel.add(Box.createVerticalStrut(20));
        panel.add(goAdminMemberButton);
        panel.add(Box.createVerticalStrut(20));
         panel.add(goAdminAddMemberButton);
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

        if (searchResults.isEmpty()) {
            adminBookResultListPanel.add(new JLabel("No books found."));
        } else {
            for (Book book : searchResults) {
                JButton bookButton = new JButton(book.getTitle());
                bookButton.setAlignmentX(Component.LEFT_ALIGNMENT);
                bookButton.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        updateAdminBookDetailsPanel(book);
                        cardLayout.show(mainPanel, "Admin Book Details");
                    }
                });
                adminBookResultListPanel.add(bookButton);
            }
        }

        adminBookResultListPanel.revalidate();
        adminBookResultListPanel.repaint();
    }

    private JPanel IndividualBookDetailsPanel;

    private JPanel createAdminBookDetailsPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        IndividualBookDetailsPanel = new JPanel();
        IndividualBookDetailsPanel.setLayout(new BoxLayout(IndividualBookDetailsPanel, BoxLayout.Y_AXIS));

        JScrollPane scrollPane = new JScrollPane(IndividualBookDetailsPanel);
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

    private void updateAdminBookDetailsPanel(Book book) {
        IndividualBookDetailsPanel.removeAll();
        IndividualBookDetailsPanel.setLayout(new BoxLayout(IndividualBookDetailsPanel, BoxLayout.Y_AXIS));
        IndividualBookDetailsPanel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));

        JLabel titleLabel = new JLabel("Title: " + book.getTitle());
        JLabel authorLabel = new JLabel("Author: " + book.getAuthor());
        JLabel publisherLabel = new JLabel("Publisher: " + book.getPublisher());
        JLabel publicationDateLabel = new JLabel("Publication Date: " + book.getPublicationDate());
        JLabel isbnLabel = new JLabel("ISBN: " + book.getISBN());
        JLabel categoryLabel = new JLabel("Category: " + book.getCategory());
        JLabel availabilityLabel = new JLabel(book.getAvailableQuantity() + "/" + book.getQuantity() + " available");

        JButton logButton = new JButton("Log");
        for (ActionListener al : logButton.getActionListeners()) {
            logButton.removeActionListener(al);
        }
        
        logButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                List<Log> logs = library.searchLogsFromISBN(book.getISBN());
                updateAdminBookLogPanel(logs);
                cardLayout.show(mainPanel, "Admin Book Log");
            }
        });

        IndividualBookDetailsPanel.add(titleLabel);
        IndividualBookDetailsPanel.add(authorLabel);
        IndividualBookDetailsPanel.add(publisherLabel);
        IndividualBookDetailsPanel.add(publicationDateLabel);
        IndividualBookDetailsPanel.add(isbnLabel);
        IndividualBookDetailsPanel.add(categoryLabel);
        IndividualBookDetailsPanel.add(availabilityLabel);
        IndividualBookDetailsPanel.add(logButton);

        IndividualBookDetailsPanel.revalidate();
        IndividualBookDetailsPanel.repaint();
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
                cardLayout.show(mainPanel, "Admin Book Details");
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

    private JPanel createAdminAddBookPanel() {
        JPanel outerPanel = new JPanel();
        outerPanel.setLayout(new BorderLayout());

        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BorderLayout());

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));

        JLabel titleLabel = new JLabel("Title:");
        JTextField titleField = new JTextField(20);
        titleField.setPreferredSize(new Dimension(250, 30));
        JLabel titleErrorLabel = new JLabel();
        titleErrorLabel.setForeground(Color.RED);

        JLabel authorLabel = new JLabel("Author:");
        JTextField authorField = new JTextField(20);
        authorField.setPreferredSize(new Dimension(250, 30));
        JLabel authorErrorLabel = new JLabel();
        authorErrorLabel.setForeground(Color.RED);

        JLabel publisherLabel = new JLabel("Publisher:");
        JTextField publisherField = new JTextField(20);
        publisherField.setPreferredSize(new Dimension(250, 30));
        JLabel publisherErrorLabel = new JLabel();
        publisherErrorLabel.setForeground(Color.RED);

        JLabel pubDateLabel = new JLabel("Publication Date (ex. 2023-10-01):");
        JTextField pubDateField = new JTextField(20);
        pubDateField.setPreferredSize(new Dimension(250, 30));
        JLabel pubDateErrorLabel = new JLabel();
        pubDateErrorLabel.setForeground(Color.RED);

        JLabel isbnLabel = new JLabel("ISBN (13 digits):");
        JTextField isbnField = new JTextField(20);
        isbnField.setPreferredSize(new Dimension(250, 30));
        JLabel isbnErrorLabel = new JLabel();
        isbnErrorLabel.setForeground(Color.RED);

        JLabel categoryLabel = new JLabel("Category:");
        JTextField categoryField = new JTextField(20);
        categoryField.setPreferredSize(new Dimension(250, 30));
        JLabel categoryErrorLabel = new JLabel();
        categoryErrorLabel.setForeground(Color.RED);

        JLabel quantityLabel = new JLabel("Quantity:");
        JTextField quantityField = new JTextField(20);
        quantityField.setPreferredSize(new Dimension(250, 30));
        JLabel quantityErrorLabel = new JLabel();
        quantityErrorLabel.setForeground(Color.RED);

        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        titleField.setAlignmentX(Component.LEFT_ALIGNMENT);
        titleErrorLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        authorLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        authorField.setAlignmentX(Component.LEFT_ALIGNMENT);
        authorErrorLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        publisherLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        publisherField.setAlignmentX(Component.LEFT_ALIGNMENT);
        publisherErrorLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        pubDateLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        pubDateField.setAlignmentX(Component.LEFT_ALIGNMENT);
        pubDateErrorLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        isbnLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        isbnField.setAlignmentX(Component.LEFT_ALIGNMENT);
        isbnErrorLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        categoryLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        categoryField.setAlignmentX(Component.LEFT_ALIGNMENT);
        categoryErrorLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        quantityLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        quantityField.setAlignmentX(Component.LEFT_ALIGNMENT);
        quantityErrorLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(titleLabel);
        panel.add(titleField);
        panel.add(titleErrorLabel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(authorLabel);
        panel.add(authorField);
        panel.add(authorErrorLabel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(publisherLabel);
        panel.add(publisherField);
        panel.add(publisherErrorLabel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(pubDateLabel);
        panel.add(pubDateField);
        panel.add(pubDateErrorLabel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(isbnLabel);
        panel.add(isbnField);
        panel.add(isbnErrorLabel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(categoryLabel);
        panel.add(categoryField);
        panel.add(categoryErrorLabel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(quantityLabel);
        panel.add(quantityField);
        panel.add(quantityErrorLabel);
        panel.add(Box.createVerticalStrut(10));

        JButton addBookButton = new JButton("Add");
        addBookButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                titleErrorLabel.setText("");
                authorErrorLabel.setText("");
                publisherErrorLabel.setText("");
                pubDateErrorLabel.setText("");
                isbnErrorLabel.setText("");
                categoryErrorLabel.setText("");
                quantityErrorLabel.setText("");

                boolean hasError = false;

                String title = titleField.getText();
                if (title.isEmpty()) {
                    titleErrorLabel.setText("Required field.");
                    hasError = true;
                }

                String author = authorField.getText();
                if (author.isEmpty()) {
                    authorErrorLabel.setText("Required field.");
                    hasError = true;
                }

                String publisher = publisherField.getText();
                if (publisher.isEmpty()) {
                    publisherErrorLabel.setText("Required field.");
                    hasError = true;
                }

                String pubDate = pubDateField.getText();
                if (pubDate.isEmpty()) {
                    pubDateErrorLabel.setText("Required field.");
                    hasError = true;
                }

                String isbn = isbnField.getText();
                if (isbn.isEmpty()) {
                    isbnErrorLabel.setText("Required field.");
                    hasError = true;
                } else if (!isbn.matches("\\d{13}")) {
                    isbnErrorLabel.setText("Incorrect format(ex.0123456789123)");
                    hasError = true;
                } else if (library.getBookFromISBN(isbn) != null) {
                    isbnErrorLabel.setText("This ISBN is already registered.");
                    hasError = true;
                }

                String category = categoryField.getText();
                if (category.isEmpty()) {
                    categoryErrorLabel.setText("Required field.");
                    hasError = true;
                }

                String quantityStr = quantityField.getText();
                int quantity = 0;
                try {
                    quantity = Integer.parseInt(quantityStr);
                    if (quantity <= 0) {
                        quantityErrorLabel.setText("Must be a positive integer.");
                        hasError = true;
                    }
                } catch (NumberFormatException ex) {
                    quantityErrorLabel.setText("Must be an integer.");
                    hasError = true;
                }

                if (hasError) return;

                Book newBook = new Book(title, author, publisher, LocalDate.parse(pubDate), isbn, category, quantity, quantity);
                library.addBook(newBook);

                titleField.setText("");
                authorField.setText("");
                publisherField.setText("");
                pubDateField.setText("");
                isbnField.setText("");
                categoryField.setText("");
                quantityField.setText("");
                
                cardLayout.show(mainPanel, "Admin Home");
            }
        });

        JButton backButton = new JButton("Back");
        backButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                titleField.setText("");
                titleErrorLabel.setText("");
                authorField.setText("");
                authorErrorLabel.setText("");
                publisherField.setText("");
                publisherErrorLabel.setText("");
                pubDateField.setText("");
                pubDateErrorLabel.setText("");
                isbnField.setText("");
                isbnErrorLabel.setText("");
                categoryField.setText("");
                categoryErrorLabel.setText("");
                quantityField.setText("");
                quantityErrorLabel.setText("");
                
                cardLayout.show(mainPanel, "Admin Home");
            }
        });

        JPanel buttonRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        buttonRow.add(backButton);
        buttonRow.add(addBookButton);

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

        if (searchResults.isEmpty()) {
            adminMemberResultListPanel.add(new JLabel("No books found."));
        } else {
            for (Member member : searchResults) {
                JButton memberButton = new JButton(member.getName());
                memberButton.setAlignmentX(Component.LEFT_ALIGNMENT);
                memberButton.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        updateAdminMemberDetailsPanel(member);
                        cardLayout.show(mainPanel, "Admin Member Details");
                    }
                });
                adminMemberResultListPanel.add(memberButton);
            }
        }

        adminMemberResultListPanel.revalidate();
        adminMemberResultListPanel.repaint();
    }

    private JPanel IndividualMemberDetailsPanel;

    private JPanel createAdminMemberDetailsPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        IndividualMemberDetailsPanel = new JPanel();
        IndividualMemberDetailsPanel.setLayout(new BoxLayout(IndividualMemberDetailsPanel, BoxLayout.Y_AXIS));

        JScrollPane scrollPane = new JScrollPane(IndividualMemberDetailsPanel);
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

    private void updateAdminMemberDetailsPanel(Member member) {
        IndividualMemberDetailsPanel.removeAll();
        IndividualMemberDetailsPanel.setLayout(new BoxLayout(IndividualMemberDetailsPanel, BoxLayout.Y_AXIS));
        IndividualMemberDetailsPanel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));

        JLabel nameLabel = new JLabel("Name: " + member.getName());
        JLabel idLabel = new JLabel("ID: " + member.getID());
        JLabel phoneNumberLabel = new JLabel();
        String phoneNumber = member.getPhoneNumber();
        if (phoneNumber == null) {
            phoneNumberLabel.setText("Phone Number: -");
        }
        else {
            phoneNumberLabel.setText("Phone Number: " + phoneNumber);
        }
        JLabel emailLabel = new JLabel();
        String email = member.getEmail();
        if (email == null) {
            emailLabel.setText("Email: -");
        }
        else {
            emailLabel.setText("Email: " + email);
        }

        JButton logButton = new JButton("Log");
        for (ActionListener al : logButton.getActionListeners()) {
            logButton.removeActionListener(al);
        }
        
        logButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                List<Log> logs = library.searchLogsFromID(member.getID());
                updateAdminMemberLogPanel(logs);
                cardLayout.show(mainPanel, "Admin Member Log");
            }
        });

        IndividualMemberDetailsPanel.add(nameLabel);
        IndividualMemberDetailsPanel.add(idLabel);
        IndividualMemberDetailsPanel.add(phoneNumberLabel);
        IndividualMemberDetailsPanel.add(emailLabel);
        IndividualMemberDetailsPanel.add(logButton);

        IndividualMemberDetailsPanel.revalidate();
        IndividualMemberDetailsPanel.repaint();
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
                cardLayout.show(mainPanel, "Admin Member Details");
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

    private JPanel createAdminAddMemberPanel() {
        JPanel outerPanel = new JPanel();
        outerPanel.setLayout(new BorderLayout());

        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BorderLayout());

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));

        JLabel nameLabel = new JLabel("Name:");
        JTextField newNameField = new JTextField(20);
        newNameField.setPreferredSize(new Dimension(250,30));
        JLabel newNameErrorLabel = new JLabel();
        newNameErrorLabel.setForeground(Color.RED);

        JLabel idLabel = new JLabel("ID:");
        JTextField newIdField = new JTextField(20);
        newIdField.setPreferredSize(new Dimension(250,30));
        JLabel newIdErrorLabel = new JLabel();
        newIdErrorLabel.setForeground(Color.RED);

        JLabel phoneNumberLabel = new JLabel("Phone Number:");
        JTextField newPhoneNumberField = new JTextField(20);
        newPhoneNumberField.setPreferredSize(new Dimension(250,30));
        JLabel newPhoneNumberErrorLabel = new JLabel();
        newPhoneNumberErrorLabel.setForeground(Color.RED);

        JLabel emailLabel = new JLabel("Email:");
        JTextField newEmailField = new JTextField(20);
        newEmailField.setPreferredSize(new Dimension(250,30));
        JLabel newEmailErrorLabel = new JLabel();
        newEmailErrorLabel.setForeground(Color.RED);

        nameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        newNameField.setAlignmentX(Component.LEFT_ALIGNMENT);
        newNameErrorLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        idLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        newIdField.setAlignmentX(Component.LEFT_ALIGNMENT);
        newIdErrorLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        phoneNumberLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        newPhoneNumberField.setAlignmentX(Component.LEFT_ALIGNMENT);
        newPhoneNumberErrorLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        emailLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        newEmailField.setAlignmentX(Component.LEFT_ALIGNMENT);
        newEmailErrorLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton addMemberButton = new JButton("Add");
        addMemberButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                newNameErrorLabel.setText("");
                newIdErrorLabel.setText("");
                newPhoneNumberErrorLabel.setText("");
                newEmailErrorLabel.setText("");
                
                boolean hasError = false;

                String newName = newNameField.getText();
                if (newName.isEmpty()) {
                    newNameErrorLabel.setText("Required field.");
                    hasError = true;
                }else if (!newName.matches("[A-Z][a-z]+(\\s[A-Z][a-z]+)+")) {
                    newNameErrorLabel.setText("Incorrect format(ex.Taro Keio)");
                    hasError = true;
                }

                String newId = newIdField.getText();
                if(newId.isEmpty()) {
                    newIdErrorLabel.setText("Required field.");
                    hasError = true;
                } else if (!newId.matches("\\d{9}")) {
                    newIdErrorLabel.setText("Incorrect format(ex.012345678)");
                    hasError = true;
                } else if (library.getMemberFromID(newId) != null) {
                    newIdErrorLabel.setText("This ID is already used.");
                    hasError = true;
                }

                String newPhoneNumber = newPhoneNumberField.getText();
                String newEmail = newEmailField.getText();

                if (newPhoneNumber.equals("") && newEmail.equals("")) {
                    newPhoneNumberErrorLabel.setText("Must provide a way to contact.");
                    newEmailErrorLabel.setText("Must provide a way to contact.");
                    hasError = true;
                } else {
                    if (newPhoneNumber.equals("")) {
                        newPhoneNumber = null;
                    } else if (!newPhoneNumber.matches("0\\d{1,4}-\\d{1,4}-\\d{4}")) {
                        newPhoneNumberErrorLabel.setText("Incorrect format(ex.090-1234-5678)");
                        hasError = true;
                    }

                    if (newEmail.equals("")) {
                        newEmail = null;
                    } else if (!newEmail.matches("[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+")) {
                        newEmailErrorLabel.setText("Incorrect format(ex.taro@keio.jp)");
                        hasError = true;
                    }                   
                }

                if (hasError) return;

                library.addMember(new Member(newName, newId, newPhoneNumber, newEmail));
                newNameField.setText("");
                newNameErrorLabel.setText("");
                newIdField.setText("");
                newIdErrorLabel.setText("");
                newPhoneNumberField.setText("");
                newPhoneNumberErrorLabel.setText("");
                newEmailField.setText("");
                newEmailErrorLabel.setText("");
                cardLayout.show(mainPanel, "Admin Home");
            }
        });

        JButton backButton = new JButton("Back");
        backButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                newNameField.setText("");
                newNameErrorLabel.setText("");
                newIdField.setText("");
                newIdErrorLabel.setText("");
                newPhoneNumberField.setText("");
                newPhoneNumberErrorLabel.setText("");
                newEmailField.setText("");
                newEmailErrorLabel.setText("");
                cardLayout.show(mainPanel, "Admin Home");
            }
        });

        JPanel buttonRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        buttonRow.add(backButton);
        buttonRow.add(addMemberButton);

        panel.add(nameLabel);
        panel.add(newNameField);
        panel.add(newNameErrorLabel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(idLabel);
        panel.add(newIdField);
        panel.add(newIdErrorLabel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(phoneNumberLabel);
        panel.add(newPhoneNumberField);
        panel.add(newPhoneNumberErrorLabel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(emailLabel);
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

    public Library getLibrary() {
        return library;
    }
}