import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.util.*;

public class FitnessTrackerAppGUI {
    private static Map<Integer, User> userDatabase = new HashMap<>();
    private JFrame mainFrame;

    public FitnessTrackerAppGUI() {
        prepareGUI();
    }

    private void prepareGUI() {
        // Main Frame setup
        mainFrame = new JFrame("Fitness Tracker");
        mainFrame.setSize(400, 300);
        mainFrame.setLayout(new BorderLayout());
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Header
        JLabel headerLabel = new JLabel("Fitness Tracker", JLabel.CENTER);
        headerLabel.setFont(new Font("Arial", Font.BOLD, 20));
        mainFrame.add(headerLabel, BorderLayout.NORTH);

        // Buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(3, 1, 10, 10));
        JButton createUserButton = new JButton("Create New User");
        JButton loginButton = new JButton("Log In");
        JButton exitButton = new JButton("Exit");

        // Add buttons to panel
        buttonPanel.add(createUserButton);
        buttonPanel.add(loginButton);
        buttonPanel.add(exitButton);

        mainFrame.add(buttonPanel, BorderLayout.CENTER);

        // Button Actions
        createUserButton.addActionListener(e -> showCreateUserDialog());
        loginButton.addActionListener(e -> showLoginDialog());
        exitButton.addActionListener(e -> System.exit(0));

        mainFrame.setVisible(true);
    }

    private void showCreateUserDialog() {
        // User Input Dialog
        JTextField nameField = new JTextField();
        JTextField ageField = new JTextField();
        JTextField weightField = new JTextField();
        JTextField heightField = new JTextField();

        Object[] inputFields = {
                "Name:", nameField,
                "Age:", ageField,
                "Weight (kg):", weightField,
                "Height (cm):", heightField
        };

        int option = JOptionPane.showConfirmDialog(mainFrame, inputFields, "Create New User", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try {
                String name = nameField.getText();
                int age = Integer.parseInt(ageField.getText());
                double weight = Double.parseDouble(weightField.getText());
                double height = Double.parseDouble(heightField.getText());

                User newUser = new User(name, age, weight, height);
                userDatabase.put(newUser.getUserId(), newUser);
                JOptionPane.showMessageDialog(mainFrame, "User created successfully! Your User ID is: " + newUser.getUserId());
            } catch (Exception e) {
                JOptionPane.showMessageDialog(mainFrame, "Invalid input. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void showLoginDialog() {
        // User ID Input Dialog
        JTextField userIdField = new JTextField();

        Object[] inputFields = {"Enter your User ID:", userIdField};

        int option = JOptionPane.showConfirmDialog(mainFrame, inputFields, "Log In", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try {
                int userId = Integer.parseInt(userIdField.getText());
                User loggedInUser = userDatabase.get(userId);
                if (loggedInUser == null) {
                    JOptionPane.showMessageDialog(mainFrame, "Invalid User ID. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
                } else {
                    showFitnessMenu(loggedInUser);
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(mainFrame, "Invalid input. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void showFitnessMenu(User user) {
        // Fitness Menu Frame
        JFrame fitnessFrame = new JFrame("Fitness Tracker - Welcome " + user.getName());
        fitnessFrame.setSize(500, 400);
        fitnessFrame.setLayout(new GridLayout(0, 1, 10, 10));

        JButton addGoalButton = new JButton("Add a Fitness Goal");
        JButton viewGoalsButton = new JButton("View Fitness Goals");
        JButton logoutButton = new JButton("Log Out");

        fitnessFrame.add(addGoalButton);
        fitnessFrame.add(viewGoalsButton);
        fitnessFrame.add(logoutButton);

        addGoalButton.addActionListener(e -> showAddGoalDialog(user));
        viewGoalsButton.addActionListener(e -> user.viewGoals());
        logoutButton.addActionListener(e -> fitnessFrame.dispose());

        fitnessFrame.setVisible(true);
    }

    private void showAddGoalDialog(User user) {
        // Goal Input Dialog
        String[] categories = {"Calories", "Sleep Hours", "Workout Time", "Other"};
        JComboBox<String> categoryComboBox = new JComboBox<>(categories);
        JTextField descriptionField = new JTextField();
        JTextField targetValueField = new JTextField();
        JTextField deadlineField = new JTextField();

        Object[] inputFields = {
                "Category:", categoryComboBox,
                "Description:", descriptionField,
                "Target Value:", targetValueField,
                "Deadline (yyyy-mm-dd):", deadlineField
        };

        int option = JOptionPane.showConfirmDialog(mainFrame, inputFields, "Add Fitness Goal", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try {
                String category = (String) categoryComboBox.getSelectedItem();
                String description = descriptionField.getText();
                double targetValue = Double.parseDouble(targetValueField.getText());
                LocalDate deadline = deadlineField.getText().isEmpty() ? null : LocalDate.parse(deadlineField.getText());

                user.addGoal(category, description, targetValue, deadline);
                JOptionPane.showMessageDialog(mainFrame, "Goal added successfully!");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(mainFrame, "Invalid input. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(FitnessTrackerAppGUI::new);
    }
}
