package presentation;

import model.Competence;
import service.CandidatService;

import javax.swing.*;
import java.awt.*;

public class CompetenceDialog extends JDialog {
    private JTextField libelleField, categorieField;
    private JComboBox<String> niveauCombo;
    private boolean confirmed = false;
    private CandidatService service;
    private int candidatId;
    
    public CompetenceDialog(JFrame parent, CandidatService service, int candidatId) {
        super(parent, "Ajouter une compétence", true);
        this.service = service;
        this.candidatId = candidatId;
        initUI();
        setSize(400, 250);
        setLocationRelativeTo(parent);
        setVisible(true);
    }
    
    private void initUI() {
        setLayout(new BorderLayout());
        
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        // Compétence
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Compétence:"), gbc);
        gbc.gridx = 1;
        libelleField = new JTextField(20);
        panel.add(libelleField, gbc);
        
        // Niveau
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Niveau:"), gbc);
        gbc.gridx = 1;
        String[] niveaux = {"Débutant", "Intermédiaire", "Avancé", "Expert"};
        niveauCombo = new JComboBox<>(niveaux);
        panel.add(niveauCombo, gbc);
        
        // Catégorie
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Catégorie:"), gbc);
        gbc.gridx = 1;
        categorieField = new JTextField(20);
        panel.add(categorieField, gbc);
        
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
            Competence competence = new Competence();
            competence.setCandidatId(candidatId);
            competence.setLibelle(libelleField.getText());
            competence.setNiveau((String) niveauCombo.getSelectedItem());
            competence.setCategorie(categorieField.getText());
            
            service.addCompetence(competence);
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