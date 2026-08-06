package presentation;

import model.Experience;
import service.CandidatService;

import javax.swing.*;
import java.awt.*;
import java.sql.Date;
import java.text.SimpleDateFormat;

public class ExperienceDialog extends JDialog {
    private JTextField posteField, entrepriseField, dateDebutField, dateFinField;
    private JTextArea descriptionArea;
    private boolean confirmed = false;
    private CandidatService service;
    private int candidatId;
    
    public ExperienceDialog(JFrame parent, CandidatService service, int candidatId) {
        super(parent, "Ajouter une expérience", true);
        this.service = service;
        this.candidatId = candidatId;
        initUI();
        setSize(500, 450);
        setLocationRelativeTo(parent);
        setVisible(true);
    }
    
    private void initUI() {
        setLayout(new BorderLayout());
        
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        // Poste
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Poste:"), gbc);
        gbc.gridx = 1;
        posteField = new JTextField(20);
        panel.add(posteField, gbc);
        
        // Entreprise
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Entreprise:"), gbc);
        gbc.gridx = 1;
        entrepriseField = new JTextField(20);
        panel.add(entrepriseField, gbc);
        
        // Date début
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Date début (AAAA-MM-JJ):"), gbc);
        gbc.gridx = 1;
        dateDebutField = new JTextField(15);
        panel.add(dateDebutField, gbc);
        
        // Date fin
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(new JLabel("Date fin (AAAA-MM-JJ):"), gbc);
        gbc.gridx = 1;
        dateFinField = new JTextField(15);
        panel.add(dateFinField, gbc);
        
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
            Experience experience = new Experience();
            experience.setCandidatId(candidatId);
            experience.setPoste(posteField.getText());
            experience.setEntreprise(entrepriseField.getText());
            experience.setDateDebut(Date.valueOf(dateDebutField.getText()));
            experience.setDateFin(Date.valueOf(dateFinField.getText()));
            experience.setDescription(descriptionArea.getText());
            
            service.addExperience(experience);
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