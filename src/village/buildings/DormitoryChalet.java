package village.buildings;

import village.characters.Humanoid;
import village.characters.Character;
import village.characters.creatures.Lycanthrope;

public class DormitoryChalet extends Building {

    public DormitoryChalet(String name, double area, int maxCapacity) {
        super(name, area, maxCapacity, false); //batiment fermé donc false
    }

    @Override
    public boolean canHost(Character c) {
        if (c instanceof Humanoid || (c instanceof Lycanthrope && !getPresentCharacters().isEmpty())) { return true; }
        return false;
    }
}
