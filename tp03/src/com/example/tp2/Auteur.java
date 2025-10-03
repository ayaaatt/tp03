package com.example.tp2;


import java.util.ArrayList;
import java.util.List;


public class Auteur {
private static int compteur = 0; 
private final int id; 
private String nom;
private List<Livre> livres;


public Auteur(String nom) {
this.id = ++compteur; 
this.nom = nom;
this.livres = new ArrayList<>();
}


public int getId() { return id; }
public String getNom() { return nom; }
public List<Livre> getLivres() { return livres; }


public void ajouterLivre(Livre livre) {
if (!livres.contains(livre)) {
livres.add(livre);
}
}


public void supprimerLivre(Livre livre) {
livres.remove(livre);
}


@Override
public String toString() {
return "Auteur[id=" + id +
", nom=" + nom +
", nbLivres=" + livres.size() +
"]";
}
}