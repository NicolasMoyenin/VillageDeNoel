package village.buildings;

import village.interfaces.Entertainable;
import village.characters.Character;

public class Playground extends Building {

    public Playground(String name, double area, int maxCapacity) {
        super(name, area, maxCapacity, true);
    }

    @Override
    public boolean canHost(Character c) {
        return c instanceof Entertainable;
    }
}
