package com.mybus.dao;

import com.mybus.vue.BusPanel;
import com.mybus.vue.CampusPanel;
import com.mybus.vue.EtudiantPanel;
import com.mybus.vue.HorairePanel;
import com.mybus.vue.LignePanel;
import com.mybus.vue.TrajetPanel;
import com.mybus.vue.TransporteurPanel;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MainFrame extends JFrame {
    
    private JPanel mainPanel;
    private JPanel menuPanel;
    private JPanel contentPanel;
    
    public MainFrame() {
        initComponents();
        setLocationRelativeTo(null);
    }
    
    private void initComponents() {
        setTitle("My Bus - Gestion du Transport Universitaire");
        setSize(1200, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        // Panel du haut (En-tête)
        JPanel headerPanel = createHeaderPanel();
        add(headerPanel, BorderLayout.NORTH);
        
        // Panel de gauche (Menu)
        menuPanel = createMenuPanel();
        add(menuPanel, BorderLayout.WEST);
        
        // Panel central (Contenu)
        contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(Color.WHITE);
        showWelcomePanel();
        add(contentPanel, BorderLayout.CENTER);
    }
    
    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(new Color(41, 128, 185)); // Bleu
        panel.setPreferredSize(new Dimension(1200, 80));
        panel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 20));
        
        
        JLabel logoLabel = new JLabel();
        try {
            
            Font emojiFont = null;
            String[] fontNames = {"Segoe UI Emoji", "Apple Color Emoji", "Noto Color Emoji", "Arial Unicode MS", "Symbola"};
            
            for (String fontName : fontNames) {
                Font testFont = new Font(fontName, Font.PLAIN, 40);
                if (testFont.getFamily().equals(fontName)) {
                    emojiFont = testFont;
                    break;
                }
            }
            
            if (emojiFont != null) {
                logoLabel.setFont(emojiFont);
            } else {
                logoLabel.setFont(new Font("Dialog", Font.PLAIN, 40));
            }
            
            logoLabel.setText("🚌"); 
        } catch (Exception e) {
            logoLabel.setText("BUS");
            logoLabel.setFont(new Font("Arial", Font.BOLD, 40));
        }
        
        logoLabel.setForeground(Color.WHITE);
        
        // Titre
        JLabel titleLabel = new JLabel("MY BUS");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 32));
        titleLabel.setForeground(Color.WHITE);
        
        // Sous-titre
        JLabel subtitleLabel = new JLabel("Gestion du Transport Universitaire - Bejaia");
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitleLabel.setForeground(Color.WHITE);
        
        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setBackground(new Color(41, 128, 185));
        textPanel.add(titleLabel);
        textPanel.add(subtitleLabel);
        
        panel.add(logoLabel);
        panel.add(textPanel);
        
        return panel;
    }
    
    private JPanel createMenuPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(new Color(52, 73, 94)); // Gris foncé
        panel.setPreferredSize(new Dimension(250, 600));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        
        // Boutons du menu - AVEC EMOJIS
        addMenuButton(panel, "🏠 Accueil", e -> showWelcomePanel());
        addMenuButton(panel, "🚍 Transporteurs", e -> showTransporteurPanel());
        addMenuButton(panel, "🏫 Campus", e -> showCampusPanel());
        addMenuButton(panel, "🛣 Lignes", e -> showLignePanel());
        addMenuButton(panel, "🚌 Bus", e -> showBusPanel());
        addMenuButton(panel, "🕐 Horaires", e -> showHorairePanel());
        addMenuButton(panel, "🎓 Etudiants", e -> showEtudiantPanel());
        addMenuButton(panel, "📍 Trajets", e -> showTrajetPanel());
        
        // Espace flexible
        panel.add(Box.createVerticalGlue());
        
        // Bouton Quitter - AVEC EMOJI
        JButton btnQuitter = createStyledButton("Quitter", new Color(231, 76, 60));
        btnQuitter.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, 
                "Voulez-vous vraiment quitter l'application ?", 
                "Confirmation", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });
        panel.add(btnQuitter);
        
        return panel;
    }
    
    private void addMenuButton(JPanel panel, String text, ActionListener action) {
        JButton button = createStyledButton(text, new Color(41, 128, 185));
        
        Font font = new Font("Segoe UI Emoji", Font.BOLD, 14); 
        
        button.setFont(font);
        button.addActionListener(action);
        panel.add(button);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
    }
    
    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setMaximumSize(new Dimension(230, 45));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setBackground(bgColor);
        button.setForeground(Color.BLACK);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Effet hover
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(bgColor.brighter());
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(bgColor);
            }
        });
        
        return button;
    }
    
    private void showWelcomePanel() {
        contentPanel.removeAll();
        
        JPanel welcomePanel = new JPanel();
        welcomePanel.setLayout(new BoxLayout(welcomePanel, BoxLayout.Y_AXIS));
        welcomePanel.setBackground(Color.WHITE);
        welcomePanel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));
        
        JLabel welcomeLabel = new JLabel("Bienvenue dans My Bus");
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 36));
        welcomeLabel.setForeground(new Color(41, 128, 185));
        welcomeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel infoLabel = new JLabel("Système de Gestion du Transport Universitaire");
        infoLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        infoLabel.setForeground(new Color(127, 140, 141));
        infoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel iconLabel = new JLabel("🚌");
        try {
            // Essayer d'utiliser une police qui supporte les emojis
            Font emojiFont = new Font("Segoe UI Emoji", Font.PLAIN, 120);
            iconLabel.setFont(emojiFont);
        } catch (Exception e) {
            iconLabel.setFont(new Font("Dialog", Font.BOLD, 120));
        }
        iconLabel.setForeground(new Color(41, 128, 185));
        iconLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel instructionLabel = new JLabel("Sélectionnez une option dans le menu de gauche pour commencer");
        instructionLabel.setFont(new Font("Arial", Font.ITALIC, 14));
        instructionLabel.setForeground(new Color(149, 165, 166));
        instructionLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        welcomePanel.add(Box.createVerticalGlue());
        welcomePanel.add(welcomeLabel);
        welcomePanel.add(Box.createRigidArea(new Dimension(0, 20)));
        welcomePanel.add(infoLabel);
        welcomePanel.add(Box.createRigidArea(new Dimension(0, 50)));
        welcomePanel.add(iconLabel);
        welcomePanel.add(Box.createRigidArea(new Dimension(0, 50)));
        welcomePanel.add(instructionLabel);
        welcomePanel.add(Box.createVerticalGlue());
        
        contentPanel.add(welcomePanel, BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }
    
    private void showTransporteurPanel() {
        contentPanel.removeAll();
        contentPanel.add(new TransporteurPanel(), BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }
    
    private void showCampusPanel() {
        contentPanel.removeAll();
        contentPanel.add(new CampusPanel(), BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }
    
    private void showLignePanel() {
        contentPanel.removeAll();
        contentPanel.add(new LignePanel(), BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }
    
    private void showBusPanel() {
        contentPanel.removeAll();
        contentPanel.add(new BusPanel(), BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }
    
    private void showHorairePanel() {
        contentPanel.removeAll();
        contentPanel.add(new HorairePanel(), BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }
    
    private void showEtudiantPanel() {
        contentPanel.removeAll();
        contentPanel.add(new EtudiantPanel(), BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }
    
    private void showTrajetPanel() {
        contentPanel.removeAll();
        contentPanel.add(new TrajetPanel(), BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }
    
    public static void main(String[] args) {
        // Look and Feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}