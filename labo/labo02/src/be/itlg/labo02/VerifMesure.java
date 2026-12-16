/*package be.itlg.labo02;
import java.util.Scanner;

public class VerifMesure {
    public static void main(String[] args) {
        final double COTE_CIBLE = 50.0;
        final double MARGE_MAX = 0.05;  //La tolérance de +-0,05 autour de 50,00 donne
                                        //un intervalle valide entre 49,95 mm et 50,05 mm
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduisez la Cote mesurée : ");
        double coteLue = sc.nextDouble();

        double ecart = coteLue - COTE_CIBLE;

        if (ecart >= -MARGE_MAX && ecart <= MARGE_MAX) {
            System.out.printf("CONFORME (écart : %+.2f mm)%n", ecart);
        } else if (ecart < -MARGE_MAX) {
            System.out.printf("TROP COURT (écart : %+.2f mm)%n", ecart); //+ : Pour afficher le signe - ou +.
        } else {
            System.out.printf("TROP LONG (écart : %+.2f mm)%n", ecart);
        }

        sc.close();
    }
}
*/
package be.itlg.labo02;

import java.util.Scanner;

public class VerifMesure {
    public static void main(String[] args) {
        Scanner lecteur = new Scanner(System.in);
        int choix;

        do {
            System.out.println("\n=== Atelier ===");
            System.out.println("1. Conversion bar -> psi");
            System.out.println("2. Cadence horaire");
            System.out.println("0. Quitter");
            System.out.print("Choix : ");
            choix = lecteur.nextInt();

            switch (choix) {
                case 1 -> {
                    System.out.print("Pression (bar) : ");
                    double bar = lecteur.nextDouble();
                    System.out.printf("%.2f bar = %.2f psi%n", bar, bar * 14.5037738);
                }
                case 2 -> {
                    System.out.print("Pièces : ");
                    int pieces = lecteur.nextInt();
                    System.out.print("Durée (min) : ");
                    int minutes = lecteur.nextInt();
                    if (minutes == 0) {
                        System.out.println("Erreur : la durée ne peut pas être 0.");
                    } else {
                        System.out.printf("Cadence : %.1f pièces/h%n", (double) pieces / minutes * 60);
                    }
                }
                case 0 -> System.out.println("Au revoir.");
                default -> System.out.println("Choix invalide.");
            }
        } while (choix != 0);

        lecteur.close();
    }
}

