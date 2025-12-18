package com.mybus.vue;

import com.mybus.metier.CampusService;
import com.mybus.modele.Campus;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class CampusPanel extends JPanel {
    
    private CampusService campusService;
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField txtNom, txtAdresse, txtVille;
    private JButton btnAjouter, btnModifier, btnSupprimer, btnNouveau;
    private int selectedId = -1;
    
    public CampusPanel() {
        campusService = new CampusService();
        initComponents();
        loadData();
    }
    
    private void initComponents() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setBackground(Color.WHITE);
        
        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        titlePanel.setBackground(Color.WHITE);
        JLabel titleLabel = new JLabel("Gestion des Campus");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(41, 128, 185));
        titlePanel.add(titleLabel);
        add(titlePanel, BorderLayout.NORTH);
        
        JPanel formPanel = createFormPanel();
        add(formPanel, BorderLayout.WEST);
        
        JPanel tablePanel = createTablePanel();
        add(tablePanel, BorderLayout.CENTER);
    }
    
    private JPanel createFormPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createTitledBorder("Formulaire"));
        panel.setPreferredSize(new Dimension(350, 500));
        
        panel.add(createFieldPanel("Nom du Campus :", txtNom = new JTextField(20)));
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(createFieldPanel("Adresse :", txtAdresse = new JTextField(20)));
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(createFieldPanel("Ville :", txtVille = new JTextField(20)));
        panel.add(Box.createRigidArea(new Dimension(0, 20)));
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBackground(Color.WHITE);
        
        btnNouveau = createButton("Nouveau", new Color(52, 152, 219));
        btnAjouter = createButton("Ajouter", new Color(46, 204, 113));
        btnModifier = createButton("Modifier", new Color(241, 196, 15));
        btnSupprimer = createButton("Supprimer", new Color(231, 76, 60));
        
        btnModifier.setEnabled(false);
        btnSupprimer.setEnabled(false);
        
        buttonPanel.add(btnNouveau);
        buttonPanel.add(btnAjouter);
        buttonPanel.add(btnModifier);
        buttonPanel.add(btnSupprimer);
        
        panel.add(buttonPanel);
        
        btnNouveau.addActionListener(e -> clearForm());
        btnAjouter.addActionListener(e -> ajouterCampus());
        btnModifier.addActionListener(e -> modifierCampus());
        btnSupprimer.addActionListener(e -> supprimerCampus());
        
        return panel;
    }
    
    private JPanel createFieldPanel(String label, JTextField field) {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBackground(Color.WHITE);
        panel.setMaximumSize(new Dimension(330, 60));
        
        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Arial", Font.BOLD, 12));
        panel.add(lbl, BorderLayout.NORTH);
        panel.add(field, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createTitledBorder("Liste des Campus"));
        
        String[] columns = {"ID", "Nom", "Adresse", "Ville"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        table.getTableHeader().setBackground(new Color(52, 73, 94));
        table.getTableHeader().setForeground(new Color(41, 128, 185));
        table.setRowHeight(25);
        
        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.setBackground(Color.WHITE);
        JButton btnRafraichir = createButton("Rafraichir", new Color(52, 152, 219));
        btnRafraichir.addActionListener(e -> loadData());
        bottomPanel.add(btnRafraichir);
        panel.add(bottomPanel, BorderLayout.SOUTH);
        
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                int row = table.getSelectedRow();
                selectedId = (int) table.getValueAt(row, 0);
                txtNom.setText((String) table.getValueAt(row, 1));
                txtAdresse.setText((String) table.getValueAt(row, 2));
                txtVille.setText((String) table.getValueAt(row, 3));
                
                btnAjouter.setEnabled(false);
                btnModifier.setEnabled(true);
                btnSupprimer.setEnabled(true);
            }
        });
        
        return panel;
    }
    
    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.BLACK);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setFont(new Font("Arial", Font.BOLD, 11));
        button.setPreferredSize(new Dimension(100, 35));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }
    
    private void loadData() {
        tableModel.setRowCount(0);
        List<Campus> liste = campusService.getAllCampus();
        
        for (Campus c : liste) {
            Object[] row = {c.getIdCampus(), c.getNomCampus(), c.getAdresse(), c.getVille()};
            tableModel.addRow(row);
        }
    }
    
    private void ajouterCampus() {
        Campus campus = new Campus(txtNom.getText().trim(), txtAdresse.getText().trim(), txtVille.getText().trim());
        if (campusService.ajouterCampus(campus)) {
            clearForm();
            loadData();
        }
    }
    
    private void modifierCampus() {
        if (selectedId == -1) return;
        Campus campus = new Campus(selectedId, txtNom.getText().trim(), txtAdresse.getText().trim(), txtVille.getText().trim());
        if (campusService.modifierCampus(campus)) {
            clearForm();
            loadData();
        }
    }
    
    private void supprimerCampus() {
        if (selectedId == -1) return;
        if (campusService.supprimerCampus(selectedId)) {
            clearForm();
            loadData();
        }
    }
    
    private void clearForm() {
        txtNom.setText("");
        txtAdresse.setText("");
        txtVille.setText("");
        selectedId = -1;
        table.clearSelection();
        btnAjouter.setEnabled(true);
        btnModifier.setEnabled(false);
        btnSupprimer.setEnabled(false);
    }
}