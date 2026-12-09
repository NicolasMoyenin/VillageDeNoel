package village.characters.humanoids;

import village.interfaces.FantasticBeing;
import village.interfaces.Worker;
import village.characters.Humanoid;

/**
 * Définit une fée de Noël, humanoïde travailleuse et fantastique.
 *
 * @author Nicolas & Aurèle
 */
public class ChristmasFairy extends Humanoid implements Worker, FantasticBeing {
    /**
     * Constructeur de la classe ChristmasFairy.
     *
     * @param name le nom de la fée de Noël
     * @param gender le genre de la fée de Noël
     * @param age l'âge de la fée de Noël
     */
    public ChristmasFairy(String name, String gender, int age){
        super(name, gender, age);
    }

    /**
     * Émet un tintement magique.
     */
    @Override
    public void makeSound(){
        System.out.println("*- Tintement magique -*");
    }

    /**
     * Fait travailler la fée de Noël et augmente la magie de Noël.
     */
    @Override
    public void work(){
        System.out.println(getName() + " se met au travail.");

        modifyChristmasMagic(5); //selon l'enoncer, travailler augmente magie de noel.
    }

    /**
     * Effectue une action fantastique augmentant la magie de Noël.
     */
    @Override
    public void actFantastically(){
        System.out.println(getName() + " Fait pleuvoir des étincelles.");
        modifyChristmasMagic(3);
    }
}
