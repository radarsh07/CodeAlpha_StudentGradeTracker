import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class StudentGradeTrackerGUI extends JFrame {

    private ArrayList<Student> students = new ArrayList<>();

    private JTextField nameField, marksField;
    private DefaultTableModel tableModel;
    private JTable table;

    private JLabel totalLabel, averageLabel, highestLabel, lowestLabel;

    public StudentGradeTrackerGUI() {
        setTitle("Student Grade Tracker");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        Color bgColor = new Color(245, 247, 250);
        Color blueColor = new Color(30, 90, 180);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(bgColor);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("Student Grade Tracker", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 30));
        title.setForeground(blueColor);

        JPanel formPanel = new JPanel(new GridLayout(2, 3, 15, 10));
        formPanel.setBackground(bgColor);

        nameField = new JTextField();
        marksField = new JTextField();

        JButton addButton = new JButton("Add Student");
        addButton.setFont(new Font("Segoe UI", Font.BOLD, 14));

        formPanel.add(new JLabel("Student Name"));
        formPanel.add(new JLabel("Marks"));
        formPanel.add(new JLabel("Action"));

        formPanel.add(nameField);
        formPanel.add(marksField);
        formPanel.add(addButton);

        tableModel = new DefaultTableModel(
                new String[]{"Student Name", "Marks", "Grade"}, 0
        );

        table = new JTable(tableModel);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setRowHeight(28);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 15));

        JScrollPane scrollPane = new JScrollPane(table);

        JPanel summaryPanel = new JPanel(new GridLayout(2, 4, 15, 15));
        summaryPanel.setBackground(bgColor);

        totalLabel = createSummaryLabel("Total Students: 0");
        averageLabel = createSummaryLabel("Average Marks: 0.00");
        highestLabel = createSummaryLabel("Highest Marks: 0");
        lowestLabel = createSummaryLabel("Lowest Marks: 0");

        JButton reportButton = new JButton("Summary Report");
        JButton clearButton = new JButton("Clear All");

        reportButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        clearButton.setFont(new Font("Segoe UI", Font.BOLD, 14));

        summaryPanel.add(totalLabel);
        summaryPanel.add(averageLabel);
        summaryPanel.add(highestLabel);
        summaryPanel.add(lowestLabel);

        summaryPanel.add(reportButton);
        summaryPanel.add(clearButton);

        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.setBackground(bgColor);
        topPanel.add(title, BorderLayout.NORTH);
        topPanel.add(formPanel, BorderLayout.SOUTH);

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(summaryPanel, BorderLayout.SOUTH);

        add(mainPanel);

        addButton.addActionListener(e -> addStudent());
        clearButton.addActionListener(e -> clearAll());
        reportButton.addActionListener(e -> showReport());
    }

    private JLabel createSummaryLabel(String text) {
        JLabel label = new JLabel(text, JLabel.CENTER);
        label.setFont(new Font("Segoe UI", Font.BOLD, 15));
        label.setOpaque(true);
        label.setBackground(Color.WHITE);
        label.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        return label;
    }

    private void addStudent() {
        String name = nameField.getText().trim();
        String marksText = marksField.getText().trim();

        if (name.isEmpty() || marksText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter student name and marks.");
            return;
        }

        try {
            double marks = Double.parseDouble(marksText);

            if (marks < 0 || marks > 100) {
                JOptionPane.showMessageDialog(this, "Marks must be between 0 and 100.");
                return;
            }

            Student student = new Student(name, marks);
            students.add(student);

            tableModel.addRow(new Object[]{
                    student.getName(),
                    student.getMarks(),
                    student.getGrade()
            });

            nameField.setText("");
            marksField.setText("");

            updateSummary();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter valid marks.");
        }
    }

    private void updateSummary() {
        if (students.isEmpty()) {
            totalLabel.setText("Total Students: 0");
            averageLabel.setText("Average Marks: 0.00");
            highestLabel.setText("Highest Marks: 0");
            lowestLabel.setText("Lowest Marks: 0");
            return;
        }

        double total = 0;
        double highest = students.get(0).getMarks();
        double lowest = students.get(0).getMarks();

        for (Student student : students) {
            double marks = student.getMarks();
            total += marks;

            if (marks > highest) highest = marks;
            if (marks < lowest) lowest = marks;
        }

        double average = total / students.size();

        totalLabel.setText("Total Students: " + students.size());
        averageLabel.setText(String.format("Average Marks: %.2f", average));
        highestLabel.setText("Highest Marks: " + highest);
        lowestLabel.setText("Lowest Marks: " + lowest);
    }

    private void showReport() {
        if (students.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No student data available.");
            return;
        }

        StringBuilder report = new StringBuilder();
        report.append("Student Grade Summary Report\n\n");

        for (Student student : students) {
            report.append("Name: ").append(student.getName())
                    .append(" | Marks: ").append(student.getMarks())
                    .append(" | Grade: ").append(student.getGrade())
                    .append("\n");
        }

        report.append("\n").append(totalLabel.getText());
        report.append("\n").append(averageLabel.getText());
        report.append("\n").append(highestLabel.getText());
        report.append("\n").append(lowestLabel.getText());

        JOptionPane.showMessageDialog(this, report.toString());
    }

    private void clearAll() {
        students.clear();
        tableModel.setRowCount(0);
        updateSummary();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new StudentGradeTrackerGUI().setVisible(true);
        });
    }
}