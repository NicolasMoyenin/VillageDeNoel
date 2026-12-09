package village.buildings;

import village.characters.Creature;
import village.characters.Character;
import village.lycanthropes.Colony;

/**
 * Définit la classe Enclosure, qui représente un enclos du village.
 *
 * @author Nicolas & Aurèle
 */
public class Enclosure extends Building {

    private Colony colony;
    /**
     * Constructeur de la classe Enclosure.
     *
     * @param name nom de l'enclos
     * @param area superficie de l'enclos
     * @param maxCapacity capacité maximale de l'enclos
     */
    public Enclosure(String name, double area, int maxCapacity) {
        super(name, area, maxCapacity, true); //batiment ouvert
        this.colony = new Colony();
    }

    /**
     * Indique si l'enclos peut accueillir un personnage.
     *
     * @param c le personnage à vérifier
     * @return true si le personnage est une créature, false sinon
     */
    @Override
    public boolean canHost(Character c) {
        return c instanceof Creature;
    }

    /**
     * Retourne la colonie associée à l'enclos.
     *
     * @return la colonie de l'enclos
     */
    public Colony getColony(){
        return colony;
    }
}
