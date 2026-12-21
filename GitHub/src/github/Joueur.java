/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package github;

/**
 * Représente un joueur.
 * @author Max
 */
public class Joueur {
    private String nom;
    private int score;

    public Joueur(String nom) {
        this.nom = nom;
        this.score = 0;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getScore() {
        return score;
    }

    /** Ajoute des points au score du joueur. */
    public void ajouterPoints(int points) {
        this.score += points;
    }

    /** Affiche le nom et le score du joueur. */
    public void afficher() {
        System.out.println(nom + " : " + score + " point(s)");
    }
}



