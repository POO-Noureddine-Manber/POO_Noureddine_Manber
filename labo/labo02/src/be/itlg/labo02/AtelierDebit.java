package be.itlg.labo02;
import java.util.Scanner;

public class AtelierDebit {
    public static void main(String[] args) {
        Scanner lecteur = new Scanner(System.in);

        System.out.print("Introduisez le nombre de Pièces : ");
        int pieces = lecteur.nextInt();

        System.out.print("Introduisez la Durée en (min) : ");
        int minutes = lecteur.nextInt();

        if (minutes == 0) {
            System.out.println("Erreur : la durée ne peut pas être 0.");
        } else {
            double nbrPiecParHeure = (double) pieces / minutes * 60;
            int caissesPleines = pieces / 24;
            int piecesRestantes = pieces % 24;

            System.out.printf("Cadence : %.1f pièces/h%n", nbrPiecParHeure);
            System.out.printf("%d caisses pleines, %d pièces restantes%n", caissesPleines, piecesRestantes);
        }

        lecteur.close();
    }
}