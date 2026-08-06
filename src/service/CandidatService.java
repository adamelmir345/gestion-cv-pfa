package service;

import dao.CandidatDAO;
import model.*;

import java.sql.SQLException;
import java.util.List;

public class CandidatService {
    private CandidatDAO dao;
    
    public CandidatService() {
        this.dao = new CandidatDAO();
    }
    
    // ========== CANDIDAT ==========
    
    public void saveCandidat(Candidat candidat) throws SQLException {
        if (candidat.getId() == 0) {
            dao.create(candidat);
        } else {
            dao.update(candidat);
        }
    }
    
    public Candidat getCandidat(int id) throws SQLException {
        return dao.findById(id);
    }
    
    public Candidat getCandidatComplet(int id) throws SQLException {
        Candidat c = dao.findById(id);
        if (c != null) {
            c.setFormations(dao.getFormationsByCandidat(id));
            c.setExperiences(dao.getExperiencesByCandidat(id));
            c.setCompetences(dao.getCompetencesByCandidat(id));
            c.setLangues(dao.getLanguesByCandidat(id));
        }
        return c;
    }
    
    public List<Candidat> getAllCandidats() throws SQLException {
        return dao.findAll();
    }
    
    public void deleteCandidat(int id) throws SQLException {
        dao.delete(id);
    }
    
    // ========== FORMATION ==========
    
    public void addFormation(Formation formation) throws SQLException {
        dao.addFormation(formation);
    }
    
    public void deleteFormation(int id) throws SQLException {
        dao.deleteFormation(id);
    }
    
    // ========== EXPERIENCE ==========
    
    public void addExperience(Experience experience) throws SQLException {
        dao.addExperience(experience);
    }
    
    public void deleteExperience(int id) throws SQLException {
        dao.deleteExperience(id);
    }
    
    // ========== COMPETENCE ==========
    
    public void addCompetence(Competence competence) throws SQLException {
        dao.addCompetence(competence);
    }
    
    public void deleteCompetence(int id) throws SQLException {
        dao.deleteCompetence(id);
    }
    
    // ========== LANGUE ==========
    
    public void addLangue(Langue langue) throws SQLException {
        dao.addLangue(langue);
    }
    
    public void deleteLangue(int id) throws SQLException {
        dao.deleteLangue(id);
    }
}