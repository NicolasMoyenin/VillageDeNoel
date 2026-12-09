package village.model;

import java.util.ArrayList;
import java.util.List;
import village.characters.Character;


/**
 * Définit la classe CharacterSorter, qui tri les personnages en fonction de leur magie.
 *
 * @author Nicolas & Aurèle
 */

public class CharacterSorter {


    /**
     * Méthode qui tri en fonction de la magie des personnages dans l'ordre décroissant.
     *
     * @param characters liste des personnages du village
     */
    public static List<Character> getSortedByMagicDesc(List<Character> characters) {
        if (characters == null) {
            return new ArrayList<>();
        }


        List<Character> sorted = new ArrayList<>(characters);

        for (int i = 0; i < sorted.size() - 1; i++) {
            for (int j = 0; j < sorted.size() - 1 - i; j++) {
                Character c1 = sorted.get(j);
                Character c2 = sorted.get(j + 1);


                if(c1.getChristmasMagic() < c2.getChristmasMagic()) {
                    sorted.set(j, c2);
                    sorted.set(j + 1, c1);
                }
            }
        }

        return sorted;
    }
}