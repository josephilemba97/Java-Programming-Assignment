
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;

public class StudentManager extends JFrame implements ActionListener {

    private JTextField nameField, courseField, markField;
    private JTextArea displayArea;

    private JButton addButton, saveButton, loadButton;
    private JButton displayButton, undoButton, consoleSearchButton;

    private Vector<Student> students = new Vector<Student>();
    private Stack<Student> undoStack = new Stack<Student>();
    private Random random = new Random();

    public StudentManager() {

        setTitle("Student Records Manager");
        setSize(600, 500);
        setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel(new GridLayout(4, 3, 5, 5));

        inputPanel.add(new JLabel("Student Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Course:"));
        courseField = new JTextField();
        inputPanel.add(courseField);

        inputPanel.add(new JLabel("Mark:"));
        markField = new JTextField();
        inputPanel.add(markField);

        addButton = new JButton("Add");
        saveButton = new JButton("Save");
        loadButton = new JButton("Load");
        displayButton = new JButton("Display");
        undoButton = new JButton("Undo");
        consoleSearchButton = new JButton("Console Search");

        inputPanel.add(addButton);
        inputPanel.add(saveButton);
        inputPanel.add(loadButton);
        inputPanel.add(displayButton);
        inputPanel.add(undoButton);
        inputPanel.add(consoleSearchButton);

        add(inputPanel, BorderLayout.NORTH);

        displayArea = new JTextArea();
        displayArea.setEditable(false);

        add(new JScrollPane(displayArea), BorderLayout.CENTER);

        addButton.addActionListener(this);
        saveButton.addActionListener(this);
        loadButton.addActionListener(this);
        displayButton.addActionListener(this);
        undoButton.addActionListener(this);
        consoleSearchButton.addActionListener(this);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
                System.exit(0);
            }
        });

        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == addButton) {
            addStudent();

        } else if (e.getSource() == saveButton) {
            saveStudents();

        } else if (e.getSource() == loadButton) {
            loadStudents();

        } else if (e.getSource() == displayButton) {
            displayStudents();

        } else if (e.getSource() == undoButton) {
            undoStudent();

        } else if (e.getSource() == consoleSearchButton) {

            Thread searchThread = new Thread(new Runnable() {
                public void run() {
                    ConsoleSearch.search(students);
                }
            });

            searchThread.start();
        }
    }

    private int generateID() {

        int id;

        do {
            id = 100000 + random.nextInt(900000);
        } while (idExists(id));

        return id;
    }

    private boolean idExists(int id) {

        for (Student s : students) {
            if (s.getId() == id) {
                return true;
            }
        }

        return false;
    }

    private void addStudent() {

        try {
            String name = nameField.getText().trim();
            String course = courseField.getText().trim();

            if (name.isEmpty() || course.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Enter the student's name and course.");
                return;
            }

            if (name.contains(",") || course.contains(",")) {
                JOptionPane.showMessageDialog(this,
                    "Name and course cannot contain commas.");
                return;
            }

            double mark = Double.parseDouble(markField.getText().trim());

            if (mark < 0 || mark > 100) {
                JOptionPane.showMessageDialog(this,
                    "Mark must be between 0 and 100.");
                return;
            }

            Student student = new Student(
                generateID(), name, course, mark);

            students.add(student);
            undoStack.push(student);

            JOptionPane.showMessageDialog(this,
                "Student added successfully. ID: " + student.getId());

            nameField.setText("");
            courseField.setText("");
            markField.setText("");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                "Please enter a valid numeric mark.");
        }
    }

    private void displayStudents() {

        displayArea.setText("");

        Enumeration<Student> records = students.elements();

        while (records.hasMoreElements()) {
            displayArea.append(records.nextElement() + "\n\n");
        }

        if (students.isEmpty()) {
            displayArea.setText("No student records found.");
        }
    }

    private void undoStudent() {

        if (undoStack.empty()) {
            JOptionPane.showMessageDialog(this,
                "There are no records to undo.");
            return;
        }

        Student student = undoStack.peek();

        undoStack.pop();
        students.remove(student);

        JOptionPane.showMessageDialog(this,
            "Last added student removed.");

        displayStudents();
    }

    private void saveStudents() {

        try {
            StringBuilder backup = new StringBuilder();

            try (BufferedWriter writer =
                    new BufferedWriter(new FileWriter("students.txt"))) {

                for (Student s : students) {

                    String line = s.getId() + "," +
                        s.getName() + "," +
                        s.getCourse() + "," +
                        s.getMark() + "," +
                        s.getDateTime();

                    writer.write(line);
                    writer.newLine();

                    backup.append(line).append("\n");
                }
            }

            try (FileOutputStream output =
                    new FileOutputStream("students.bak")) {

                output.write(backup.toString().getBytes("UTF-8"));
            }

            JOptionPane.showMessageDialog(this,
                "Records saved successfully with backup.");

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this,
                "Error saving records: " + ex.getMessage());
        }
    }

    private void loadStudents() {

        Vector<Student> loaded = new Vector<Student>();

        try (BufferedReader reader =
                new BufferedReader(new FileReader("students.txt"))) {

            String line;
            int skipped = 0;

            while ((line = reader.readLine()) != null) {

                try {
                    StringTokenizer tokens =
                        new StringTokenizer(line, ",");

                    if (tokens.countTokens() != 5) {
                        skipped++;
                        continue;
                    }

                    int id = Integer.parseInt(tokens.nextToken());
                    String name = tokens.nextToken();
                    String course = tokens.nextToken();
                    double mark = Double.parseDouble(tokens.nextToken());
                    String dateTime = tokens.nextToken();

                    if (mark < 0 || mark > 100) {
                        skipped++;
                        continue;
                    }

                    Student s = new Student(id, name, course, mark);
                    s.setDateTime(dateTime);

                    loaded.add(s);

                } catch (NumberFormatException ex) {
                    skipped++;
                }
            }

            students.clear();
            students.addAll(loaded);
            undoStack.clear();

            displayStudents();

            JOptionPane.showMessageDialog(this,
                "Records loaded: " + loaded.size() +
                "\nInvalid records skipped: " + skipped);

        } catch (IOException ex) {

            JOptionPane.showMessageDialog(this,
                "Error loading records: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new StudentManager();
            }
        });
    }
}
