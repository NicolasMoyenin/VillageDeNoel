package village.buildings;

import village.characters.Character;

public class ClockTower extends Building {

    private static ClockTower instance;

    private ClockTower() {
        super("Tour de l'horloge", 36.0, 0, false);
    }

    public static ClockTower getInstance() {
        if (instance == null) {
            instance = new ClockTower();
        }
        return instance;
    }

    @Override
    public boolean canHost(Character c) {
        return false;
    }
}
