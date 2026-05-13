package com.kuwra;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class WasteAnalysisGUI {
    public static void main(String[] args) {
        // --- GUI Design (Following Best Practices for Layout) ---
        JFrame frame = new JFrame("KUWRA - Smart Waste Analysis");
        JPanel panel = new JPanel(new GridLayout(3, 2, 15, 15));

        JLabel lblCategory = new JLabel("Enter Waste Category (Plastic, Organic, Paper):");
        JTextField txtCategory = new JTextField();
        JButton btnAnalyze = new JButton("Run Analysis");

        panel.add(lblCategory);
        panel.add(txtCategory);
        panel.add(new JLabel()); // Spacer
        panel.add(btnAnalyze);

        frame.add(panel);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        // --- Logic Integration ---
        btnAnalyze.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String category = txtCategory.getText().toUpperCase().trim();

                if (category.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please enter a category!");
                    return;
                }

                try {
                    // Using the DAO to get data
                    WasteDAO dao = new WasteDAO();
                    WasteDAO.WasteStats stats = dao.getWasteStats(category);

                    String message = String.format(
                            "Analysis for %s:\n\nTotal Bins Collected: %d\nTotal Weight: %.2f kg\nAverage Weight: %.2f kg",
                            category, stats.totalBins, stats.totalWeight, stats.avgWeight
                    );

                    JOptionPane.showMessageDialog(frame, message, "Analysis Result", JOptionPane.INFORMATION_MESSAGE);

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, "System Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }
}