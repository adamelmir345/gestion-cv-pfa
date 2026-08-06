package dao;

import model.Candidat;
import model.Formation;
import model.Experience;
import model.Competence;
import model.Langue;
import utils.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CandidatDAO {
    
    // ========== CANDIDAT ==========
    
    public void create(Candidat candidat) throws SQLException {
        String sql = "INSERT INTO candidat (nom, prenom, email, telephone, date_naissance, adresse) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, candidat.getNom());
            stmt.setString(2, candidat.getPrenom());
            stmt.setString(3, candidat.getEmail());
            stmt.setString(4, candidat.getTelephone());
            stmt.setDate(5, candidat.getDateNaissance() != null ? new java.sql.Date(candidat.getDateNaissance().getTime()) : null);
            stmt.setString(6, candidat.getAdresse());
            
            stmt.executeUpdate();
            
            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                candidat.setId(rs.getInt(1));
            }
        }
    }
    
    public Candidat findById(int id) throws SQLException {
        String sql = "SELECT * FROM candidat WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return extractCandidat(rs);
            }
        }
        return null;
    }
    
    public List<Candidat> findAll() throws SQLException {
        List<Candidat> candidats = new ArrayList<>();
        String sql = "SELECT * FROM candidat ORDER BY nom, prenom";
        
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                candidats.add(extractCandidat(rs));
            }
        }
        return candidats;
    }
    
    public void update(Candidat candidat) throws SQLException {
        String sql = "UPDATE candidat SET nom=?, prenom=?, email=?, telephone=?, date_naissance=?, adresse=? WHERE id=?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, candidat.getNom());
            stmt.setString(2, candidat.getPrenom());
            stmt.setString(3, candidat.getEmail());
            stmt.setString(4, candidat.getTelephone());
            stmt.setDate(5, candidat.getDateNaissance() != null ? new java.sql.Date(candidat.getDateNaissance().getTime()) : null);
            stmt.setString(6, candidat.getAdresse());
            stmt.setInt(7, candidat.getId());
            
            stmt.executeUpdate();
        }
    }
    
    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM candidat WHERE id=?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
    
    private Candidat extractCandidat(ResultSet rs) throws SQLException {
        Candidat c = new Candidat();
        c.setId(rs.getInt("id"));
        c.setNom(rs.getString("nom"));
        c.setPrenom(rs.getString("prenom"));
        c.setEmail(rs.getString("email"));
        c.setTelephone(rs.getString("telephone"));
        c.setDateNaissance(rs.getDate("date_naissance"));
        c.setAdresse(rs.getString("adresse"));
        return c;
    }
    
    // ========== FORMATION ==========
    
    public List<Formation> getFormationsByCandidat(int candidatId) throws SQLException {
        List<Formation> formations = new ArrayList<>();
        String sql = "SELECT * FROM formation WHERE candidat_id = ? ORDER BY annee_debut DESC";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, candidatId);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Formation f = new Formation();
                f.setId(rs.getInt("id"));
                f.setCandidatId(rs.getInt("candidat_id"));
                f.setDiplome(rs.getString("diplome"));
                f.setEtablissement(rs.getString("etablissement"));
                f.setAnneeDebut(rs.getInt("annee_debut"));
                f.setAnneeFin(rs.getInt("annee_fin"));
                f.setDescription(rs.getString("description"));
                formations.add(f);
            }
        }
        return formations;
    }
    
    public void addFormation(Formation formation) throws SQLException {
        String sql = "INSERT INTO formation (candidat_id, diplome, etablissement, annee_debut, annee_fin, description) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, formation.getCandidatId());
            stmt.setString(2, formation.getDiplome());
            stmt.setString(3, formation.getEtablissement());
            stmt.setInt(4, formation.getAnneeDebut());
            stmt.setInt(5, formation.getAnneeFin());
            stmt.setString(6, formation.getDescription());
            stmt.executeUpdate();
        }
    }
    
    public void deleteFormation(int id) throws SQLException {
        String sql = "DELETE FROM formation WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
    
    // ========== EXPERIENCE ==========
    
    public List<Experience> getExperiencesByCandidat(int candidatId) throws SQLException {
        List<Experience> experiences = new ArrayList<>();
        String sql = "SELECT * FROM experience WHERE candidat_id = ? ORDER BY date_debut DESC";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, candidatId);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Experience e = new Experience();
                e.setId(rs.getInt("id"));
                e.setCandidatId(rs.getInt("candidat_id"));
                e.setPoste(rs.getString("poste"));
                e.setEntreprise(rs.getString("entreprise"));
                e.setDateDebut(rs.getDate("date_debut"));
                e.setDateFin(rs.getDate("date_fin"));
                e.setDescription(rs.getString("description"));
                experiences.add(e);
            }
        }
        return experiences;
    }
    
    public void addExperience(Experience experience) throws SQLException {
        String sql = "INSERT INTO experience (candidat_id, poste, entreprise, date_debut, date_fin, description) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, experience.getCandidatId());
            stmt.setString(2, experience.getPoste());
            stmt.setString(3, experience.getEntreprise());
            stmt.setDate(4, experience.getDateDebut());
            stmt.setDate(5, experience.getDateFin());
            stmt.setString(6, experience.getDescription());
            stmt.executeUpdate();
        }
    }
    
    public void deleteExperience(int id) throws SQLException {
        String sql = "DELETE FROM experience WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
    
    // ========== COMPETENCE ==========
    
    public List<Competence> getCompetencesByCandidat(int candidatId) throws SQLException {
        List<Competence> competences = new ArrayList<>();
        String sql = "SELECT * FROM competence WHERE candidat_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, candidatId);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Competence c = new Competence();
                c.setId(rs.getInt("id"));
                c.setCandidatId(rs.getInt("candidat_id"));
                c.setLibelle(rs.getString("libelle"));
                c.setNiveau(rs.getString("niveau"));
                c.setCategorie(rs.getString("categorie"));
                competences.add(c);
            }
        }
        return competences;
    }
    
    public void addCompetence(Competence competence) throws SQLException {
        String sql = "INSERT INTO competence (candidat_id, libelle, niveau, categorie) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, competence.getCandidatId());
            stmt.setString(2, competence.getLibelle());
            stmt.setString(3, competence.getNiveau());
            stmt.setString(4, competence.getCategorie());
            stmt.executeUpdate();
        }
    }
    
    public void deleteCompetence(int id) throws SQLException {
        String sql = "DELETE FROM competence WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
    
    // ========== LANGUE ==========
    
    public List<Langue> getLanguesByCandidat(int candidatId) throws SQLException {
        List<Langue> langues = new ArrayList<>();
        String sql = "SELECT * FROM langue WHERE candidat_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, candidatId);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Langue l = new Langue();
                l.setId(rs.getInt("id"));
                l.setCandidatId(rs.getInt("candidat_id"));
                l.setNom(rs.getString("nom"));
                l.setNiveau(rs.getString("niveau"));
                langues.add(l);
            }
        }
        return langues;
    }
    
    public void addLangue(Langue langue) throws SQLException {
        String sql = "INSERT INTO langue (candidat_id, nom, niveau) VALUES (?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, langue.getCandidatId());
            stmt.setString(2, langue.getNom());
            stmt.setString(3, langue.getNiveau());
            stmt.executeUpdate();
        }
    }
    
    public void deleteLangue(int id) throws SQLException {
        String sql = "DELETE FROM langue WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}