package exptracker;

import javax.swing.*;
import java.awt.*;

public class ExpenditureFrame extends JFrame {

    JTextField txtID, txtCategory, txtAmount, txtDate, txtNote;

    public ExpenditureFrame() {
        setTitle("Personal Expense Tracker");
        setExtendedState(JFrame.MAXIMIZED_BOTH); // Fullscreen window
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // ------------------ Top Heading Panel ------------------
        JPanel headingPanel = new JPanel();
        headingPanel.setBackground(new Color(255, 204, 102)); // Golden
        headingPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel heading = new JLabel("💸 Personal Expense Tracker 💸", SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 40));
        heading.setForeground(new Color(102, 0, 204));
        headingPanel.add(heading);

        add(headingPanel, BorderLayout.NORTH);

        // ------------------ Center Panel for Inputs ------------------
        JPanel inputPanel = new JPanel();
        inputPanel.setBackground(new Color(245, 245, 245));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));
        inputPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15); // spacing
        gbc.fill = GridBagConstraints.HORIZONTAL;

        Font labelFont = new Font("Arial", Font.BOLD, 22);
        Font textFont = new Font("Arial", Font.PLAIN, 22);

        // ID
        gbc.gridx = 0; gbc.gridy = 0;
        JLabel lblID = new JLabel("ID:");
        lblID.setFont(labelFont);
        inputPanel.add(lblID, gbc);
        txtID = new JTextField(25);
        txtID.setFont(textFont);
        gbc.gridx = 1;
        inputPanel.add(txtID, gbc);

        // Category
        gbc.gridx = 0; gbc.gridy = 1;
        JLabel lblCategory = new JLabel("Category:");
        lblCategory.setFont(labelFont);
        inputPanel.add(lblCategory, gbc);
        txtCategory = new JTextField(25);
        txtCategory.setFont(textFont);
        gbc.gridx = 1;
        inputPanel.add(txtCategory, gbc);

        // Amount
        gbc.gridx = 0; gbc.gridy = 2;
        JLabel lblAmount = new JLabel("Amount:");
        lblAmount.setFont(labelFont);
        inputPanel.add(lblAmount, gbc);
        txtAmount = new JTextField(25);
        txtAmount.setFont(textFont);
        gbc.gridx = 1;
        inputPanel.add(txtAmount, gbc);

        // Date
        gbc.gridx = 0; gbc.gridy = 3;
        JLabel lblDate = new JLabel("Date (YYYY-MM-DD):");
        lblDate.setFont(labelFont);
        inputPanel.add(lblDate, gbc);
        txtDate = new JTextField(25);
        txtDate.setFont(textFont);
        gbc.gridx = 1;
        inputPanel.add(txtDate, gbc);

        // Note
        gbc.gridx = 0; gbc.gridy = 4;
        JLabel lblNote = new JLabel("Note:");
        lblNote.setFont(labelFont);
        inputPanel.add(lblNote, gbc);
        txtNote = new JTextField(25);
        txtNote.setFont(textFont);
        gbc.gridx = 1;
        inputPanel.add(txtNote, gbc);

        add(inputPanel, BorderLayout.CENTER);

        // ------------------ Bottom Panel for Buttons ------------------
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(245, 245, 245));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));
        buttonPanel.setLayout(new GridLayout(1, 5, 30, 10)); // 1 row, 5 buttons

        Font buttonFont = new Font("Arial", Font.BOLD, 20);

        JButton btnAdd = new JButton("Add Expense");
        btnAdd.setFont(buttonFont);
        btnAdd.setBackground(new Color(102, 204, 255));
        btnAdd.setForeground(Color.WHITE);

        JButton btnUpdate = new JButton("Update Expense");
        btnUpdate.setFont(buttonFont);
        btnUpdate.setBackground(new Color(102, 255, 178));
        btnUpdate.setForeground(Color.WHITE);

        JButton btnDelete = new JButton("Delete Expense");
        btnDelete.setFont(buttonFont);
        btnDelete.setBackground(new Color(255, 102, 102));
        btnDelete.setForeground(Color.WHITE);

        JButton btnView = new JButton("View All");
        btnView.setFont(buttonFont);
        btnView.setBackground(new Color(255, 178, 102));
        btnView.setForeground(Color.WHITE);

        JButton btnTotal = new JButton("Total Expense");
        btnTotal.setFont(buttonFont);
        btnTotal.setBackground(new Color(178, 102, 255));
        btnTotal.setForeground(Color.WHITE);

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnView);
        buttonPanel.add(btnTotal);

        add(buttonPanel, BorderLayout.SOUTH);

        // ------------------ Action Listeners ------------------
        btnAdd.addActionListener(e -> {
            String cat = txtCategory.getText().trim();
            String amtStr = txtAmount.getText().trim();
            String date = txtDate.getText().trim();
            String note = txtNote.getText().trim();
            int amt = 0;
            try { amt = Integer.parseInt(amtStr); } 
            catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Amount must be a number!");
                return;
            }
            ExpenditureDAO.addexpense(cat, amt, date, note);
            JOptionPane.showMessageDialog(null, "Expense Added Successfully!");
        });

        btnUpdate.addActionListener(e -> {
            int id = Integer.parseInt(txtID.getText().trim());
            String cat = txtCategory.getText().trim();
            int amt = Integer.parseInt(txtAmount.getText().trim());
            String date = txtDate.getText().trim();
            String note = txtNote.getText().trim();
            ExpenditureDAO.updateexpense(id, cat, amt, date, note);
            JOptionPane.showMessageDialog(null, "Expense Updated Successfully!");
        });

        btnDelete.addActionListener(e -> {
            int id = Integer.parseInt(txtID.getText().trim());
            ExpenditureDAO.deleteexpense(id);
            JOptionPane.showMessageDialog(null, "Expense Deleted!");
        });

        btnView.addActionListener(e -> ExpenditureDAO.viewexpense());
        btnTotal.addActionListener(e -> ExpenditureDAO.totalexpense());

        setVisible(true);
    }

    public static void main(String[] args) {
        new ExpenditureFrame();
    }
}

