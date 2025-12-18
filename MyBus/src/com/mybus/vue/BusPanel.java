package com.mybus.vue;

import com.mybus.metier.BusService;
import com.mybus.metier.TransporteurService;
import com.mybus.modele.Bus;
import com.mybus.modele.Transporteur;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class BusPanel extends JPanel {
    
    private BusService busService;
    private TransporteurService transporteurService;
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField txtNumero, txtCapacite;
    private JComboBox<String> cmbEtat;
    private JComboBox<Transporteur> cmbTransporteur;
    private JButton btnAjouter, btnModifier, btnSupprimer, btnNouveau;
    private int selectedId = -1;
    
    public BusPanel() {
        busService = new BusService();
        transporteurService = new TransporteurService();
        initComponents();
        loadData();
        loadTransporteurs();
    }
    
    private void initComponents() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setBackground(Color.WHITE);
        
        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        titlePanel.setBackground(Color.WHITE);
        JLabel titleLabel = new JLabel("Gestion des Bus");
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
        panel.setPreferredSize(new Dimension(350, 500));
        
        panel.add(createFieldPanel("Numéro du Bus :", txtNumero = new JTextField(20)));
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(createFieldPanel("Capacité :", txtCapacite = new JTextField(20)));
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        
        JPanel etatPanel = new JPanel(new BorderLayout(5, 5));
        etatPanel.setBackground(Color.WHITE);
        etatPanel.setMaximumSize(new Dimension(330, 60));
        JLabel lblEtat = new JLabel("État :");
        lblEtat.setFont(new Font("Arial", Font.BOLD, 12));
        cmbEtat = new JComboBox<>(new String[]{"Disponible", "En maintenance", "Hors service"});
        etatPanel.add(lblEtat, BorderLayout.NORTH);
        etatPanel.add(cmbEtat, BorderLayout.CENTER);
        panel.add(etatPanel);
        
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        
        JPanel transporteurPanel = new JPanel(new BorderLayout(5, 5));
        transporteurPanel.setBackground(Color.WHITE);
        transporteurPanel.setMaximumSize(new Dimension(330, 60));
        JLabel lblTransporteur = new JLabel("Transporteur :");
        lblTransporteur.setFont(new Font("Arial", Font.BOLD, 12));
        cmbTransporteur = new JComboBox<>();
        transporteurPanel.add(lblTransporteur, BorderLayout.NORTH);
        transporteurPanel.add(cmbTransporteur, BorderLayout.CENTER);
        panel.add(transporteurPanel);
        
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
        btnAjouter.addActionListener(e -> ajouterBus());
        btnModifier.addActionListener(e -> modifierBus());
        btnSupprimer.addActionListener(e -> supprimerBus());
        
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
        panel.setBorder(BorderFactory.createTitledBorder("Liste des Bus"));
        
        String[] columns = {"ID", "Numéro", "Capacité", "État", "Transporteur"};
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
                txtNumero.setText((String) table.getValueAt(row, 1));
                txtCapacite.setText(String.valueOf(table.getValueAt(row, 2)));
                cmbEtat.setSelectedItem((String) table.getValueAt(row, 3));
                
                String nomTransporteur = (String) table.getValueAt(row, 4);
                for (int i = 0; i < cmbTransporteur.getItemCount(); i++) {
                    if (cmbTransporteur.getItemAt(i).getNomTransporteur().equals(nomTransporteur)) {
                        cmbTransporteur.setSelectedIndex(i);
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
    
    private void loadTransporteurs() {
        cmbTransporteur.removeAllItems();
        List<Transporteur> liste = transporteurService.getAllTransporteurs();
        for (Transporteur t : liste) {
            cmbTransporteur.addItem(t);
        }
    }
    
    private void loadData() {
        tableModel.setRowCount(0);
        List<Bus> liste = busService.getAllBus();
        
        for (Bus b : liste) {
            Object[] row = {b.getIdBus(), b.getNumeroBus(), b.getCapacite(), b.getEtat(), b.getNomTransporteur()};
            tableModel.addRow(row);
        }
    }
    
    private void ajouterBus() {
        try {
            Transporteur t = (Transporteur) cmbTransporteur.getSelectedItem();
            if (t == null) return;
            
            Bus bus = new Bus(
                txtNumero.getText().trim(),
                Integer.parseInt(txtCapacite.getText().trim()),
                (String) cmbEtat.getSelectedItem(),
                t.getIdTransporteur()
            );
            
            if (busService.ajouterBus(bus)) {
                clearForm();
                loadData();
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "La capacité doit être un nombre !", "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void modifierBus() {
        if (selectedId == -1) return;
        try {
            Transporteur t = (Transporteur) cmbTransporteur.getSelectedItem();
            if (t == null) return;
            
            Bus bus = new Bus(
                selectedId,
                txtNumero.getText().trim(),
                Integer.parseInt(txtCapacite.getText().trim()),
                (String) cmbEtat.getSelectedItem(),
                t.getIdTransporteur()
            );
            
            if (busService.modifierBus(bus)) {
                clearForm();
                loadData();
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "La capacité doit être un nombre !", "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void supprimerBus() {
        if (selectedId == -1) return;
        if (busService.supprimerBus(selectedId)) {
            clearForm();
            loadData();
        }
    }
    
    private void clearForm() {
        txtNumero.setText("");
        txtCapacite.setText("");
        cmbEtat.setSelectedIndex(0);
        if (cmbTransporteur.getItemCount() > 0) {
            cmbTransporteur.setSelectedIndex(0);
        }
        selectedId = -1;
        table.clearSelection();
        btnAjouter.setEnabled(true);
        btnModifier.setEnabled(false);
        btnSupprimer.setEnabled(false);
    }
}