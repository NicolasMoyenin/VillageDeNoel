package village.characters.humanoids;
import village.interfaces.Entertainable;
import village.characters.Humanoid;

/**
 * Définit un enfant visiteur du village de Noël.
 *
 * @author Nicolas & Aurèle
 */
public class VisitingChild extends Humanoid implements Entertainable {
    
    /**
     * Constructeur de la classe VisitingChild.
     *
     * @param name le nom de l'enfant visiteur
     * @param gender le genre de l'enfant visiteur
     * @param age l'âge de l'enfant visiteur
     */
    public VisitingChild(String name, String gender, int age) {
        super(name, gender, age);
    }

    /**
     * Divertit l'enfant et double sa magie de Noël.
     */
    @Override
    public void entertain() {
        System.out.println(getName() + " s'amuse dans le village de Noël.");
        setChristmasMagic(getChristmasMagic() * 2);
    }

    /**
     * Exprime l'émerveillement de l'enfant devant les décorations.
     */
    @Override
    public void makeSound() {
        System.out.println("*- S'émerveille devant les décorations de Noël -*");
    }

}
