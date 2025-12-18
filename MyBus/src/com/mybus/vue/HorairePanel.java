package com.mybus.vue;

import com.mybus.metier.HoraireService;
import com.mybus.metier.LigneService;
import com.mybus.metier.CampusService;
import com.mybus.modele.Horaire;
import com.mybus.modele.Ligne;
import com.mybus.modele.Campus;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Time;
import java.sql.Date;
import java.util.List;

public class HorairePanel extends JPanel {
    
    private HoraireService horaireService;
    private LigneService ligneService;
    private CampusService campusService;
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField txtHeureDepart, txtHeureRetour, txtNombreBus;
    private JComboBox<Ligne> cmbLigne;
    private JComboBox<Campus> cmbCampus;
    private JButton btnAjouter, btnModifier, btnSupprimer, btnNouveau;
    private int selectedId = -1;
    
    public HorairePanel() {
        horaireService = new HoraireService();
        ligneService = new LigneService();
        campusService = new CampusService();
        initComponents();
        loadData();
        loadLignes();
        loadCampus();
    }
    
    private void initComponents() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setBackground(Color.WHITE);
        
        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        titlePanel.setBackground(Color.WHITE);
        JLabel titleLabel = new JLabel("Gestion des Horaires");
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
        
        // ComboBox Ligne
        JPanel lignePanel = new JPanel(new BorderLayout(5, 5));
        lignePanel.setBackground(Color.WHITE);
        lignePanel.setMaximumSize(new Dimension(330, 60));
        JLabel lblLigne = new JLabel("Ligne :");
        lblLigne.setFont(new Font("Arial", Font.BOLD, 12));
        cmbLigne = new JComboBox<>();
        lignePanel.add(lblLigne, BorderLayout.NORTH);
        lignePanel.add(cmbLigne, BorderLayout.CENTER);
        panel.add(lignePanel);
        
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        
        // ComboBox Campus
        JPanel campusPanel = new JPanel(new BorderLayout(5, 5));
        campusPanel.setBackground(Color.WHITE);
        campusPanel.setMaximumSize(new Dimension(330, 60));
        JLabel lblCampus = new JLabel("Campus :");
        lblCampus.setFont(new Font("Arial", Font.BOLD, 12));
        cmbCampus = new JComboBox<>();
        campusPanel.add(lblCampus, BorderLayout.NORTH);
        campusPanel.add(cmbCampus, BorderLayout.CENTER);
        panel.add(campusPanel);
        
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        
        // Champs texte
        panel.add(createFieldPanel("Heure Départ (HH:MM:SS) :", txtHeureDepart = new JTextField(20)));
        txtHeureDepart.setToolTipText("Format: 07:00:00");
        
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        
        panel.add(createFieldPanel("Heure Retour (HH:MM:SS) :", txtHeureRetour = new JTextField(20)));
        txtHeureRetour.setToolTipText("Format: 17:00:00");
        
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        
        panel.add(createFieldPanel("Nombre de Bus :", txtNombreBus = new JTextField(20)));
        txtNombreBus.setToolTipText("Nombre entier positif");
        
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
        
        // Actions
        btnNouveau.addActionListener(e -> clearForm());
        btnAjouter.addActionListener(e -> ajouterHoraire());
        btnModifier.addActionListener(e -> modifierHoraire());
        btnSupprimer.addActionListener(e -> supprimerHoraire());
        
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
        panel.setBorder(BorderFactory.createTitledBorder("Liste des Horaires"));
        
        String[] columns = {"ID", "Ligne", "Campus", "Départ", "Retour", "Nb Bus", "Transporteur"};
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
        table.getColumnModel().getColumn(1).setPreferredWidth(150);
        table.getColumnModel().getColumn(2).setPreferredWidth(150);
        table.getColumnModel().getColumn(3).setPreferredWidth(80);
        table.getColumnModel().getColumn(4).setPreferredWidth(80);
        table.getColumnModel().getColumn(5).setPreferredWidth(70);
        table.getColumnModel().getColumn(6).setPreferredWidth(150);
        
        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        // Bouton rafraîchir
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.setBackground(Color.WHITE);
        JButton btnRafraichir = createButton("Rafraichir", new Color(52, 152, 219));
        btnRafraichir.addActionListener(e -> loadData());
        bottomPanel.add(btnRafraichir);
        panel.add(bottomPanel, BorderLayout.SOUTH);
        
        // Sélection dans la table
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                int row = table.getSelectedRow();
                selectedId = (int) table.getValueAt(row, 0);
                
                // Rechercher la ligne dans la combobox
                String nomLigne = (String) table.getValueAt(row, 1);
                for (int i = 0; i < cmbLigne.getItemCount(); i++) {
                    if (cmbLigne.getItemAt(i).getNomLigne().equals(nomLigne)) {
                        cmbLigne.setSelectedIndex(i);
                        break;
                    }
                }
                
                // Rechercher le campus dans la combobox
                String nomCampus = (String) table.getValueAt(row, 2);
                for (int i = 0; i < cmbCampus.getItemCount(); i++) {
                    if (cmbCampus.getItemAt(i).getNomCampus().equals(nomCampus)) {
                        cmbCampus.setSelectedIndex(i);
                        break;
                    }
                }
                
                txtHeureDepart.setText(table.getValueAt(row, 3).toString());
                txtHeureRetour.setText(table.getValueAt(row, 4).toString());
                txtNombreBus.setText(table.getValueAt(row, 5).toString());
                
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
    
    private void loadLignes() {
        cmbLigne.removeAllItems();
        List<Ligne> liste = ligneService.getAllLignes();
        for (Ligne l : liste) {
            cmbLigne.addItem(l);
        }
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
        List<Horaire> liste = horaireService.getAllHoraires();
        
        for (Horaire h : liste) {
            Object[] row = {
                h.getIdHoraire(), 
                h.getNomLigne(), 
                h.getNomCampus(), 
                h.getHeureDepart(), 
                h.getHeureRetour(), 
                h.getNombreBus(),
                h.getNomTransporteur()
            };
            tableModel.addRow(row);
        }
    }
    
    private void ajouterHoraire() {
        try {
            Ligne l = (Ligne) cmbLigne.getSelectedItem();
            Campus c = (Campus) cmbCampus.getSelectedItem();
            
            if (l == null || c == null) {
                JOptionPane.showMessageDialog(this, 
                    "Veuillez sélectionner une ligne et un campus !", 
                    "Erreur", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            Horaire horaire = new Horaire(
                l.getIdLigne(),
                c.getIdCampus(),
                Time.valueOf(txtHeureDepart.getText().trim()),
                Time.valueOf(txtHeureRetour.getText().trim()),
                Integer.parseInt(txtNombreBus.getText().trim()),
                new Date(System.currentTimeMillis()),
                null
            );
            
            if (horaireService.ajouterHoraire(horaire)) {
                clearForm();
                loadData();
            }
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, 
                "Format invalide !\nHeure: HH:MM:SS (ex: 07:00:00)\nNombre de bus: nombre entier", 
                "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void modifierHoraire() {
        if (selectedId == -1) {
            JOptionPane.showMessageDialog(this, 
                "Veuillez sélectionner un horaire à modifier !", 
                "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            Ligne l = (Ligne) cmbLigne.getSelectedItem();
            Campus c = (Campus) cmbCampus.getSelectedItem();
            
            if (l == null || c == null) return;
            
            Horaire horaire = new Horaire(
                selectedId,
                l.getIdLigne(),
                c.getIdCampus(),
                Time.valueOf(txtHeureDepart.getText().trim()),
                Time.valueOf(txtHeureRetour.getText().trim()),
                Integer.parseInt(txtNombreBus.getText().trim()),
                new Date(System.currentTimeMillis()),
                null
            );
            
            if (horaireService.modifierHoraire(horaire)) {
                clearForm();
                loadData();
            }
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, 
                "Format invalide !\nHeure: HH:MM:SS (ex: 07:00:00)\nNombre de bus: nombre entier", 
                "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void supprimerHoraire() {
        if (selectedId == -1) {
            JOptionPane.showMessageDialog(this, 
                "Veuillez sélectionner un horaire à supprimer !", 
                "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (horaireService.supprimerHoraire(selectedId)) {
            clearForm();
            loadData();
        }
    }
    
    private void clearForm() {
        txtHeureDepart.setText("");
        txtHeureRetour.setText("");
        txtNombreBus.setText("");
        if (cmbLigne.getItemCount() > 0) cmbLigne.setSelectedIndex(0);
        if (cmbCampus.getItemCount() > 0) cmbCampus.setSelectedIndex(0);
        selectedId = -1;
        table.clearSelection();
        btnAjouter.setEnabled(true);
        btnModifier.setEnabled(false);
        btnSupprimer.setEnabled(false);
    }
}