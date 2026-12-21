/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package github;


/**
 * Programme principal du projet.
 * @author Max
 */
public class GitHub {

    public static void main(String[] args) {
        Joueur j1 = new Joueur("Alice");
        Joueur j2 = new Joueur("Bob");

        // Trois manches : chaque joueur gagne des points
        j1.ajouterPoints(10);
        j2.ajouterPoints(5);
        j1.ajouterPoints(3);
        j2.ajouterPoints(12);
        j1.ajouterPoints(4);
        j2.ajouterPoints(6);

        System.out.println("=== Scores finaux ===");
        j1.afficher();
        j2.afficher();

        if (j1.getScore() > j2.getScore()) {
            System.out.println("Vainqueur : " + j1.getNom());
        } else if (j2.getScore() > j1.getScore()) {
            System.out.println("Vainqueur : " + j2.getNom());
        } else {
            System.out.println("Égalité !");
        }
    }
}
