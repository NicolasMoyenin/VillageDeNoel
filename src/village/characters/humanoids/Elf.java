package village.characters.humanoids;

import village.interfaces.Entertainable;
import village.interfaces.Worker;
import village.interfaces.FantasticBeing;
import village.characters.Humanoid;
import java.util.List;
import village.model.Prank;
import village.characters.Character;
import village.characters.Creature;

/**
 * Définit un lutin du village de Noël.
 *
 * @author Nicolas & Aurèle
 */
public class Elf extends Humanoid implements Entertainable, Worker, FantasticBeing {

    private boolean prankster;

    /**
     * Constructeur de la classe Elf.
     *
     * @param name le nom du lutin
     * @param gender le genre du lutin
     * @param age l'âge du lutin
     */
    public Elf(String name, String gender, int age){
        super(name, gender, age);
        this.prankster = false;
    }

    /**
     * Émet un son de grelots et un petit rire aigu.
     */
    @Override
    public void makeSound(){
        System.out.println("*- Son de grelots et petit rire aigu -*");
    }

    /**
     * Fait travailler le lutin et augmente la magie de Noël.
     */
    @Override
    public void work(){
        System.out.println(getName() + " se met au travail.");

        modifyChristmasMagic(5); //selon l'enoncer, travailler augmente magie de noel.
    }

    /**
     * Divertit le village et augmente la magie de Noël.
     */
    @Override
    public void entertain(){
        System.out.println(getName() + " se met a sautiller partout.");
        modifyChristmasMagic(3); //augmente aussi la magie de noel

    }

    /**
     * Effectue une action fantastique augmentant la magie de Noël.
     */
    @Override
    public void actFantastically(){
        System.out.println(getName() + " souffle de la neige par sa bouche.");
        modifyChristmasMagic(3);
    }

    /**
     * Définit si le lutin est en mode farceur.
     *
     * @param prankster true pour activer le mode farceur, false sinon
     */
    public void setPrankster(boolean prankster) {
        this.prankster = prankster;
    }

    /**
     * Fait une farce devant des témoins si le lutin est en mode farceur.
     *
     * @param prank la farce réalisée
     * @param witnesses la liste des témoins présents
     */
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
