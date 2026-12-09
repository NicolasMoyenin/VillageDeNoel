package village.buildings;

import village.characters.Character;
import village.characters.creatures.NorthSpirit;
import village.characters.humanoids.ChristmasFairy;

/**
 * Définit la classe MagicSchool, qui représente l'école de magie du village.
 *
 * @author Nicolas & Aurèle
 */
public class MagicSchool extends Building {

    /**
     * Constructeur de la classe MagicSchool.
     *
     * @param name nom de l'école de magie
     * @param area superficie de l'école de magie
     * @param maxCapacity capacité maximale de l'école de magie
     */
    public MagicSchool(String name, double area, int maxCapacity) {
        super(name, area, maxCapacity, false);
    }

    /**
     * Indique si l'école de magie peut accueillir un personnage.
     *
     * @param c le personnage à vérifier
     * @return true si le personnage est une fée de Noël ou un esprit du Nord, false sinon
     */
    @Override
    public boolean canHost(Character c) {
        return c instanceof ChristmasFairy || c instanceof NorthSpirit;
    }
}
