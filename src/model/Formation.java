package model;

public class Formation {
    private int id;
    private int candidatId;
    private String diplome;
    private String etablissement;
    private int anneeDebut;
    private int anneeFin;
    private String description;
    
    public Formation() {}
    
    // Getters et Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public int getCandidatId() { return candidatId; }
    public void setCandidatId(int candidatId) { this.candidatId = candidatId; }
    
    public String getDiplome() { return diplome; }
    public void setDiplome(String diplome) { this.diplome = diplome; }
    
    public String getEtablissement() { return etablissement; }
    public void setEtablissement(String etablissement) { this.etablissement = etablissement; }
    
    public int getAnneeDebut() { return anneeDebut; }
    public void setAnneeDebut(int anneeDebut) { this.anneeDebut = anneeDebut; }
    
    public int getAnneeFin() { return anneeFin; }
    public void setAnneeFin(int anneeFin) { this.anneeFin = anneeFin; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}