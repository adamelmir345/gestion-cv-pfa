package presentation;

import model.Formation;
import service.CandidatService;

import javax.swing.*;
import java.awt.*;

public class FormationDialog extends JDialog {
    private JTextField diplomeField, etablissementField, anneeDebutField, anneeFinField;
    private JTextArea descriptionArea;
    private boolean confirmed = false;
    private CandidatService service;
    private int candidatId;
    
    public FormationDialog(JFrame parent, CandidatService service, int candidatId) {
        super(parent, "Ajouter une formation", true);
        this.service = service;
        this.candidatId = candidatId;
        initUI();
        setSize(500, 400);
        setLocationRelativeTo(parent);
        setVisible(true);
    }
    
    private void initUI() {
        setLayout(new BorderLayout());
        
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        // Diplôme
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Diplôme:"), gbc);
        gbc.gridx = 1;
        diplomeField = new JTextField(20);
        panel.add(diplomeField, gbc);
        
        // Établissement
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Établissement:"), gbc);
        gbc.gridx = 1;
        etablissementField = new JTextField(20);
        panel.add(etablissementField, gbc);
        
        // Année début
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Année début:"), gbc);
        gbc.gridx = 1;
        anneeDebutField = new JTextField(10);
        panel.add(anneeDebutField, gbc);
        
        // Année fin
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(new JLabel("Année fin:"), gbc);
        gbc.gridx = 1;
        anneeFinField = new JTextField(10);
        panel.add(anneeFinField, gbc);
        
        // Description
        gbc.gridx = 0; gbc.gridy = 4;
        panel.add(new JLabel("Description:"), gbc);
        gbc.gridx = 1;
        descriptionArea = new JTextArea(5, 20);
        JScrollPane scrollPane = new JScrollPane(descriptionArea);
        panel.add(scrollPane, gbc);
        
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
            Formation formation = new Formation();
            formation.setCandidatId(candidatId);
            formation.setDiplome(diplomeField.getText());
            formation.setEtablissement(etablissementField.getText());
            formation.setAnneeDebut(Integer.parseInt(anneeDebutField.getText()));
            formation.setAnneeFin(Integer.parseInt(anneeFinField.getText()));
            formation.setDescription(descriptionArea.getText());
            
            service.addFormation(formation);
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