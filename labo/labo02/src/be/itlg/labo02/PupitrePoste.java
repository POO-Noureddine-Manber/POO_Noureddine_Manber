package be.itlg.labo02;

import java.util.Scanner;

public class PupitrePoste {
    public static void main(String[] args) {
        Scanner lecteur = new Scanner(System.in);
        boolean enMarche = false;
        int choix;

        System.out.println("1. Démarrer  2. Arrêter  3. État  0. Quitter");

        do {
            System.out.print("Choix : ");
            choix = lecteur.nextInt();

            switch (choix) {
                case 1 -> {
                    enMarche = true;
                    System.out.println("Machine démarrée");
                }
                case 2 -> {
                    enMarche = false;
                    System.out.println("Machine arrêtée");
                }
                case 3 -> System.out.println(enMarche ? "Machine en marche" : "Machine à l'arrêt");
                case 0 -> System.out.println("Au revoir");
                default -> System.out.println("Choix invalide");
            }
        } while (choix != 0);

        lecteur.close();
    }
}