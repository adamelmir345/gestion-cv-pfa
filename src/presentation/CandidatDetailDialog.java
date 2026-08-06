package presentation;

import model.*;
import service.CandidatService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CandidatDetailDialog extends JDialog {
    private CandidatService service;
    private Candidat candidat;
    private JTable formationTable, experienceTable, competenceTable, langueTable;
    private DefaultTableModel formationModel, experienceModel, competenceModel, langueModel;
    private JButton btnSupprimerFormation, btnSupprimerExperience, btnSupprimerCompetence, btnSupprimerLangue;
    
    public CandidatDetailDialog(JFrame parent, CandidatService service, Candidat candidat) {
        super(parent, "CV Complet - " + candidat.getNomComplet(), true);
        this.service = service;
        this.candidat = candidat;
        initUI();
        setSize(850, 650);
        setLocationRelativeTo(parent);
        setVisible(true);
    }
    
    private void initUI() {
        setLayout(new BorderLayout());
        
        JTabbedPane tabs = new JTabbedPane();
        
        // Onglet Informations
        tabs.addTab("📋 Informations", panelInfos());
        
        // Onglet Formations
        tabs.addTab("🎓 Formations", panelFormations());
        
        // Onglet Expériences
        tabs.addTab("💼 Expériences", panelExperiences());
        
        // Onglet Compétences
        tabs.addTab("🛠 Compétences", panelCompetences());
        
        // Onglet Langues
        tabs.addTab("🌐 Langues", panelLangues());
        
        add(tabs, BorderLayout.CENTER);
        
        // Bouton fermer
        JButton btnFermer = new JButton("Fermer");
        btnFermer.addActionListener(e -> dispose());
        
        JPanel bottomPanel = new JPanel();
        bottomPanel.add(btnFermer);
        add(bottomPanel, BorderLayout.SOUTH);
    }
    
    private JPanel panelInfos() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        ajouterLigne(panel, gbc, "Nom complet:", candidat.getNomComplet(), 0);
        ajouterLigne(panel, gbc, "Email:", candidat.getEmail(), 1);
        ajouterLigne(panel, gbc, "Téléphone:", candidat.getTelephone(), 2);
        ajouterLigne(panel, gbc, "Date naissance:", candidat.getDateNaissance() != null ? candidat.getDateNaissance().toString() : "-", 3);
        ajouterLigne(panel, gbc, "Adresse:", candidat.getAdresse(), 4);
        
        return panel;
    }
    
    private JPanel panelFormations() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        
        // Toolbar avec boutons Ajouter et Supprimer
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        
        JButton btnAjouter = new JButton("➕ Ajouter");
        btnAjouter.setBackground(new Color(40, 160, 80));
        btnAjouter.setForeground(Color.WHITE);
        btnAjouter.setFocusPainted(false);
        btnAjouter.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        btnSupprimerFormation = new JButton("🗑 Supprimer");
        btnSupprimerFormation.setBackground(new Color(190, 40, 40));
        btnSupprimerFormation.setForeground(Color.WHITE);
        btnSupprimerFormation.setFocusPainted(false);
        btnSupprimerFormation.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnSupprimerFormation.setEnabled(false);
        
        btnAjouter.addActionListener(e -> ajouterFormation());
        btnSupprimerFormation.addActionListener(e -> supprimerFormation());
        
        toolbar.add(btnAjouter);
        toolbar.add(btnSupprimerFormation);
        
        // Tableau
        String[] cols = {"ID", "Diplôme", "Établissement", "Début", "Fin", "Description"};
        formationModel = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        formationTable = new JTable(formationModel);
        formationTable.setRowHeight(30);
        formationTable.getColumnModel().getColumn(0).setMaxWidth(0);
        formationTable.getColumnModel().getColumn(0).setMinWidth(0);
        formationTable.getColumnModel().getColumn(5).setPreferredWidth(200);
        
        // Sélection pour activer/désactiver le bouton supprimer
        formationTable.getSelectionModel().addListSelectionListener(e -> {
            btnSupprimerFormation.setEnabled(formationTable.getSelectedRow() >= 0);
        });
        
        // Charger les données
        for (Formation f : candidat.getFormations()) {
            formationModel.addRow(new Object[]{
                f.getId(), f.getDiplome(), f.getEtablissement(), 
                f.getAnneeDebut(), f.getAnneeFin(), f.getDescription()
            });
        }
        
        panel.add(toolbar, BorderLayout.NORTH);
        panel.add(new JScrollPane(formationTable), BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel panelExperiences() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        
        // Toolbar avec boutons Ajouter et Supprimer
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        
        JButton btnAjouter = new JButton("➕ Ajouter");
        btnAjouter.setBackground(new Color(40, 160, 80));
        btnAjouter.setForeground(Color.WHITE);
        btnAjouter.setFocusPainted(false);
        btnAjouter.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        btnSupprimerExperience = new JButton("🗑 Supprimer");
        btnSupprimerExperience.setBackground(new Color(190, 40, 40));
        btnSupprimerExperience.setForeground(Color.WHITE);
        btnSupprimerExperience.setFocusPainted(false);
        btnSupprimerExperience.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnSupprimerExperience.setEnabled(false);
        
        btnAjouter.addActionListener(e -> ajouterExperience());
        btnSupprimerExperience.addActionListener(e -> supprimerExperience());
        
        toolbar.add(btnAjouter);
        toolbar.add(btnSupprimerExperience);
        
        // Tableau
        String[] cols = {"ID", "Poste", "Entreprise", "Date début", "Date fin", "Description"};
        experienceModel = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        experienceTable = new JTable(experienceModel);
        experienceTable.setRowHeight(30);
        experienceTable.getColumnModel().getColumn(0).setMaxWidth(0);
        experienceTable.getColumnModel().getColumn(0).setMinWidth(0);
        experienceTable.getColumnModel().getColumn(5).setPreferredWidth(200);
        
        // Sélection pour activer/désactiver le bouton supprimer
        experienceTable.getSelectionModel().addListSelectionListener(e -> {
            btnSupprimerExperience.setEnabled(experienceTable.getSelectedRow() >= 0);
        });
        
        // Charger les données
        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd");
        for (Experience e : candidat.getExperiences()) {
            String dateDebut = e.getDateDebut() != null ? sdf.format(e.getDateDebut()) : "";
            String dateFin = e.getDateFin() != null ? sdf.format(e.getDateFin()) : "";
            experienceModel.addRow(new Object[]{
                e.getId(), e.getPoste(), e.getEntreprise(), 
                dateDebut, dateFin, e.getDescription()
            });
        }
        
        panel.add(toolbar, BorderLayout.NORTH);
        panel.add(new JScrollPane(experienceTable), BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel panelCompetences() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        
        // Toolbar avec boutons Ajouter et Supprimer
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        
        JButton btnAjouter = new JButton("➕ Ajouter");
        btnAjouter.setBackground(new Color(40, 160, 80));
        btnAjouter.setForeground(Color.WHITE);
        btnAjouter.setFocusPainted(false);
        btnAjouter.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        btnSupprimerCompetence = new JButton("🗑 Supprimer");
        btnSupprimerCompetence.setBackground(new Color(190, 40, 40));
        btnSupprimerCompetence.setForeground(Color.WHITE);
        btnSupprimerCompetence.setFocusPainted(false);
        btnSupprimerCompetence.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnSupprimerCompetence.setEnabled(false);
        
        btnAjouter.addActionListener(e -> ajouterCompetence());
        btnSupprimerCompetence.addActionListener(e -> supprimerCompetence());
        
        toolbar.add(btnAjouter);
        toolbar.add(btnSupprimerCompetence);
        
        // Tableau
        String[] cols = {"ID", "Compétence", "Niveau", "Catégorie"};
        competenceModel = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        competenceTable = new JTable(competenceModel);
        competenceTable.setRowHeight(30);
        competenceTable.getColumnModel().getColumn(0).setMaxWidth(0);
        competenceTable.getColumnModel().getColumn(0).setMinWidth(0);
        
        // Sélection pour activer/désactiver le bouton supprimer
        competenceTable.getSelectionModel().addListSelectionListener(e -> {
            btnSupprimerCompetence.setEnabled(competenceTable.getSelectedRow() >= 0);
        });
        
        // Charger les données
        for (Competence c : candidat.getCompetences()) {
            competenceModel.addRow(new Object[]{c.getId(), c.getLibelle(), c.getNiveau(), c.getCategorie()});
        }
        
        panel.add(toolbar, BorderLayout.NORTH);
        panel.add(new JScrollPane(competenceTable), BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel panelLangues() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        
        // Toolbar avec boutons Ajouter et Supprimer
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        
        JButton btnAjouter = new JButton("➕ Ajouter");
        btnAjouter.setBackground(new Color(40, 160, 80));
        btnAjouter.setForeground(Color.WHITE);
        btnAjouter.setFocusPainted(false);
        btnAjouter.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        btnSupprimerLangue = new JButton("🗑 Supprimer");
        btnSupprimerLangue.setBackground(new Color(190, 40, 40));
        btnSupprimerLangue.setForeground(Color.WHITE);
        btnSupprimerLangue.setFocusPainted(false);
        btnSupprimerLangue.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnSupprimerLangue.setEnabled(false);
        
        btnAjouter.addActionListener(e -> ajouterLangue());
        btnSupprimerLangue.addActionListener(e -> supprimerLangue());
        
        toolbar.add(btnAjouter);
        toolbar.add(btnSupprimerLangue);
        
        // Tableau
        String[] cols = {"ID", "Langue", "Niveau"};
        langueModel = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        langueTable = new JTable(langueModel);
        langueTable.setRowHeight(30);
        langueTable.getColumnModel().getColumn(0).setMaxWidth(0);
        langueTable.getColumnModel().getColumn(0).setMinWidth(0);
        
        // Sélection pour activer/désactiver le bouton supprimer
        langueTable.getSelectionModel().addListSelectionListener(e -> {
            btnSupprimerLangue.setEnabled(langueTable.getSelectedRow() >= 0);
        });
        
        // Charger les données
        for (Langue l : candidat.getLangues()) {
            langueModel.addRow(new Object[]{l.getId(), l.getNom(), l.getNiveau()});
        }
        
        panel.add(toolbar, BorderLayout.NORTH);
        panel.add(new JScrollPane(langueTable), BorderLayout.CENTER);
        
        return panel;
    }
    
    private void ajouterLigne(JPanel panel, GridBagConstraints gbc, String label, String valeur, int ligne) {
        gbc.gridx = 0;
        gbc.gridy = ligne;
        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Arial", Font.BOLD, 12));
        panel.add(lbl, gbc);
        
        gbc.gridx = 1;
        JLabel valLabel = new JLabel(valeur != null ? valeur : "-");
        valLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        panel.add(valLabel, gbc);
    }
    
    private void ajouterFormation() {
        FormationDialog dialog = new FormationDialog((JFrame) getParent(), service, candidat.getId());
        if (dialog.isConfirmed()) {
            refreshData();
        }
    }
    
    private void supprimerFormation() {
        int row = formationTable.getSelectedRow();
        if (row < 0) return;
        
        int id = (int) formationModel.getValueAt(row, 0);
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Supprimer cette formation ?", "Confirmation", 
            JOptionPane.YES_NO_OPTION);
            
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                service.deleteFormation(id);
                refreshData();
                JOptionPane.showMessageDialog(this, "Formation supprimée avec succès !");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Erreur: " + e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void ajouterExperience() {
        ExperienceDialog dialog = new ExperienceDialog((JFrame) getParent(), service, candidat.getId());
        if (dialog.isConfirmed()) {
            refreshData();
        }
    }
    
    private void supprimerExperience() {
        int row = experienceTable.getSelectedRow();
        if (row < 0) return;
        
        int id = (int) experienceModel.getValueAt(row, 0);
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Supprimer cette expérience ?", "Confirmation", 
            JOptionPane.YES_NO_OPTION);
            
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                service.deleteExperience(id);
                refreshData();
                JOptionPane.showMessageDialog(this, "Expérience supprimée avec succès !");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Erreur: " + e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void ajouterCompetence() {
        CompetenceDialog dialog = new CompetenceDialog((JFrame) getParent(), service, candidat.getId());
        if (dialog.isConfirmed()) {
            refreshData();
        }
    }
    
    private void supprimerCompetence() {
        int row = competenceTable.getSelectedRow();
        if (row < 0) return;
        
        int id = (int) competenceModel.getValueAt(row, 0);
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Supprimer cette compétence ?", "Confirmation", 
            JOptionPane.YES_NO_OPTION);
            
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                service.deleteCompetence(id);
                refreshData();
                JOptionPane.showMessageDialog(this, "Compétence supprimée avec succès !");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Erreur: " + e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void ajouterLangue() {
        LangueDialog dialog = new LangueDialog((JFrame) getParent(), service, candidat.getId());
        if (dialog.isConfirmed()) {
            refreshData();
        }
    }
    
    private void supprimerLangue() {
        int row = langueTable.getSelectedRow();
        if (row < 0) return;
        
        int id = (int) langueModel.getValueAt(row, 0);
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Supprimer cette langue ?", "Confirmation", 
            JOptionPane.YES_NO_OPTION);
            
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                service.deleteLangue(id);
                refreshData();
                JOptionPane.showMessageDialog(this, "Langue supprimée avec succès !");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Erreur: " + e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void refreshData() {
        try {
            // Recharger le candidat complet
            candidat = service.getCandidatComplet(candidat.getId());
            
            // Rafraîchir les tableaux
            refreshFormationTable();
            refreshExperienceTable();
            refreshCompetenceTable();
            refreshLangueTable();
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erreur lors du rafraîchissement: " + e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void refreshFormationTable() {
        formationModel.setRowCount(0);
        for (Formation f : candidat.getFormations()) {
            formationModel.addRow(new Object[]{
                f.getId(), f.getDiplome(), f.getEtablissement(), 
                f.getAnneeDebut(), f.getAnneeFin(), f.getDescription()
            });
        }
        btnSupprimerFormation.setEnabled(false);
    }
    
    private void refreshExperienceTable() {
        experienceModel.setRowCount(0);
        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd");
        for (Experience e : candidat.getExperiences()) {
            String dateDebut = e.getDateDebut() != null ? sdf.format(e.getDateDebut()) : "";
            String dateFin = e.getDateFin() != null ? sdf.format(e.getDateFin()) : "";
            experienceModel.addRow(new Object[]{
                e.getId(), e.getPoste(), e.getEntreprise(), 
                dateDebut, dateFin, e.getDescription()
            });
        }
        btnSupprimerExperience.setEnabled(false);
    }
    
    private void refreshCompetenceTable() {
        competenceModel.setRowCount(0);
        for (Competence c : candidat.getCompetences()) {
            competenceModel.addRow(new Object[]{c.getId(), c.getLibelle(), c.getNiveau(), c.getCategorie()});
        }
        btnSupprimerCompetence.setEnabled(false);
    }
    
    private void refreshLangueTable() {
        langueModel.setRowCount(0);
        for (Langue l : candidat.getLangues()) {
            langueModel.addRow(new Object[]{l.getId(), l.getNom(), l.getNiveau()});
        }
        btnSupprimerLangue.setEnabled(false);
    }
}