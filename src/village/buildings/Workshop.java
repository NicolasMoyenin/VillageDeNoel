package village.buildings;

import village.characters.Character;
import village.characters.humanoids.Elf;

public class Workshop extends Building {

    public Workshop(String name, double area, int maxCapacity) {
        super(name, area, maxCapacity, false);
    }

    @Override
    public boolean canHost(Character c) {
        return c instanceof Elf;
    }
}
