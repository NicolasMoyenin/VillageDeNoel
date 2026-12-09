package village.characters.humanoids;

import village.interfaces.Worker;
import village.characters.Humanoid;


/**
 * Définit un lutin facteur du village de Noël.
 *
 * @author Nicolas & Aurèle
 */
public class PostalElf extends Humanoid implements Worker {

    /**
     * Constructeur de la classe PostalElf.
     *
     * @param name le nom du lutin facteur
     * @param gender le genre du lutin facteur
     * @param age l'âge du lutin facteur
     */
    public PostalElf(String name, String gender, int age){

        super(name, gender, age);

    }

    /**
     * Émet le son du baluchon rempli de cadeaux.
     */
    @Override
    public void makeSound(){
        System.out.println("*- Secoue son baluchons rempli de cadeaux -*");
    }


    /**
     * Fait travailler le lutin facteur et augmente la magie de Noël.
     */
    @Override
    public void work(){
        System.out.println(getName() + " se met au travail.");

        modifyChristmasMagic(5);
    }

}
