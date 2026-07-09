package com.oamoah.students.gui;

import com.oamoah.students.exception.InvalidInputException;
import com.oamoah.students.formatter.StudentReportFormatter;
import com.oamoah.students.model.Course;
import com.oamoah.students.model.CourseResult;
import com.oamoah.students.model.Student;
import com.oamoah.students.service.AuthService;
import com.oamoah.students.service.StudentAnalyticsService;
import com.oamoah.students.service.StudentRepository;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

public class MainFrame extends JFrame {
    private static final String CARD_LOGIN = "login";
    private static final String CARD_DASHBOARD = "dashboard";

    private final AuthService authService = new AuthService();
    private final StudentRepository repository = new StudentRepository();
    private final StudentAnalyticsService analyticsService = new StudentAnalyticsService();
    private final StudentReportFormatter reportFormatter = new StudentReportFormatter();
    private final CardLayout cardLayout = new CardLayout();
    private final JPanel cards = new JPanel(cardLayout);
    private final DefaultTableModel tableModel = new DefaultTableModel(
            new String[]{"ID", "Name", "Programme", "Level", "Attendance", "GPA", "Risk"}, 0);
    private final JTable studentTable = new JTable(tableModel);
    private final JTextArea reportArea = new JTextArea();
    private final JTextField searchField = new JTextField(22);

    private final JTextField idField = new JTextField(14);
    private final JTextField nameField = new JTextField(18);
    private final JTextField phoneField = new JTextField(14);
    private final JTextField programmeField = new JTextField("General Science", 18);
    private final JComboBox<String> levelBox = new JComboBox<>(new String[]{"Level 100", "Level 200", "Level 300", "Level 400"});
    private final JSpinner attendanceSpinner = new JSpinner(new SpinnerNumberModel(90.0, 0.0, 100.0, 1.0));
    private final JSpinner feeSpinner = new JSpinner(new SpinnerNumberModel(0.0, 0.0, 100000.0, 10.0));

    private final JTextField courseCodeField = new JTextField(10);
    private final JTextField courseTitleField = new JTextField(16);
    private final JSpinner creditSpinner = new JSpinner(new SpinnerNumberModel(3, 1, 12, 1));
    private final JSpinner scoreSpinner = new JSpinner(new SpinnerNumberModel(80, 0, 100, 1));

    private Student selectedStudent;

    public MainFrame() {
        super("Smart Student Record Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(1120, 720));
        setSize(1120, 720);
        setLocationRelativeTo(null);

        cards.add(buildLoginPanel(), CARD_LOGIN);
        cards.add(buildDashboardPanel(), CARD_DASHBOARD);
        add(cards);
        refreshTable(repository.getStudents());
        cardLayout.show(cards, CARD_LOGIN);
    }

    private JPanel buildLoginPanel() {
        JPanel page = pagePanel();
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(AppTheme.SURFACE);
        form.setBorder(javax.swing.BorderFactory.createCompoundBorder(
                javax.swing.BorderFactory.createLineBorder(new java.awt.Color(214, 221, 230)),
                javax.swing.BorderFactory.createEmptyBorder(30, 36, 30, 36)));

        JTextField usernameField = new JTextField("admin", 18);
        JTextField pinField = new JTextField("1234", 18);
        JButton loginButton = new JButton("Login");
        AppTheme.styleButton(loginButton);

        addFormRow(form, 0, AppTheme.title("Smart Student Record Management System"), null);
        addFormRow(form, 1, AppTheme.section("Administrator Login"), null);
        addFormRow(form, 2, new JLabel("Username"), usernameField);
        addFormRow(form, 3, new JLabel("PIN"), pinField);
        addFormRow(form, 4, new JLabel(""), loginButton);

        loginButton.addActionListener(event -> {
            try {
                authService.login(usernameField.getText(), pinField.getText());
                cardLayout.show(cards, CARD_DASHBOARD);
            } catch (InvalidInputException ex) {
                showError(ex.getMessage());
            }
        });

        page.add(form, BorderLayout.CENTER);
        return page;
    }

    private JPanel buildDashboardPanel() {
        JPanel page = pagePanel();
        page.add(header(), BorderLayout.NORTH);

        studentTable.setFont(AppTheme.BODY_FONT);
        studentTable.setRowHeight(28);
        studentTable.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        studentTable.getSelectionModel().addListSelectionListener(event -> {
            if (!event.getValueIsAdjusting()) {
                loadSelectedStudent();
            }
        });

        reportArea.setFont(new java.awt.Font("Consolas", java.awt.Font.PLAIN, 13));
        reportArea.setEditable(false);

        JPanel center = new JPanel(new BorderLayout(12, 12));
        center.setOpaque(false);
        center.add(buildSearchBar(), BorderLayout.NORTH);
        center.add(new JScrollPane(studentTable), BorderLayout.CENTER);
        center.add(new JScrollPane(reportArea), BorderLayout.SOUTH);
        AppTheme.pad(center);

        JPanel right = new JPanel(new BorderLayout(0, 12));
        right.setOpaque(false);
        right.add(buildStudentForm(), BorderLayout.NORTH);
        right.add(buildResultForm(), BorderLayout.CENTER);
        AppTheme.pad(right);

        page.add(center, BorderLayout.CENTER);
        page.add(right, BorderLayout.EAST);
        return page;
    }

    private JPanel header() {
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 24, 6, 24));
        JLabel title = AppTheme.title("Smart Student Record Management System");
        JLabel subtitle = new JLabel("Manage students, results, attendance, fees, and smart risk recommendations");
        subtitle.setFont(AppTheme.BODY_FONT);
        subtitle.setForeground(AppTheme.MUTED);
        header.add(title, BorderLayout.NORTH);
        header.add(subtitle, BorderLayout.SOUTH);
        return header;
    }

    private JPanel buildSearchBar() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panel.setOpaque(false);
        JLabel label = new JLabel("Search");
        label.setFont(AppTheme.BODY_FONT.deriveFont(java.awt.Font.BOLD));
        searchField.setFont(AppTheme.BODY_FONT);
        panel.add(label);
        panel.add(searchField);

        searchField.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                refreshTable(repository.search(searchField.getText()));
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                refreshTable(repository.search(searchField.getText()));
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                refreshTable(repository.search(searchField.getText()));
            }
        });
        return panel;
    }

    private JPanel buildStudentForm() {
        JPanel form = borderedPanel("Student Details");
        addFormRow(form, 1, new JLabel("Student ID"), idField);
        addFormRow(form, 2, new JLabel("Full Name"), nameField);
        addFormRow(form, 3, new JLabel("Phone"), phoneField);
        addFormRow(form, 4, new JLabel("Programme"), programmeField);
        addFormRow(form, 5, new JLabel("Level"), levelBox);
        addFormRow(form, 6, new JLabel("Attendance %"), attendanceSpinner);
        addFormRow(form, 7, new JLabel("Fee Balance"), feeSpinner);

        JButton addButton = new JButton("Add");
        JButton updateButton = new JButton("Update");
        JButton deleteButton = new JButton("Delete");
        JButton clearButton = new JButton("Clear");
        AppTheme.styleButton(addButton);
        AppTheme.styleButton(updateButton);
        AppTheme.styleButton(deleteButton);
        AppTheme.styleButton(clearButton);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        actions.setOpaque(false);
        actions.add(addButton);
        actions.add(updateButton);
        actions.add(deleteButton);
        actions.add(clearButton);
        GridBagConstraints actionConstraints = new GridBagConstraints();
        actionConstraints.gridx = 0;
        actionConstraints.gridy = 8;
        actionConstraints.gridwidth = 2;
        actionConstraints.fill = GridBagConstraints.HORIZONTAL;
        form.add(actions, actionConstraints);

        addButton.addActionListener(event -> addStudent());
        updateButton.addActionListener(event -> updateStudent());
        deleteButton.addActionListener(event -> deleteStudent());
        clearButton.addActionListener(event -> clearForm());
        return form;
    }

    private JPanel buildResultForm() {
        JPanel form = borderedPanel("Course Result");
        addFormRow(form, 1, new JLabel("Course Code"), courseCodeField);
        addFormRow(form, 2, new JLabel("Course Title"), courseTitleField);
        addFormRow(form, 3, new JLabel("Credit Hours"), creditSpinner);
        addFormRow(form, 4, new JLabel("Score"), scoreSpinner);

        JButton addResultButton = new JButton("Add Result");
        JButton exportButton = new JButton("Export Report");
        AppTheme.styleButton(addResultButton);
        AppTheme.styleButton(exportButton);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        actions.setOpaque(false);
        actions.add(addResultButton);
        actions.add(exportButton);
        GridBagConstraints actionConstraints = new GridBagConstraints();
        actionConstraints.gridx = 0;
        actionConstraints.gridy = 5;
        actionConstraints.gridwidth = 2;
        actionConstraints.fill = GridBagConstraints.HORIZONTAL;
        form.add(actions, actionConstraints);

        addResultButton.addActionListener(event -> addCourseResult());
        exportButton.addActionListener(event -> exportReport());
        return form;
    }

    private JPanel borderedPanel(String title) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(AppTheme.SURFACE);
        panel.setBorder(javax.swing.BorderFactory.createCompoundBorder(
                javax.swing.BorderFactory.createTitledBorder(title),
                javax.swing.BorderFactory.createEmptyBorder(12, 14, 12, 14)));
        return panel;
    }

    private void addStudent() {
        try {
            Student student = new Student(
                    idField.getText(),
                    nameField.getText(),
                    phoneField.getText(),
                    programmeField.getText(),
                    String.valueOf(levelBox.getSelectedItem()));
            student.setAttendancePercent(((Number) attendanceSpinner.getValue()).doubleValue());
            student.setFeeBalance(((Number) feeSpinner.getValue()).doubleValue());
            repository.add(student);
            selectedStudent = student;
            refreshTable(repository.search(searchField.getText()));
            showReport(student);
            JOptionPane.showMessageDialog(this, "Student added.");
        } catch (InvalidInputException ex) {
            showError(ex.getMessage());
        }
    }

    private void updateStudent() {
        if (!requireSelection()) {
            return;
        }
        try {
            selectedStudent.setFullName(nameField.getText());
            selectedStudent.setPhone(phoneField.getText());
            selectedStudent.setProgramme(programmeField.getText());
            selectedStudent.setLevel(String.valueOf(levelBox.getSelectedItem()));
            selectedStudent.setAttendancePercent(((Number) attendanceSpinner.getValue()).doubleValue());
            selectedStudent.setFeeBalance(((Number) feeSpinner.getValue()).doubleValue());
            refreshTable(repository.search(searchField.getText()));
            showReport(selectedStudent);
            JOptionPane.showMessageDialog(this, "Student updated.");
        } catch (InvalidInputException ex) {
            showError(ex.getMessage());
        }
    }

    private void deleteStudent() {
        if (!requireSelection()) {
            return;
        }
        int result = JOptionPane.showConfirmDialog(this, "Delete selected student?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (result == JOptionPane.YES_OPTION) {
            repository.removeById(selectedStudent.getId());
            selectedStudent = null;
            clearForm();
            refreshTable(repository.search(searchField.getText()));
            reportArea.setText("");
        }
    }

    private void addCourseResult() {
        if (!requireSelection()) {
            return;
        }
        try {
            Course course = new Course(courseCodeField.getText(), courseTitleField.getText(), (Integer) creditSpinner.getValue());
            CourseResult result = new CourseResult(course, (Integer) scoreSpinner.getValue());
            selectedStudent.addResult(result);
            courseCodeField.setText("");
            courseTitleField.setText("");
            refreshTable(repository.search(searchField.getText()));
            showReport(selectedStudent);
            JOptionPane.showMessageDialog(this, "Course result added.");
        } catch (InvalidInputException ex) {
            showError(ex.getMessage());
        }
    }

    private void exportReport() {
        if (!requireSelection()) {
            return;
        }
        JFileChooser chooser = new JFileChooser();
        chooser.setSelectedFile(new java.io.File(selectedStudent.getId() + "-student-report.txt"));
        int option = chooser.showSaveDialog(this);
        if (option == JFileChooser.APPROVE_OPTION) {
            try {
                Files.writeString(chooser.getSelectedFile().toPath(), reportArea.getText());
                JOptionPane.showMessageDialog(this, "Report exported.");
            } catch (IOException ex) {
                showError("Could not export report: " + ex.getMessage());
            }
        }
    }

    private void loadSelectedStudent() {
        int row = studentTable.getSelectedRow();
        if (row < 0) {
            return;
        }
        String id = String.valueOf(tableModel.getValueAt(row, 0));
        repository.findById(id).ifPresent(student -> {
            selectedStudent = student;
            idField.setText(student.getId());
            idField.setEditable(false);
            nameField.setText(student.getFullName());
            phoneField.setText(student.getPhone());
            programmeField.setText(student.getProgramme());
            levelBox.setSelectedItem(student.getLevel());
            attendanceSpinner.setValue(student.getAttendancePercent());
            feeSpinner.setValue(student.getFeeBalance());
            showReport(student);
        });
    }

    private void refreshTable(List<Student> students) {
        tableModel.setRowCount(0);
        for (Student student : students) {
            tableModel.addRow(new Object[]{
                    student.getId(),
                    student.getFullName(),
                    student.getProgramme(),
                    student.getLevel(),
                    String.format("%.1f%%", student.getAttendancePercent()),
                    String.format("%.2f", student.getGpa()),
                    analyticsService.riskLevel(student)
            });
        }
    }

    private void showReport(Student student) {
        reportArea.setText(reportFormatter.format(student));
        reportArea.setCaretPosition(0);
    }

    private void clearForm() {
        selectedStudent = null;
        idField.setEditable(true);
        idField.setText("");
        nameField.setText("");
        phoneField.setText("");
        programmeField.setText("General Science");
        levelBox.setSelectedIndex(0);
        attendanceSpinner.setValue(90.0);
        feeSpinner.setValue(0.0);
        courseCodeField.setText("");
        courseTitleField.setText("");
        studentTable.clearSelection();
    }

    private boolean requireSelection() {
        if (selectedStudent == null) {
            showError("Please select a student first.");
            return false;
        }
        return true;
    }

    private JPanel pagePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(AppTheme.BACKGROUND);
        return panel;
    }

    private void addFormRow(JPanel panel, int row, Component label, Component input) {
        GridBagConstraints labelConstraints = new GridBagConstraints();
        labelConstraints.gridx = 0;
        labelConstraints.gridy = row;
        labelConstraints.anchor = GridBagConstraints.WEST;
        labelConstraints.insets = new Insets(7, 7, 7, 12);
        if (input != null) {
            label.setFont(AppTheme.BODY_FONT.deriveFont(java.awt.Font.BOLD));
        }
        if (label instanceof JLabel) {
            ((JLabel) label).setHorizontalAlignment(SwingConstants.LEFT);
        }
        panel.add(label, labelConstraints);

        if (input != null) {
            input.setFont(AppTheme.BODY_FONT);
            GridBagConstraints inputConstraints = new GridBagConstraints();
            inputConstraints.gridx = 1;
            inputConstraints.gridy = row;
            inputConstraints.weightx = 1.0;
            inputConstraints.fill = GridBagConstraints.HORIZONTAL;
            inputConstraints.insets = new Insets(7, 7, 7, 7);
            panel.add(input, inputConstraints);
        }
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Validation Error", JOptionPane.ERROR_MESSAGE);
    }
}
