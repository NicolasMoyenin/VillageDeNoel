package village.buildings;

import village.characters.Character;
import village.characters.humanoids.PostalElf;

public class PostOffice extends Building {

    public PostOffice(String name, double area, int maxCapacity) {
        super(name, area, maxCapacity, false);
    }

    @Override
    public boolean canHost(Character c) {
        return c instanceof PostalElf;
    }
}
