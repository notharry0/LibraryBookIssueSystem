import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

/**
 * Library Book Issue System - Assignment 3
 * Student: Haris Mehmood | Registration No: L1S23BSSE0091
 */
public class LibraryBookIssueSystem extends JFrame {
    private final JTextField nameField = new JTextField(22);
    private final JTextField rollField = new JTextField(22);
    private final JComboBox<String> categoryBox =
            new JComboBox<>(new String[]{"Select category", "Programming", "AI", "Databases", "Networking"});
    private final JRadioButton newEdition = new JRadioButton("New Edition");
    private final JRadioButton oldEdition = new JRadioButton("Old Edition");
    private final JTextField issueDateField = new JTextField("2026-12-22", 22);
    private final JTextField returnDateField = new JTextField("2026-12-29", 22);
    private final JTextArea remarksArea = new JTextArea(4, 22);

    public LibraryBookIssueSystem() {
        setTitle("Library Book Issue System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(680, 650);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel root = new JPanel(new BorderLayout(12, 12));
        root.setBorder(new EmptyBorder(22, 28, 22, 28));
        root.setBackground(new Color(245, 247, 251));

        JLabel heading = new JLabel("LIBRARY BOOK ISSUE", SwingConstants.CENTER);
        heading.setFont(new Font("SansSerif", Font.BOLD, 25));
        heading.setForeground(new Color(29, 55, 91));
        JLabel subheading = new JLabel("Student book request form", SwingConstants.CENTER);
        subheading.setForeground(new Color(90, 105, 125));

        JPanel top = new JPanel(new GridLayout(2, 1, 4, 4));
        top.setOpaque(false);
        top.add(heading);
        top.add(subheading);
        root.add(top, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 226, 235)),
                new EmptyBorder(18, 20, 18, 20)));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(8, 8, 8, 8);
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;

        int row = 0;
        addRow(form, c, row++, "Student Name", nameField);
        addRow(form, c, row++, "Roll Number (digits only)", rollField);
        addRow(form, c, row++, "Book Category", categoryBox);

        ButtonGroup editionGroup = new ButtonGroup();
        editionGroup.add(newEdition);
        editionGroup.add(oldEdition);
        JPanel editionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        editionPanel.setOpaque(false);
        editionPanel.add(newEdition);
        editionPanel.add(oldEdition);
        addRow(form, c, row++, "Book Type", editionPanel);

        addRow(form, c, row++, "Issue Date (YYYY-MM-DD)", issueDateField);
        addRow(form, c, row++, "Return Date (YYYY-MM-DD)", returnDateField);

        remarksArea.setLineWrap(true);
        remarksArea.setWrapStyleWord(true);
        JScrollPane remarksScroll = new JScrollPane(remarksArea);
        addRow(form, c, row++, "Remarks (optional)", remarksScroll);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 14, 4));
        buttons.setOpaque(false);
        JButton issueButton = createButton("Issue Book", new Color(35, 112, 83));
        JButton resetButton = createButton("Reset", new Color(75, 97, 125));
        JButton exitButton = createButton("Exit", new Color(160, 66, 66));
        buttons.add(issueButton);
        buttons.add(resetButton);
        buttons.add(exitButton);

        issueButton.addActionListener(e -> issueBook());
        resetButton.addActionListener(e -> resetForm());
        exitButton.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(this, "Are you sure you want to exit?",
                    "Confirm Exit", JOptionPane.YES_NO_OPTION);
            if (choice == JOptionPane.YES_OPTION) dispose();
        });

        JPanel center = new JPanel(new BorderLayout(0, 14));
        center.setOpaque(false);
        center.add(form, BorderLayout.CENTER);
        center.add(buttons, BorderLayout.SOUTH);
        root.add(center, BorderLayout.CENTER);
        setContentPane(root);
    }

    private void addRow(JPanel panel, GridBagConstraints c, int row, String label, Component input) {
        c.gridy = row;
        c.gridx = 0;
        c.weightx = 0;
        c.gridwidth = 1;
        JLabel jLabel = new JLabel(label);
        jLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        panel.add(jLabel, c);
        c.gridx = 1;
        c.weightx = 1;
        panel.add(input, c);
    }

    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setFont(new Font("SansSerif", Font.BOLD, 13));
        button.setBorder(new EmptyBorder(10, 18, 10, 18));
        return button;
    }

    private void issueBook() {
        try {
            String studentName = nameField.getText().trim();
            String rollText = rollField.getText().trim();

            if (studentName.isEmpty() || rollText.isEmpty()
                    || issueDateField.getText().trim().isEmpty()
                    || returnDateField.getText().trim().isEmpty()) {
                throw new EmptyFieldException("Please complete all required fields.");
            }

            int rollNumber;
            try {
                if (!rollText.matches("\\d+")) {
                    throw new NumberFormatException("Roll number must contain digits only.");
                }
                rollNumber = Integer.parseInt(rollText);
            } catch (NumberFormatException ex) {
                throw new InvalidRollNumberException("Invalid roll number. Enter digits only.");
            }

            String category = (String) categoryBox.getSelectedItem();
            if (category == null || category.equals("Select category")
                    || (!newEdition.isSelected() && !oldEdition.isSelected())) {
                throw new NullSelectionException("Please select a book category and book type.");
            }

            LocalDate issueDate;
            LocalDate returnDate;
            try {
                issueDate = LocalDate.parse(issueDateField.getText().trim());
                returnDate = LocalDate.parse(returnDateField.getText().trim());
            } catch (DateTimeParseException ex) {
                throw new InvalidDateException("Enter dates in YYYY-MM-DD format.");
            }

            if (returnDate.isBefore(issueDate)) {
                throw new InvalidDateException("Return date cannot be earlier than issue date.");
            }

            String bookType = newEdition.isSelected() ? "New Edition" : "Old Edition";
            String message = "Book issue request submitted successfully!\n\n"
                    + "Student: " + studentName + "\n"
                    + "Roll Number: " + rollNumber + "\n"
                    + "Category: " + category + "\n"
                    + "Book Type: " + bookType + "\n"
                    + "Issue Date: " + issueDate + "\n"
                    + "Return Date: " + returnDate;
            JOptionPane.showMessageDialog(this, message, "Request Successful",
                    JOptionPane.INFORMATION_MESSAGE);

        } catch (EmptyFieldException | InvalidRollNumberException
                 | InvalidDateException | NullSelectionException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Input Error",
                    JOptionPane.ERROR_MESSAGE);
        } finally {
            JOptionPane.showMessageDialog(this, "Operation Completed",
                    "Status", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void resetForm() {
        nameField.setText("");
        rollField.setText("");
        categoryBox.setSelectedIndex(0);
        newEdition.setSelected(false);
        oldEdition.setSelected(false);
        issueDateField.setText("");
        returnDateField.setText("");
        remarksArea.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LibraryBookIssueSystem().setVisible(true));
    }
}

class EmptyFieldException extends Exception {
    public EmptyFieldException(String message) { super(message); }
}
class InvalidRollNumberException extends Exception {
    public InvalidRollNumberException(String message) { super(message); }
}
class InvalidDateException extends Exception {
    public InvalidDateException(String message) { super(message); }
}
class NullSelectionException extends Exception {
    public NullSelectionException(String message) { super(message); }
}
