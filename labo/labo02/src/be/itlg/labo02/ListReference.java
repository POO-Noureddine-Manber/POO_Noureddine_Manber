package be.itlg.labo02;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ListReference {
    public static void main(String[] args) {

        // Initialisation des variables, Scanner pour et de la liste des références
        String ref = null;
        Scanner sc = new Scanner(System.in);
        List<String> listeRef = new ArrayList<>();

        // Demande à l'utilisateur d'introduire les références.
        System.out.println("Encodez les références des pièces OU appuyez sur Entrée pour terminer : ");

        // On boucle tant que l'utilisateur n'entre pas une ligne vide.
        do {
            ref = sc.nextLine();

            // Vérification des doublons : tant que la référence existe déjà on redemande.
            while (listeRef.contains(ref)) {
                System.out.println(ref + " est déjà présente, veuillez en encoder une autre ou appuyer sur Entrée : ");
                ref = sc.nextLine();
            }

            // Ajout de la référence à la liste uniquement si la saisie n'est pas vide pour que a la sortie
            // je n'aurai pas une référence de plus.
            if (!ref.isEmpty()) {
                listeRef.add(ref);
            }

        } while (!ref.isEmpty());

        for (String element : listeRef) {   // Cette boucle n'est pas obligatoire, je l'ai mis pour s'exercer.
            System.out.println("Référence : " + element);
        }

        System.out.println(listeRef.size() + " référence(s) : ");// On affiche le nombre total de références.
        for (int i = 0; i < listeRef.size(); i++) {       // ON affiche les éléments de la liste.
            System.out.println("- " + listeRef.get(i));
        }
        sc.close();  // Fermeture du Scanner.
    }
}