package village.characters.creatures;

import village.characters.Creature;


/**
 * Définit un renne du village de Noël.
 *
 * @author Nicolas & Aurèle
 */
public class Reindeer extends Creature {

    /**
     * Constructeur de la classe Reindeer.
     *
     * @param name le nom du renne
     * @param gender le genre du renne
     * @param age l'âge du renne
     */
    public Reindeer(String name, String gender, int age) {
        super(name, gender, age);
    }

    /**
     * Émet le cri du renne.
     */
    @Override
    public void makeSound() {
        System.out.println("*- Rhein, Rhein, Rhein -*");
    }
}
