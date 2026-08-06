package presentation;

import model.Candidat;
import service.CandidatService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class CandidatListView extends JPanel {
    private CandidatService service;
    private MainFrame parent;
    private JTable table;
    private DefaultTableModel model;
    
    public CandidatListView(CandidatService service, MainFrame parent) {
        this.service = service;
        this.parent = parent;
        initUI();
        loadData();
    }
    
    private void initUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Titre
        JLabel title = new JLabel("Liste des Candidats", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        add(title, BorderLayout.NORTH);
        
        // Tableau
        String[] columns = {"ID", "Nom", "Prénom", "Email", "Téléphone"};
        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        table = new JTable(model);
        table.setRowHeight(30);
        table.getSelectionModel().setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);
        
        // Boutons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        
        JButton btnAjouter = new JButton("➕ Nouveau Candidat");
        JButton btnModifier = new JButton("✏ Modifier");
        JButton btnSupprimer = new JButton("🗑 Supprimer");
        JButton btnVoirCV = new JButton("📄 Voir CV Complet");
        JButton btnActualiser = new JButton("🔄 Actualiser");
        
        btnAjouter.addActionListener(e -> ajouterCandidat());
        btnModifier.addActionListener(e -> modifierCandidat());
        btnSupprimer.addActionListener(e -> supprimerCandidat());
        btnVoirCV.addActionListener(e -> voirCV());
        btnActualiser.addActionListener(e -> loadData());
        
        buttonPanel.add(btnAjouter);
        buttonPanel.add(btnModifier);
        buttonPanel.add(btnSupprimer);
        buttonPanel.add(btnVoirCV);
        buttonPanel.add(btnActualiser);
        
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    private void loadData() {
        model.setRowCount(0);
        try {
            List<Candidat> candidats = service.getAllCandidats();
            for (Candidat c : candidats) {
                model.addRow(new Object[]{
                    c.getId(), c.getNom(), c.getPrenom(), c.getEmail(), c.getTelephone()
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erreur: " + e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void ajouterCandidat() {
        parent.afficherVue("form");
    }
    
    private void modifierCandidat() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Sélectionnez un candidat", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        try {
            int id = (int) model.getValueAt(row, 0);
            Candidat c = service.getCandidat(id);
            parent.afficherVue("form", c);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erreur: " + e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void supprimerCandidat() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Sélectionnez un candidat", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, "Voulez-vous vraiment supprimer ce candidat ?", "Confirmation", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                int id = (int) model.getValueAt(row, 0);
                service.deleteCandidat(id);
                loadData();
                JOptionPane.showMessageDialog(this, "Candidat supprimé avec succès !");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Erreur: " + e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void voirCV() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Sélectionnez un candidat", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        try {
            int id = (int) model.getValueAt(row, 0);
            Candidat c = service.getCandidatComplet(id);
            new CandidatDetailDialog(parent, service, c);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erreur: " + e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
}