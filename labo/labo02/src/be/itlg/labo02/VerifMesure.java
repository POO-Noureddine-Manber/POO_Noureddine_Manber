package be.itlg.labo02;
import java.util.Scanner;

public class VerifMesure {
    public static void main(String[] args) {
        final double COTE_CIBLE = 50.0;
        final double MARGE_MAX = 0.05;

        Scanner lecteur = new Scanner(System.in);

        System.out.print("Cote mesurée : ");
        double coteLue = lecteur.nextDouble();

        double ecart = coteLue - COTE_CIBLE;

        if (ecart >= -MARGE_MAX && ecart <= MARGE_MAX) {
            System.out.printf("CONFORME (écart : %+.2f mm)%n", ecart);
        } else if (ecart < -MARGE_MAX) {
            System.out.printf("TROP COURT (écart : %+.2f mm)%n", ecart);
        } else {
            System.out.printf("TROP LONG (écart : %+.2f mm)%n", ecart);
        }

        lecteur.close();
    }
}