package village.characters.creatures;

import village.characters.Creature;


public class Reindeer extends Creature {

    public Reindeer(String name, String gender, int age) {
        super(name, gender, age);
    }

    @Override
    public void makeSound() {
        System.out.println("*- Snort, Snort, Snort -*");
    }
}
