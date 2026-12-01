package village.buildings;

import village.characters.Character;
import village.characters.creatures.NorthSpirit;
import village.characters.humanoids.ChristmasFairy;

public class MagicSchool extends Building {

    public MagicSchool(String name, double area, int maxCapacity) {
        super(name, area, maxCapacity, false);
    }

    @Override
    public boolean canHost(Character c) {
        return c instanceof ChristmasFairy || c instanceof NorthSpirit;
    }
}
