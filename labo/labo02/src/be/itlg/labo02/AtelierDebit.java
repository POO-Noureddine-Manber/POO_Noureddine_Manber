package be.itlg.labo02;
import java.util.Scanner;

public class AtelierDebit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduisez le nombre de Pièces : ");
        int pieces = sc.nextInt();

        System.out.print("Introduisez la Durée en (min) : ");
        int minutes = sc.nextInt();

        if (minutes == 0) {
            System.out.println("Erreur : la durée ne peut pas être 0.");
        } else {
     //       double nbrPiecParHeure = (double) pieces / minutes * 60;
            double nbrPiecParHeure = ((double) pieces / minutes) * 60;
            int caissesPleines = pieces / 24;  //18 On prend 18
            int piecesRestantes = pieces % 24; // Le reste de (pieces / 24) = 23

            System.out.printf("Cadence : %.1f pièces/h%n", nbrPiecParHeure);
            System.out.printf("%d caisses pleines, %d pièces restantes%n", caissesPleines, piecesRestantes);
        }

        sc.close();
    }
}