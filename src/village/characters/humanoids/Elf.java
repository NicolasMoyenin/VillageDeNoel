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
        System.out.println("*- Son de grelots et petit rire aigu -*");
    }

    @Override
    public void work(){
        System.out.println(getName() + " se met au travail.");

        modifyChristmasMagic(5); //selon l'enoncer, travailler augmente magie de noel.
    }

    @Override
    public void entertain(){
        System.out.println(getName() + " se met a sautiller partout.");
        modifyChristmasMagic(3); //augmente aussi la magie de noel

    }

    @Override
    public void actFantastically(){
        System.out.println(getName() + " souffle de la neige par sa bouche.");
        modifyChristmasMagic(3);
    }

    public void setPrankster(boolean prankster) {
        this.prankster = prankster;
    }

    public void playPrank(Prank prank, List<Character> witnesses) {
        if (!prankster) {
            return; // rien s'il n'est pas en mode farceur
        }
        System.out.println(getName() + " fait la farce : " + prank);

        for (Character c : witnesses) {
            if (c instanceof Humanoid h && !h.isAtWork()) {
                c.modifyChristmasMagic(2);
            } else if (c instanceof Creature) {
                c.modifyChristmasMagic(-2);
            }
        }
    }
}
