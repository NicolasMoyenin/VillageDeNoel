package village.characters.humanoids;

import village.interfaces.Entertainable;
import village.interfaces.Worker;
import village.interfaces.FantasticBeing;
import village.characters.Humanoid;
import java.util.List;
import village.model.Prank;
import village.characters.Character;
import village.characters.Creature;

public class Elf extends Humanoid implements Entertainable, Worker, FantasticBeing {

    private boolean prankster;

    public Elf(String name, String gender, int age){
        super(name, gender, age);
        this.prankster = false;
    }

    @Override
    public void makeSound(){
        System.out.println("*- Sound of jingle bells and high-pitched giggle -*");
    }

    @Override
    public void work(){
        System.out.println(getName() + " gets to work.");

        modifyChristmasMagic(5); //selon l'enoncer, travailler augmente magie de noel.
    }

    @Override
    public void entertain(){
        System.out.println(getName() + " starts hopping around everywhere.");
        modifyChristmasMagic(3); //augmente aussi la magie de noel

    }

    @Override
    public void actFantastically(){
        System.out.println(getName() + " blows snow out of his mouth.");
        modifyChristmasMagic(3);
    }

    public void setPrankster(boolean prankster) {
        this.prankster = prankster;
    }

    public void playPrank(Prank prank, List<Character> witnesses) {
        if (!prankster) {
            return; // rien s'il n'est pas en mode farceur
        }
        System.out.println(getName() + " plays the prank: " + prank);

        for (Character c : witnesses) {
            if (c instanceof Humanoid h && !h.isAtWork()) {
                c.modifyChristmasMagic(2);
            } else if (c instanceof Creature) {
                c.modifyChristmasMagic(-2);
            }
        }
    }
}
