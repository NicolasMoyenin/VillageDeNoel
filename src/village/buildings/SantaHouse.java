package village.buildings;

import village.characters.Character;

public class SantaHouse extends Building {

    private static SantaHouse instance;

    private SantaHouse() {
        super("Maison du Père Noël", 350.0, 0, false);
    }

    public static SantaHouse getInstance() { //singleton (qu'une seule maison du pere noel (pas plus, pas moins)
        if (instance == null) {
            instance = new SantaHouse();
        }
        return instance;
    }

    @Override
    public boolean canHost(Character c) {
        return false;
    }
}
