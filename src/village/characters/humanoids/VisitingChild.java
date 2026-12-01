package village.characters.humanoids;
import village.interfaces.Entertainable;
import village.characters.Humanoid;

public class VisitingChild extends Humanoid implements Entertainable {
    
    public VisitingChild(String name, String gender, int age) {
        super(name, gender, age);
    }

    @Override
    public void entertain() {
        System.out.println(getName() + " s'amuse dans le village de Noël.");
        setChristmasMagic(getChristmasMagic() * 2);
    }

    @Override
    public void makeSound() {
        System.out.println("*- S'émerveille devant les décorations de Noël -*");
    }

}
