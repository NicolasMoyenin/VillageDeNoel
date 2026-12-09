package village.characters.creatures;

import village.interfaces.FantasticBeing;
import village.characters.Creature;

/**
 * Définit un esprit du Nord, créature fantastique du village de Noël.
 *
 * @author Nicolas & Aurèle
 */
public class NorthSpirit extends Creature implements FantasticBeing {

    /**
     * Constructeur de la classe NorthSpirit.
     *
     * @param name le nom de l'esprit du Nord
     * @param gender le genre de l'esprit du Nord
     * @param age l'âge de l'esprit du Nord
     */
    public NorthSpirit(String name, String gender, int age) {
        super(name, gender, age);
    }

    /**
     * Émet le son du vent du Nord.
     */
    @Override
    public void makeSound() {
        System.out.println("*- Vent du nord -*");
    }

    /**
     * Lance un petit blizzard pour augmenter la magie de Noël.
     */
    @Override
    public void actFantastically() {
        System.out.println(getName() + " lance un blizzard (mais un tout petit).");
        modifyChristmasMagic(3);
    }
}
