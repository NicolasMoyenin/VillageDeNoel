package village.buildings;

import village.interfaces.Entertainable;
import village.characters.Character;

/**
 * Définit la classe Playground, qui représente une aire de jeu du village.
 *
 * @author Nicolas & Aurèle
 */
public class Playground extends Building {

    /**
     * Constructeur de la classe Playground.
     *
     * @param name nom de l'aire de jeu
     * @param area superficie de l'aire de jeu
     * @param maxCapacity capacité maximale de l'aire de jeu
     */
    public Playground(String name, double area, int maxCapacity) {
        super(name, area, maxCapacity, true);
    }

    /**
     * Indique si l'aire de jeu peut accueillir un personnage.
     *
     * @param c le personnage à vérifier
     * @return true si le personnage est divertissable, false sinon
     */
    @Override
    public boolean canHost(Character c) {
        return c instanceof Entertainable;
    }
}
