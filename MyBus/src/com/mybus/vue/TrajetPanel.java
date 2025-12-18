package com.mybus.vue;

import com.mybus.metier.TrajetService;
import com.mybus.metier.LigneService;
import com.mybus.metier.BusService;
import com.mybus.modele.Trajet;
import com.mybus.modele.Ligne;
import com.mybus.modele.Bus;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Time;
import java.sql.Date;
import java.util.List;

public class TrajetPanel extends JPanel {
    
    private TrajetService trajetService;
    private LigneService ligneService;
    private BusService busService;
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField txtDate, txtHeureDepart;
    private JComboBox<Ligne> cmbLigne;
    private JComboBox<Bus> cmbBus;
    private JComboBox<String> cmbStatut;
    private JButton btnAjouter, btnModifier, btnSupprimer, btnNouveau;
    private int selectedId = -1;
    
    public TrajetPanel() {
        trajetService = new TrajetService();
        ligneService = new LigneService();
        busService = new BusService();
        initComponents();
        loadData();
        loadLignes();
        loadBus();
    }
    
    private void initComponents() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setBackground(Color.WHITE);
        
        // Panel du titre
        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        titlePanel.setBackground(Color.WHITE);
        JLabel titleLabel = new JLabel("Gestion des Trajets");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(41, 128, 185));
        titlePanel.add(titleLabel);
        add(titlePanel, BorderLayout.NORTH);
        
        // Ajouter les panels
        add(createFormPanel(), BorderLayout.WEST);
        add(createTablePanel(), BorderLayout.CENTER);
    }
    
    private JPanel createFormPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createTitledBorder("Planifier un Trajet"));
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
        
        // ComboBox Bus
        JPanel busPanel = new JPanel(new BorderLayout(5, 5));
        busPanel.setBackground(Color.WHITE);
        busPanel.setMaximumSize(new Dimension(330, 60));
        JLabel lblBus = new JLabel("Bus :");
        lblBus.setFont(new Font("Arial", Font.BOLD, 12));
        cmbBus = new JComboBox<>();
        busPanel.add(lblBus, BorderLayout.NORTH);
        busPanel.add(cmbBus, BorderLayout.CENTER);
        panel.add(busPanel);
        
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        
        // Champ Date
        panel.add(createFieldPanel("Date (YYYY-MM-DD) :", txtDate = new JTextField(20)));
        txtDate.setToolTipText("Format: 2025-12-15");
        
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        
        // Champ Heure Départ
        panel.add(createFieldPanel("Heure Départ (HH:MM:SS) :", txtHeureDepart = new JTextField(20)));
        txtHeureDepart.setToolTipText("Format: 07:00:00");
        
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        
        // ComboBox Statut
        JPanel statutPanel = new JPanel(new BorderLayout(5, 5));
        statutPanel.setBackground(Color.WHITE);
        statutPanel.setMaximumSize(new Dimension(330, 60));
        JLabel lblStatut = new JLabel("Statut :");
        lblStatut.setFont(new Font("Arial", Font.BOLD, 12));
        cmbStatut = new JComboBox<>(new String[]{"Planifié", "En cours", "Terminé", "Annulé"});
        statutPanel.add(lblStatut, BorderLayout.NORTH);
        statutPanel.add(cmbStatut, BorderLayout.CENTER);
        panel.add(statutPanel);
        
        panel.add(Box.createRigidArea(new Dimension(0, 20)));
        
        // Panel des boutons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBackground(Color.WHITE);
        
        btnNouveau = createButton("Nouveau", new Color(52, 152, 219));
        btnAjouter = createButton("Planifier", new Color(46, 204, 113));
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
        btnAjouter.addActionListener(e -> ajouterTrajet());
        btnModifier.addActionListener(e -> modifierTrajet());
        btnSupprimer.addActionListener(e -> supprimerTrajet());
        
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
        panel.setBorder(BorderFactory.createTitledBorder("Liste des Trajets"));
        
        // Colonnes de la table
        String[] columns = {"ID", "Ligne", "Bus", "Date", "Heure Départ", "Statut", "Transporteur"};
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
        
        // Définir la largeur des colonnes
        table.getColumnModel().getColumn(0).setPreferredWidth(50);
        table.getColumnModel().getColumn(1).setPreferredWidth(150);
        table.getColumnModel().getColumn(2).setPreferredWidth(120);
        table.getColumnModel().getColumn(3).setPreferredWidth(100);
        table.getColumnModel().getColumn(4).setPreferredWidth(100);
        table.getColumnModel().getColumn(5).setPreferredWidth(80);
        table.getColumnModel().getColumn(6).setPreferredWidth(150);
        
        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        // Panel avec bouton Rafraîchir
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.setBackground(Color.WHITE);
        
        JButton btnRafraichir = createButton("Rafraichir", new Color(52, 152, 219));
        btnRafraichir.addActionListener(e -> loadData());
        bottomPanel.add(btnRafraichir);
        
        panel.add(bottomPanel, BorderLayout.SOUTH);
        
        // Événement de sélection dans la table
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                int row = table.getSelectedRow();
                selectedId = (int) table.getValueAt(row, 0);
                
                // Rechercher et sélectionner la ligne dans la combobox
                String nomLigne = (String) table.getValueAt(row, 1);
                for (int i = 0; i < cmbLigne.getItemCount(); i++) {
                    if (cmbLigne.getItemAt(i).getNomLigne().equals(nomLigne)) {
                        cmbLigne.setSelectedIndex(i);
                        break;
                    }
                }
                
                // Rechercher et sélectionner le bus dans la combobox
                String numeroBus = (String) table.getValueAt(row, 2);
                for (int i = 0; i < cmbBus.getItemCount(); i++) {
                    if (cmbBus.getItemAt(i).getNumeroBus().equals(numeroBus)) {
                        cmbBus.setSelectedIndex(i);
                        break;
                    }
                }
                
                // Remplir les autres champs
                txtDate.setText(table.getValueAt(row, 3).toString());
                txtHeureDepart.setText(table.getValueAt(row, 4).toString());
                cmbStatut.setSelectedItem((String) table.getValueAt(row, 5));
                
                // Gérer l'état des boutons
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
    
    private void loadBus() {
        cmbBus.removeAllItems();
        List<Bus> liste = busService.getBusDisponibles();
        for (Bus b : liste) {
            cmbBus.addItem(b);
        }
    }
    
    private void loadData() {
        tableModel.setRowCount(0);
        List<Trajet> liste = trajetService.getAllTrajets();
        
        for (Trajet t : liste) {
            Object[] row = {
                t.getIdTrajet(), 
                t.getNomLigne(), 
                t.getNumeroBus(), 
                t.getDateTrajet(), 
                t.getHeureDepart(), 
                t.getStatut(),
                t.getNomTransporteur()
            };
            tableModel.addRow(row);
        }
    }
    
    private void ajouterTrajet() {
        try {
            Ligne l = (Ligne) cmbLigne.getSelectedItem();
            Bus b = (Bus) cmbBus.getSelectedItem();
            
            if (l == null || b == null) {
                JOptionPane.showMessageDialog(this, 
                    "Veuillez sélectionner une ligne et un bus !", 
                    "Erreur", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            Trajet trajet = new Trajet(
                l.getIdLigne(),
                b.getIdBus(),
                Date.valueOf(txtDate.getText().trim()),
                Time.valueOf(txtHeureDepart.getText().trim()),
                null,
                (String) cmbStatut.getSelectedItem()
            );
            
            if (trajetService.ajouterTrajet(trajet)) {
                clearForm();
                loadData();
            }
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, 
                "Format invalide !\n\n" +
                "Date: YYYY-MM-DD (ex: 2025-12-15)\n" +
                "Heure: HH:MM:SS (ex: 07:00:00)", 
                "Erreur de Format", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void modifierTrajet() {
        if (selectedId == -1) {
            JOptionPane.showMessageDialog(this, 
                "Veuillez sélectionner un trajet à modifier !", 
                "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            Ligne l = (Ligne) cmbLigne.getSelectedItem();
            Bus b = (Bus) cmbBus.getSelectedItem();
            
            if (l == null || b == null) {
                JOptionPane.showMessageDialog(this, 
                    "Veuillez sélectionner une ligne et un bus !", 
                    "Erreur", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            Trajet trajet = new Trajet(
                selectedId,
                l.getIdLigne(),
                b.getIdBus(),
                Date.valueOf(txtDate.getText().trim()),
                Time.valueOf(txtHeureDepart.getText().trim()),
                null,
                (String) cmbStatut.getSelectedItem()
            );
            
            if (trajetService.modifierTrajet(trajet)) {
                clearForm();
                loadData();
            }
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, 
                "Format invalide !\n\n" +
                "Date: YYYY-MM-DD (ex: 2025-12-15)\n" +
                "Heure: HH:MM:SS (ex: 07:00:00)", 
                "Erreur de Format", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void supprimerTrajet() {
        if (selectedId == -1) {
            JOptionPane.showMessageDialog(this, 
                "Veuillez sélectionner un trajet à supprimer !", 
                "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (trajetService.supprimerTrajet(selectedId)) {
            clearForm();
            loadData();
        }
    }
    
    private void clearForm() {
        txtDate.setText("");
        txtHeureDepart.setText("");
        if (cmbLigne.getItemCount() > 0) {
            cmbLigne.setSelectedIndex(0);
        }
        if (cmbBus.getItemCount() > 0) {
            cmbBus.setSelectedIndex(0);
        }
        cmbStatut.setSelectedIndex(0);
        selectedId = -1;
        table.clearSelection();
        btnAjouter.setEnabled(true);
        btnModifier.setEnabled(false);
        btnSupprimer.setEnabled(false);
    }
}