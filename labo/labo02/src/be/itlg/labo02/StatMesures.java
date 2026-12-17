package be.itlg.labo02;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class StatMesures {
    public static void main(String[] args) {

        // 1. Initialisation des 8 relevés de température
        double[] temp = {72.1, 75.4, 81.0, 79.8, 91.2, 88.5, 76.0, 74.3};

        // Création d'une Liste pour stocker les températures dépassant le seuil critique de 85 °C
        List<Double> alerteTemp = new ArrayList<>();

        // 2. Déclaration des variables
        // Initialisation de min et max avec la première valeur du tableau pour se référer.
        double max = temp[0];
        double min = temp[0];
        double som = 0.0;
        double moy = 0.0;

        // 3. Parcourons le tableau pour trouver le min, le max, la somme et les températures critiques.
        for (double c : temp) {
            // Recherche de nouvelles valeurs du minimum et maximum.
            if (c < min) {
                min = c;
            } else if (c > max) {
                max = c;
            }

            // On cumule les températures
            som = som + c;

            // Vérification s'il ya une température qui est strictement supérieure à 85 °C)
            if (c > 85.0) {
                alerteTemp.add(c); // S'il en a une, on l'ajoute à la liste des températures critiques.
            }
        }

        // 4. Calcul de la moyenne des températures
        moy = som / temp.length; //J'ai mis length au lieu de 8 pour que je puisse utiliser le
                                 //le programme de manière général pas uniquement pour 8 températures.

        // 5. Affichage des Résultats avec 1 décimale pour les temp et 2 décimales pour la moyenne.
        System.out.printf("Min : %.1f  Max : %.1f  Moyenne : %.2f\n", min, max, moy);
        System.out.println(alerteTemp.size() + " mesure(s) au-dessus de 85 °C : " + alerteTemp);

        Arrays.sort(temp); // Tri du tableau par ordre croissant
        System.out.println(Arrays.toString(temp)); // affichage complet du tableau déja trié.
    }
}
