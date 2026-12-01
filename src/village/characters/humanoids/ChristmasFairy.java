package village.characters.humanoids;

import village.interfaces.FantasticBeing;
import village.interfaces.Worker;
import village.characters.Humanoid;

public class ChristmasFairy extends Humanoid implements Worker, FantasticBeing {
    public ChristmasFairy(String name, String gender, int age){
        super(name, gender, age);
    }

    @Override
    public void makeSound(){
        System.out.println("*- Tintement magique -*");
    }

    @Override
    public void work(){
        System.out.println(getName() + " se met au travail.");

        modifyChristmasMagic(5); //selon l'enoncer, travailler augmente magie de noel.
    }

    @Override
    public void actFantastically(){
        System.out.println(getName() + " Fait pleuvoir des étincelles.");
        modifyChristmasMagic(3);
    }
}
