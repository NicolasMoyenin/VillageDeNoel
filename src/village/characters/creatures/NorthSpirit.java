package village.characters.creatures;

import village.interfaces.FantasticBeing;
import village.characters.Creature;

public class NorthSpirit extends Creature implements FantasticBeing {

    public NorthSpirit(String name, String gender, int age) {
        super(name, gender, age);
    }

    @Override
    public void makeSound() {
        System.out.println("*- Vent du nord -*");
    }

    @Override
    public void actFantastically() {
        System.out.println(getName() + " lance un blizzard (mais un tout petit).");
        modifyChristmasMagic(3);
    }
}
