package com.example.tp;

public class main {
    public static void main(String[] args) {
        Etudiant e1 = new Etudiant("Dupont", "Alice");
        Etudiant e2 = new Etudiant("Martin", "Bob");

        e1.ajouterNote(14.5);
        e1.ajouterNote(12.0);
        e1.ajouterNote(16.0);

        e2.ajouterNote(10.0);
        e2.ajouterNote(13.5);

    
        e1.afficherNotes();
        System.out.println(e1);

        e2.afficherNotes();
        System.out.println(e2);

       
        for (int i = 0; i < 10; i++) {
            e1.ajouterNote(10 + i);
        }
        e1.afficherNotes();
        System.out.println("Nouvelle moyenne après ajout de 10 notes : " + e1.calculerMoyenne());
    }
}
