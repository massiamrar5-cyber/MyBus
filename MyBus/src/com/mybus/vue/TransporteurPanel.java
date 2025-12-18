package com.mybus.vue;

import com.mybus.metier.TransporteurService;
import com.mybus.modele.Transporteur;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class TransporteurPanel extends JPanel {
    
    private TransporteurService transporteurService;
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField txtNom, txtTelephone, txtEmail;
    private JButton btnAjouter, btnModifier, btnSupprimer, btnRafraichir, btnNouveau;
    private int selectedId = -1;
    
    public TransporteurPanel() {
        transporteurService = new TransporteurService();
        initComponents();
        loadData();
    }
    
    private void initComponents() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setBackground(Color.WHITE);
        
        // Panel du titre
        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        titlePanel.setBackground(Color.WHITE);
        JLabel titleLabel = new JLabel("Gestion des Transporteurs");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(41, 128, 185));
        titlePanel.add(titleLabel);
        add(titlePanel, BorderLayout.NORTH);
        
        // Panel du formulaire
        JPanel formPanel = createFormPanel();
        add(formPanel, BorderLayout.WEST);
        
        // Panel de la table
        JPanel tablePanel = createTablePanel();
        add(tablePanel, BorderLayout.CENTER);
    }
    
    private JPanel createFormPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createTitledBorder("Formulaire"));
        panel.setPreferredSize(new Dimension(350, 500));
        
        // Champs du formulaire
        panel.add(createFieldPanel("Nom du Transporteur :", txtNom = new JTextField(20)));
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(createFieldPanel("Téléphone :", txtTelephone = new JTextField(20)));
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(createFieldPanel("Email :", txtEmail = new JTextField(20)));
        panel.add(Box.createRigidArea(new Dimension(0, 20)));
        
        // Panel des boutons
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
        
        // Actions des boutons
        btnNouveau.addActionListener(e -> clearForm());
        btnAjouter.addActionListener(e -> ajouterTransporteur());
        btnModifier.addActionListener(e -> modifierTransporteur());
        btnSupprimer.addActionListener(e -> supprimerTransporteur());
        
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
        panel.setBorder(BorderFactory.createTitledBorder("Liste des Transporteurs"));
        
        // Création de la table
        String[] columns = {"ID", "Nom", "Téléphone", "Email"};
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
        
        // Largeur des colonnes
        table.getColumnModel().getColumn(0).setPreferredWidth(50);
        table.getColumnModel().getColumn(1).setPreferredWidth(200);
        table.getColumnModel().getColumn(2).setPreferredWidth(150);
        table.getColumnModel().getColumn(3).setPreferredWidth(200);
        
        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        // Bouton rafraîchir
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.setBackground(Color.WHITE);
        btnRafraichir = createButton("Rafraichir", new Color(52, 152, 219));
        btnRafraichir.addActionListener(e -> loadData());
        bottomPanel.add(btnRafraichir);
        panel.add(bottomPanel, BorderLayout.SOUTH);
        
        // Sélection dans la table
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                int row = table.getSelectedRow();
                selectedId = (int) table.getValueAt(row, 0);
                txtNom.setText((String) table.getValueAt(row, 1));
                txtTelephone.setText((String) table.getValueAt(row, 2));
                txtEmail.setText((String) table.getValueAt(row, 3));
                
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
        List<Transporteur> liste = transporteurService.getAllTransporteurs();
        
        for (Transporteur t : liste) {
            Object[] row = {
                t.getIdTransporteur(),
                t.getNomTransporteur(),
                t.getTelephone(),
                t.getEmail()
            };
            tableModel.addRow(row);
        }
    }
    
    private void ajouterTransporteur() {
        Transporteur transporteur = new Transporteur(
            txtNom.getText().trim(),
            txtTelephone.getText().trim(),
            txtEmail.getText().trim()
        );
        
        if (transporteurService.ajouterTransporteur(transporteur)) {
            clearForm();
            loadData();
        }
    }
    
    private void modifierTransporteur() {
        if (selectedId == -1) return;
        
        Transporteur transporteur = new Transporteur(
            selectedId,
            txtNom.getText().trim(),
            txtTelephone.getText().trim(),
            txtEmail.getText().trim()
        );
        
        if (transporteurService.modifierTransporteur(transporteur)) {
            clearForm();
            loadData();
        }
    }
    
    private void supprimerTransporteur() {
        if (selectedId == -1) return;
        
        if (transporteurService.supprimerTransporteur(selectedId)) {
            clearForm();
            loadData();
        }
    }
    
    private void clearForm() {
        txtNom.setText("");
        txtTelephone.setText("");
        txtEmail.setText("");
        selectedId = -1;
        table.clearSelection();
        
        btnAjouter.setEnabled(true);
        btnModifier.setEnabled(false);
        btnSupprimer.setEnabled(false);
    }
}