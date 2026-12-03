package village.buildings;

import village.characters.Creature;
import village.characters.Character;
import village.lycanthropes.Colony;

public class Enclosure extends Building {

    private Colony colony;
    public Enclosure(String name, double area, int maxCapacity) {
        super(name, area, maxCapacity, true); //batiment ouvert
        this.colony = new Colony();
    }

    @Override
    public boolean canHost(Character c) {
        return c instanceof Creature;
    }

    public Colony getColony(){
        return colony;
    }
}
