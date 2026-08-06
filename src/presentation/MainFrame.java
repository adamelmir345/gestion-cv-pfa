package presentation;

import service.CandidatService;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private CandidatService service;
    private CardLayout cardLayout;
    private JPanel mainPanel;
    
    public MainFrame() {
        service = new CandidatService();
        initUI();
    }
    
    private void initUI() {
        setTitle("Gestion des CVs");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        
        // Ajouter les vues
        mainPanel.add(new CandidatListView(service, this), "list");
        mainPanel.add(new CandidatFormView(service, this, null), "form");
        
        add(mainPanel);
        
        setVisible(true);
    }
    
    public void afficherVue(String vueName) {
        cardLayout.show(mainPanel, vueName);
    }
    
    public void afficherVue(String vueName, Object data) {
        if (vueName.equals("form") && data != null) {
            mainPanel.add(new CandidatFormView(service, this, (model.Candidat) data), "form");
        }
        cardLayout.show(mainPanel, vueName);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainFrame());
    }
}