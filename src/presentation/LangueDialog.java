package presentation;

import model.Langue;
import service.CandidatService;

import javax.swing.*;
import java.awt.*;

public class LangueDialog extends JDialog {
    private JTextField nomField;
    private JComboBox<String> niveauCombo;
    private boolean confirmed = false;
    private CandidatService service;
    private int candidatId;
    
    public LangueDialog(JFrame parent, CandidatService service, int candidatId) {
        super(parent, "Ajouter une langue", true);
        this.service = service;
        this.candidatId = candidatId;
        initUI();
        setSize(400, 200);
        setLocationRelativeTo(parent);
        setVisible(true);
    }
    
    private void initUI() {
        setLayout(new BorderLayout());
        
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        // Langue
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Langue:"), gbc);
        gbc.gridx = 1;
        nomField = new JTextField(20);
        panel.add(nomField, gbc);
        
        // Niveau
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Niveau:"), gbc);
        gbc.gridx = 1;
        String[] niveaux = {"Débutant", "Intermédiaire", "Courant", "Langue maternelle"};
        niveauCombo = new JComboBox<>(niveaux);
        panel.add(niveauCombo, gbc);
        
        add(panel, BorderLayout.CENTER);
        
        // Boutons
        JPanel buttonPanel = new JPanel();
        JButton btnOK = new JButton("Enregistrer");
        JButton btnCancel = new JButton("Annuler");
        
        btnOK.addActionListener(e -> save());
        btnCancel.addActionListener(e -> dispose());
        
        buttonPanel.add(btnOK);
        buttonPanel.add(btnCancel);
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    private void save() {
        try {
            Langue langue = new Langue();
            langue.setCandidatId(candidatId);
            langue.setNom(nomField.getText());
            langue.setNiveau((String) niveauCombo.getSelectedItem());
            
            service.addLangue(langue);
            confirmed = true;
            dispose();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erreur: " + e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public boolean isConfirmed() {
        return confirmed;
    }
}