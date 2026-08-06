package presentation;

import model.Candidat;
import service.CandidatService;

import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class CandidatFormView extends JPanel {
    private CandidatService service;
    private MainFrame parent;
    private Candidat candidat;
    private boolean isEdit;
    
    private JTextField nomField, prenomField, emailField, telephoneField, adresseField;
    private JFormattedTextField dateField;
    
    public CandidatFormView(CandidatService service, MainFrame parent, Candidat candidat) {
        this.service = service;
        this.parent = parent;
        this.candidat = candidat;
        this.isEdit = candidat != null;
        initUI();
        
        if (isEdit) {
            remplirChamps();
        }
    }
    
    private void initUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Titre
        JLabel title = new JLabel(isEdit ? "✏ Modifier un Candidat" : "➕ Nouveau Candidat", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        add(title, BorderLayout.NORTH);
        
        // Formulaire
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;
        
        // Champs
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Nom:"), gbc);
        gbc.gridx = 1;
        nomField = new JTextField(20);
        formPanel.add(nomField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Prénom:"), gbc);
        gbc.gridx = 1;
        prenomField = new JTextField(20);
        formPanel.add(prenomField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1;
        emailField = new JTextField(20);
        formPanel.add(emailField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(new JLabel("Téléphone:"), gbc);
        gbc.gridx = 1;
        telephoneField = new JTextField(20);
        formPanel.add(telephoneField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 4;
        formPanel.add(new JLabel("Date naissance (JJ/MM/AAAA):"), gbc);
        gbc.gridx = 1;
        dateField = new JFormattedTextField(new SimpleDateFormat("dd/MM/yyyy"));
        dateField.setColumns(20);
        formPanel.add(dateField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 5;
        formPanel.add(new JLabel("Adresse:"), gbc);
        gbc.gridx = 1;
        adresseField = new JTextField(20);
        formPanel.add(adresseField, gbc);
        
        add(formPanel, BorderLayout.CENTER);
        
        // Boutons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        
        JButton btnSave = new JButton("💾 Enregistrer");
        JButton btnAnnuler = new JButton("❌ Annuler");
        
        btnSave.addActionListener(e -> enregistrer());
        btnAnnuler.addActionListener(e -> parent.afficherVue("list"));
        
        buttonPanel.add(btnSave);
        buttonPanel.add(btnAnnuler);
        
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    private void remplirChamps() {
        nomField.setText(candidat.getNom());
        prenomField.setText(candidat.getPrenom());
        emailField.setText(candidat.getEmail());
        telephoneField.setText(candidat.getTelephone());
        adresseField.setText(candidat.getAdresse());
        
        if (candidat.getDateNaissance() != null) {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            dateField.setText(sdf.format(candidat.getDateNaissance()));
        }
    }
    
    private void enregistrer() {
        if (nomField.getText().trim().isEmpty() || prenomField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nom et prénom sont obligatoires", "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            if (!isEdit) {
                candidat = new Candidat();
            }
            
            candidat.setNom(nomField.getText().trim());
            candidat.setPrenom(prenomField.getText().trim());
            candidat.setEmail(emailField.getText().trim());
            candidat.setTelephone(telephoneField.getText().trim());
            candidat.setAdresse(adresseField.getText().trim());
            
            if (dateField.getText() != null && !dateField.getText().trim().isEmpty()) {
                SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
                Date date = sdf.parse(dateField.getText());
                candidat.setDateNaissance(date);
            }
            
            service.saveCandidat(candidat);
            JOptionPane.showMessageDialog(this, "Candidat enregistré avec succès !");
            parent.afficherVue("list");
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erreur: " + e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
}