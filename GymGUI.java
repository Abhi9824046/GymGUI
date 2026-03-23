package Coursework;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class GymGUI {
    private JFrame frame;
    private JTextField idField, nameField, locationField, phoneField, emailField, dobField, startDateField, referralField, paidAmountField, removalReasonField, trainerNameField;
    private JComboBox<String> planComboBox;
    private JRadioButton maleRadioButton, femaleRadioButton;
    private JTextArea outputArea;
    private ArrayList<GymMember> gymMembers;

    public GymGUI() {
        gymMembers = new ArrayList<>();
        initialize();
    }

    private void initialize() {
        frame = new JFrame("Gym Member Management");
        frame.setBounds(100, 100, 600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        frame.getContentPane().add(panel, BorderLayout.CENTER);
        panel.setLayout(new GridLayout(12, 2));

        panel.add(new JLabel("ID:"));
        idField = new JTextField();
        panel.add(idField);

        panel.add(new JLabel("Name:"));
        nameField = new JTextField();
        panel.add(nameField);

        panel.add(new JLabel("Location:"));
        locationField = new JTextField();
        panel.add(locationField);

        panel.add(new JLabel("Phone:"));
        phoneField = new JTextField();
        panel.add(phoneField);

        panel.add(new JLabel("Email:"));
        emailField = new JTextField();
        panel.add(emailField);

        panel.add(new JLabel("DOB:"));
        dobField = new JTextField();
        panel.add(dobField);

        panel.add(new JLabel("Membership Start Date:"));
        startDateField = new JTextField();
        panel.add(startDateField);

        panel.add(new JLabel("Referral Source:"));
        referralField = new JTextField();
        panel.add(referralField);

        panel.add(new JLabel("Paid Amount:"));
        paidAmountField = new JTextField();
        panel.add(paidAmountField);

        panel.add(new JLabel("Removal Reason:"));
        removalReasonField = new JTextField();
        panel.add(removalReasonField);

        panel.add(new JLabel("Trainer Name:"));
        trainerNameField = new JTextField();
        panel.add(trainerNameField);

        // Plan Selection (For Regular Members)
        panel.add(new JLabel("Plan:"));
        planComboBox = new JComboBox<>(new String[] {"Basic", "Standard", "Deluxe"});
        panel.add(planComboBox);

        // Gender Selection
        panel.add(new JLabel("Gender:"));
        maleRadioButton = new JRadioButton("Male");
        femaleRadioButton = new JRadioButton("Female");
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(maleRadioButton);
        genderGroup.add(femaleRadioButton);
        panel.add(maleRadioButton);
        panel.add(femaleRadioButton);

        // Output Area
        outputArea = new JTextArea();
        outputArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(outputArea);
        frame.getContentPane().add(scrollPane, BorderLayout.SOUTH);

        // Button to create a new Regular or Premium member
        JButton createButton = new JButton("Create Member");
        createButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                createNewMember();
            }
        });
        panel.add(createButton);

        frame.setVisible(true);
    }

    private void createNewMember() {
        int id = Integer.parseInt(idField.getText());
        String name = nameField.getText();
        String location = locationField.getText();
        String phone = phoneField.getText();
        String email = emailField.getText();
        String gender = maleRadioButton.isSelected() ? "Male" : "Female";
        String dob = dobField.getText();
        String startDate = startDateField.getText();
        String referralSource = referralField.getText();
        double paidAmount = Double.parseDouble(paidAmountField.getText());
        String removalReason = removalReasonField.getText();
        String trainerName = trainerNameField.getText();

        // Create a RegularMember (just as an example)
        RegularMember newMember = new RegularMember(id, name, location, phone, email, gender, dob, startDate, referralSource);

        // Display member details
        outputArea.append("New Member Created: \n");
        newMember.displayInformation();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new GymGUI();
        });
    }
}

