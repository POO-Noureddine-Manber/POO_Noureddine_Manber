package be.itlg.labo02;

import java.util.ArrayList;
import java.util.List;

public class RechercheRef {

    public static void main(String[] args) {
        // On Crée une liste avec 6 références
        List<String> stock = new ArrayList<>();
        stock.add("PIECE-M1");
        stock.add("PIECE-M2");
        stock.add("PIECE3-M6");
        stock.add("PIECE-M4");
        stock.add("PIECE-M5");
        stock.add("PIECE1-M6");
        stock.add("PIECE2-M6");

        // On Teste la méthode "indexDe"
        int pos1 = indexDe(stock, "PIECE3-M6");
        System.out.println("Position de PIECE3-M6 : " + pos1); // 2

        int pos2 = indexDe(stock, "PIECE3-INCONNU");
        System.out.println("Position de PIECE3-INCONNU    : " + pos2); // -1

        // On Teste la méthode "contenant"
        List<String> trouvees = contenant(stock, "m6");
        System.out.println("Pièces contenant 'm6' : " + trouvees);
    }

    // Déclaration de la fonction (méthode) "indexDe"
    static int indexDe(List<String> refs, String ref) {
        for (int i = 0; i < refs.size(); i++) {
            if (refs.get(i).equals(ref)) {
                return i; // renvoie la position de la pièce
            }
        }
        return -1; // Si elle ne trouve pas la pièce, elle renvoie "-1"
    }

    // Déclaration de la fonction (méthode) "contenant"
    static List<String> contenant(List<String> refs, String morceau) {
        List<String> resultat = new ArrayList<>();
        for (String element : refs) {
            if (element.toLowerCase().contains(morceau.toLowerCase())) {
                resultat.add(element);
            }
        }
        return resultat;
    }
}
