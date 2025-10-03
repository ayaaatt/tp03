package com.example.tp1;

public class etudiant {
    private static int compteur = 0;
    private final int id;
    private String nom;
    private String prenom;
    private filliere filliere;

    public etudiant(String nom, String prenom) {
        this.id = ++compteur;
        this.nom = nom;
        this.prenom = prenom;
    }

    public void setFilliere(filliere f) {
        this.filliere = f;
    }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public filliere getFilliere() { return filliere; }

    @Override
    public String toString() {
        String fil = (filliere != null) ? filliere.getNom() : "Aucune";
        return "etudiant[id=" + id +
               ", nom=" + nom +
               ", prenom=" + prenom +
               ", filliere=" + fil +
               "]";
    }
}
