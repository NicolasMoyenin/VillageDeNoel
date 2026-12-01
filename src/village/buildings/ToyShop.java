package village.buildings;

import village.characters.Character;
import village.characters.humanoids.VisitingChild;
import village.characters.humanoids.Elf;

public class ToyShop extends Building {

    public ToyShop(String name, double area, int maxCapacity) {
        super(name, area, maxCapacity, false);
    }

    @Override
    public boolean canHost(Character c) {
        return c instanceof Elf || c instanceof VisitingChild;
    }
}
