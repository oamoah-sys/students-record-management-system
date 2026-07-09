package com.oamoah.students;

import com.oamoah.students.gui.MainFrame;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
                // Default Swing styling is acceptable if the system style is unavailable.
            }
            new MainFrame().setVisible(true);
        });
    }
}
