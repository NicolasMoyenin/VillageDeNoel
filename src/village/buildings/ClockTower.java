package village.buildings;

import village.characters.Character;

/**
 * Définit la classe ClockTower, qui représente la tour de l'horloge du village.
 *
 * @author Nicolas & Aurèle
 */
public class ClockTower extends Building {

    private static ClockTower instance;

    private ClockTower() {
        super("Tour de l'horloge", 36.0, 0, false);
    }

    /**
     * Retourne l'unique instance de la tour de l'horloge.
     *
     * @return l'instance de ClockTower
     */
    public static ClockTower getInstance() {
        if (instance == null) {
            instance = new ClockTower();
        }
        return instance;
    }

    /**
     * Indique si la tour de l'horloge peut accueillir un personnage.
     *
     * @param c le personnage à vérifier
     * @return false dans tous les cas
     */
    @Override
    public boolean canHost(Character c) {
        return false;
    }
}
