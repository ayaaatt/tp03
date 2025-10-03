package com.example.tp1;

public class main {
    public static void main(String[] args) {
        filliere info   = new filliere("Informatique");
        filliere genie  = new filliere("Genie Civil");

        etudiant e1 = new etudiant("El Idrissi", "Mohamed");
        etudiant e2 = new etudiant("Bentaleb", "Fatima");
        etudiant e3 = new etudiant("Chouaib",   "Youssef");
        etudiant e4 = new etudiant("Lahlou",    "Salma");
        etudiant e5 = new etudiant("Roussafi",  "Hassan");
        etudiant e6 = new etudiant("Amrani",    "Aïcha");

        info.ajouterEtudiant(e1);
        info.ajouterEtudiant(e2);
        info.ajouterEtudiant(e3);
        info.ajouterEtudiant(e4);
        info.ajouterEtudiant(e5);
        info.ajouterEtudiant(e6);

        genie.ajouterEtudiant(new etudiant("Belkahia", "Khadija"));
        genie.ajouterEtudiant(new etudiant("Laaroussi","Walid"));

        // Affichage
        System.out.println(info);
        info.afficherEtudiants();
        System.out.println();

        System.out.println(genie);
        genie.afficherEtudiants();
        System.out.println();

        System.out.println("Détail de e3 : " + e3);
    }
}
