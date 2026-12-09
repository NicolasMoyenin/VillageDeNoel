package village.buildings;

import village.characters.Character;
import village.characters.humanoids.VisitingChild;
import village.characters.humanoids.Elf;

/**
 * Définit la classe ToyShop, qui représente un magasin de jouets du village.
 *
 * @author Nicolas & Aurèle
 */
public class ToyShop extends Building {

    /**
     * Constructeur de la classe ToyShop.
     *
     * @param name nom du magasin de jouets
     * @param area superficie du magasin de jouets
     * @param maxCapacity capacité maximale du magasin de jouets
     */
    public ToyShop(String name, double area, int maxCapacity) {
        super(name, area, maxCapacity, false);
    }

    /**
     * Indique si le magasin de jouets peut accueillir un personnage.
     *
     * @param c le personnage à vérifier
     * @return true si le personnage est un lutin ou un enfant visiteur, false sinon
     */
    @Override
    public boolean canHost(Character c) {
        return c instanceof Elf || c instanceof VisitingChild;
    }
}
