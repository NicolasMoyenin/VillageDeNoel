package village.buildings;

import village.characters.Humanoid;
import village.characters.Character;
import village.characters.creatures.Lycanthrope;

/**
 * Définit la classe DormitoryChalet, qui représente un chalet dortoir du village.
 *
 * @author Nicolas & Aurèle
 */
public class DormitoryChalet extends Building {

    /**
     * Constructeur de la classe DormitoryChalet.
     *
     * @param name nom du chalet dortoir
     * @param area superficie du chalet dortoir
     * @param maxCapacity capacité maximale du chalet dortoir
     */
    public DormitoryChalet(String name, double area, int maxCapacity) {
        super(name, area, maxCapacity, false); //batiment fermé donc false
    }

    /**
     * Indique si le chalet dortoir peut accueillir un personnage.
     *
     * @param c le personnage à vérifier
     * @return true si le personnage peut être accueilli, false sinon
     */
    @Override
    public boolean canHost(Character c) {
        if (c instanceof Humanoid || (c instanceof Lycanthrope && !getPresentCharacters().isEmpty())) { return true; }
        return false;
    }
}
