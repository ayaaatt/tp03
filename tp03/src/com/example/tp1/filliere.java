package com.example.tp1;

public class filliere {
    private static int compteur = 0;
    private final int id;
    private String nom;
    private etudiant[] etudiants;
    private int nbEtudiants;

    public filliere(String nom) {
        this.id = ++compteur;
        this.nom = nom;
        this.etudiants = new etudiant[5];
        this.nbEtudiants = 0;
    }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public int getNbEtudiants() { return nbEtudiants; }

    public void ajouterEtudiant(etudiant e) {
        if (nbEtudiants == etudiants.length) {
            etudiant[] tmp = new etudiant[etudiants.length * 2];
            System.arraycopy(etudiants, 0, tmp, 0, etudiants.length);
            etudiants = tmp;
        }
        etudiants[nbEtudiants++] = e;
        e.setFilliere(this);
    }

    public void afficherEtudiants() {
        System.out.println("Filliere " + nom + " (id=" + id + ") → " + nbEtudiants + " etudiants :");
        for (int i = 0; i < nbEtudiants; i++) {
            System.out.println("  • " +
                etudiants[i].getNom() + " " +
                etudiants[i].getPrenom() +
                " (id=" + etudiants[i].getId() + ")"
            );
        }
    }

    @Override
    public String toString() {
        return "filliere[id=" + id +
               ", nom=" + nom +
               ", nbEtudiants=" + nbEtudiants +
               "]";
    }
}
