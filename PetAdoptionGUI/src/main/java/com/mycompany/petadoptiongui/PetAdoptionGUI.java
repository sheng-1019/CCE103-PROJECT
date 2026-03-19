
package com.mycompany.petadoptiongui;


import javax.swing.*;
import java.awt.*;

public class PetAdoptionGUI extends JFrame {
    private PetManager manager = new PetManager();
    private JTextArea output = new JTextArea();

    public PetAdoptionGUI() {
        setTitle("Pet Adoption System");
        setSize(650, 550);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        manager.loadData();

        Color blue = new Color(10, 102, 194);
        Color black = new Color(30, 30, 30);
        Color white = Color.WHITE;

        JPanel header = new JPanel();
        header.setBackground(black);
        JLabel title = new JLabel("Pet Adoption Center");
        title.setForeground(white);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        header.add(title);

        JPanel panel = new JPanel();
        panel.setBackground(blue);

        JButton addBtn = createButton("Add Pet", black, white);
        JButton viewBtn = createButton("View Pets", black, white);
        JButton adoptBtn = createButton("Adopt Pet", black, white);
        JButton reportBtn = createButton("Report", black, white);
        JButton updateBtn = createButton("Update Health", black, white);
        JButton saveBtn = createButton("Save", black, white);

        panel.add(addBtn);
        panel.add(viewBtn);
        panel.add(adoptBtn);
        panel.add(updateBtn);
        panel.add(reportBtn);
        panel.add(saveBtn);

        output.setBackground(black);
        output.setForeground(white);

        add(header, BorderLayout.NORTH);
        add(panel, BorderLayout.SOUTH);
        add(new JScrollPane(output), BorderLayout.CENTER);

        // ADD PET
        addBtn.addActionListener(e -> {
            try {
                String name = JOptionPane.showInputDialog("Pet Name:");
                String type = JOptionPane.showInputDialog("Type:");
                int age = Integer.parseInt(JOptionPane.showInputDialog("Age:"));
                String health = JOptionPane.showInputDialog("Health Status:");

                manager.addPet(name, type, age, health);
                showMessage("Pet Added!");
            } catch (Exception ex) {
                showMessage("Invalid input!");
            }
        });

        // VIEW
        viewBtn.addActionListener(e -> {
            output.setText("=== AVAILABLE PETS ===\n");
            for (Pet p : manager.getAvailablePets()) {
                output.append(p.toString() + "\n");
            }
        });

        // ADOPT (WITH VALIDATION)
        adoptBtn.addActionListener(e -> {
            try {
                int id = Integer.parseInt(JOptionPane.showInputDialog("Pet ID:"));
                String name = JOptionPane.showInputDialog("Your Name:");
                String contact = JOptionPane.showInputDialog("Contact (numbers only):");

                if (!contact.matches("\\d+")) {
                    throw new NumberFormatException();
                }

                showMessage(manager.adoptPet(id, name, contact));
            } catch (NumberFormatException ex) {
                showMessage("Contact must be numbers only!");
            } catch (Exception ex) {
                showMessage("Error!");
            }
        });

        // UPDATE HEALTH
        updateBtn.addActionListener(e -> {
            try {
                int id = Integer.parseInt(JOptionPane.showInputDialog("Pet ID:"));
                String health = JOptionPane.showInputDialog("New Health Status:");

                showMessage(manager.updatePetHealth(id, health));
            } catch (Exception ex) {
                showMessage("Invalid input!");
            }
        });

        // REPORT
        reportBtn.addActionListener(e -> {
            output.setText("=== ADOPTED PETS ===\n");
            for (Adopter a : manager.getAdopters()) {
                output.append(a.toString() + "\n");
            }
        });

        // SAVE
        saveBtn.addActionListener(e -> {
            manager.saveData();
            showMessage("Saved!");
        });
    }

    private JButton createButton(String text, Color bg, Color fg) {
        JButton btn = new JButton(text);
        btn.setBackground(bg);
        btn.setForeground(fg);
        btn.setFocusPainted(false);
        return btn;
    }

    private void showMessage(String msg) {
        JOptionPane.showMessageDialog(this, msg);
    }

    public static void main(String[] args) {
        new PetAdoptionGUI().setVisible(true);
    }
}