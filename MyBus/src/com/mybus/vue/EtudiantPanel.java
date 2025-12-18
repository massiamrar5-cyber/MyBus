package com.mybus.vue;

import com.mybus.metier.EtudiantService;
import com.mybus.metier.CampusService;
import com.mybus.modele.Etudiant;
import com.mybus.modele.Campus;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class EtudiantPanel extends JPanel {
    
    private EtudiantService etudiantService;
    private CampusService campusService;
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField txtNom, txtPrenom, txtEmail, txtTelephone, txtMatricule;
    private JComboBox<Campus> cmbCampus;
    private JButton btnAjouter, btnModifier, btnSupprimer, btnNouveau;
    private int selectedId = -1;
    
    public EtudiantPanel() {
        etudiantService = new EtudiantService();
        campusService = new CampusService();
        initComponents();
        loadData();
        loadCampus();
    }
    
    private void initComponents() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setBackground(Color.WHITE);
        
        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        titlePanel.setBackground(Color.WHITE);
        JLabel titleLabel = new JLabel("Gestion des Etudiants");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(41, 128, 185));
        titlePanel.add(titleLabel);
        add(titlePanel, BorderLayout.NORTH);
        
        add(createFormPanel(), BorderLayout.WEST);
        add(createTablePanel(), BorderLayout.CENTER);
    }
    
    private JPanel createFormPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createTitledBorder("Formulaire"));
        panel.setPreferredSize(new Dimension(350, 550));
        
        panel.add(createFieldPanel("Nom :", txtNom = new JTextField(20)));
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(createFieldPanel("Prenom :", txtPrenom = new JTextField(20)));
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(createFieldPanel("Matricule :", txtMatricule = new JTextField(20)));
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(createFieldPanel("Email :", txtEmail = new JTextField(20)));
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(createFieldPanel("Telephone :", txtTelephone = new JTextField(20)));
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        
        JPanel campusPanel = new JPanel(new BorderLayout(5, 5));
        campusPanel.setBackground(Color.WHITE);
        campusPanel.setMaximumSize(new Dimension(330, 60));
        JLabel lblCampus = new JLabel("Campus :");
        lblCampus.setFont(new Font("Arial", Font.BOLD, 12));
        cmbCampus = new JComboBox<>();
        campusPanel.add(lblCampus, BorderLayout.NORTH);
        campusPanel.add(cmbCampus, BorderLayout.CENTER);
        panel.add(campusPanel);
        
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
        btnAjouter.addActionListener(e -> ajouterEtudiant());
        btnModifier.addActionListener(e -> modifierEtudiant());
        btnSupprimer.addActionListener(e -> supprimerEtudiant());
        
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
        panel.setBorder(BorderFactory.createTitledBorder("Liste des Etudiants"));
        
        String[] columns = {"ID", "Nom", "Prenom", "Matricule", "Email", "Telephone", "Campus"};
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
                txtPrenom.setText((String) table.getValueAt(row, 2));
                txtMatricule.setText((String) table.getValueAt(row, 3));
                txtEmail.setText((String) table.getValueAt(row, 4));
                txtTelephone.setText((String) table.getValueAt(row, 5));
                
                String nomCampus = (String) table.getValueAt(row, 6);
                for (int i = 0; i < cmbCampus.getItemCount(); i++) {
                    if (cmbCampus.getItemAt(i).getNomCampus().equals(nomCampus)) {
                        cmbCampus.setSelectedIndex(i);
                        break;
                    }
                }
                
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
    
    private void loadCampus() {
        cmbCampus.removeAllItems();
        List<Campus> liste = campusService.getAllCampus();
        for (Campus c : liste) {
            cmbCampus.addItem(c);
        }
    }
    
    private void loadData() {
        tableModel.setRowCount(0);
        List<Etudiant> liste = etudiantService.getAllEtudiants();
        
        for (Etudiant e : liste) {
            Object[] row = {
                e.getIdEtudiant(), e.getNom(), e.getPrenom(), 
                e.getNumeroMatricule(), e.getEmail(), e.getTelephone(), 
                e.getNomCampus()
            };
            tableModel.addRow(row);
        }
    }
    
    private void ajouterEtudiant() {
        Campus c = (Campus) cmbCampus.getSelectedItem();
        if (c == null) return;
        
        Etudiant etudiant = new Etudiant(
            txtNom.getText().trim(),
            txtPrenom.getText().trim(),
            txtEmail.getText().trim(),
            txtTelephone.getText().trim(),
            txtMatricule.getText().trim(),
            c.getIdCampus()
        );
        
        if (etudiantService.ajouterEtudiant(etudiant)) {
            clearForm();
            loadData();
        }
    }
    
    private void modifierEtudiant() {
        if (selectedId == -1) return;
        Campus c = (Campus) cmbCampus.getSelectedItem();
        if (c == null) return;
        
        Etudiant etudiant = new Etudiant(
            selectedId,
            txtNom.getText().trim(),
            txtPrenom.getText().trim(),
            txtEmail.getText().trim(),
            txtTelephone.getText().trim(),
            txtMatricule.getText().trim(),
            c.getIdCampus()
        );
        
        if (etudiantService.modifierEtudiant(etudiant)) {
            clearForm();
            loadData();
        }
    }
    
    private void supprimerEtudiant() {
        if (selectedId == -1) return;
        if (etudiantService.supprimerEtudiant(selectedId)) {
            clearForm();
            loadData();
        }
    }
    
    private void clearForm() {
        txtNom.setText("");
        txtPrenom.setText("");
        txtMatricule.setText("");
        txtEmail.setText("");
        txtTelephone.setText("");
        if (cmbCampus.getItemCount() > 0) {
            cmbCampus.setSelectedIndex(0);
        }
        selectedId = -1;
        table.clearSelection();
        btnAjouter.setEnabled(true);
        btnModifier.setEnabled(false);
        btnSupprimer.setEnabled(false);
    }
}