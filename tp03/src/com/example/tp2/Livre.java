package com.example.tp2;


public class Livre {
private static int compteur = 0;
private final int id;
private String titre;
private Auteur auteur;


public Livre(String titre, Auteur auteur) {
this.id = ++compteur;
this.titre = titre;
setAuteur(auteur); // lie le livre à l'auteur (gère la bidirectionnalité)
}


public int getId() { return id; }
public String getTitre() { return titre; }
public Auteur getAuteur() { return auteur; }


public void setAuteur(Auteur auteur) {
if (this.auteur != null) {
this.auteur.supprimerLivre(this);
}
this.auteur = auteur;
if (auteur != null) {
auteur.ajouterLivre(this);
}
}


@Override
public String toString() {
return "Livre[id=" + id +
", titre=" + titre +
", auteur=" + (auteur != null ? auteur.getNom() : "Aucun") +
"]";
}
}