package village.buildings;

import village.characters.Character;
import village.characters.humanoids.Elf;

/**
 * Définit la classe Workshop, qui représente un atelier du village.
 *
 * @author Nicolas & Aurèle
 */
public class Workshop extends Building {

    /**
     * Constructeur de la classe Workshop.
     *
     * @param name nom de l'atelier
     * @param area superficie de l'atelier
     * @param maxCapacity capacité maximale de l'atelier
     */
    public Workshop(String name, double area, int maxCapacity) {
        super(name, area, maxCapacity, false);
    }

    /**
     * Indique si l'atelier peut accueillir un personnage.
     *
     * @param c le personnage à vérifier
     * @return true si le personnage est un lutin, false sinon
     */
    @Override
    public boolean canHost(Character c) {
        return c instanceof Elf;
    }
}
