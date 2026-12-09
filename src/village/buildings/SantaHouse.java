package village.buildings;

import village.characters.Character;

/**
 * Définit la classe SantaHouse, qui représente la maison du Père Noël.
 *
 * @author Nicolas & Aurèle
 */
public class SantaHouse extends Building {

    private static SantaHouse instance;

    private SantaHouse() {
        super("Maison du Père Noël", 350.0, 0, false);
    }

    /**
     * Retourne l'unique instance de la maison du Père Noël.
     *
     * @return l'instance de SantaHouse
     */
    public static SantaHouse getInstance() { //singleton (qu'une seule maison du pere noel (pas plus, pas moins)
        if (instance == null) {
            instance = new SantaHouse();
        }
        return instance;
    }

    /**
     * Indique si la maison du Père Noël peut accueillir un personnage.
     *
     * @param c le personnage à vérifier
     * @return false dans tous les cas
     */
    @Override
    public boolean canHost(Character c) {
        return false;
    }
}
