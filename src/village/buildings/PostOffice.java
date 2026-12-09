package village.buildings;

import village.characters.Character;
import village.characters.humanoids.PostalElf;

/**
 * Définit la classe PostOffice, qui représente le bureau de poste du village.
 *
 * @author Nicolas & Aurèle
 */
public class PostOffice extends Building {

    /**
     * Constructeur de la classe PostOffice.
     *
     * @param name nom du bureau de poste
     * @param area superficie du bureau de poste
     * @param maxCapacity capacité maximale du bureau de poste
     */
    public PostOffice(String name, double area, int maxCapacity) {
        super(name, area, maxCapacity, false);
    }

    /**
     * Indique si le bureau de poste peut accueillir un personnage.
     *
     * @param c le personnage à vérifier
     * @return true si le personnage est un lutin facteur, false sinon
     */
    @Override
    public boolean canHost(Character c) {
        return c instanceof PostalElf;
    }
}
