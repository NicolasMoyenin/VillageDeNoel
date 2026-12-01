package village.characters.creatures;
import village.interfaces.FantasticBeing;
import village.characters.Creature;


public class Snowman extends Creature implements FantasticBeing {


    private int indoorTurns = 0; //permettra de compter pour suivre la fonte de la créature
    private static final int MAX_INDOOR_TURNS = 3;

    public Snowman(String name, String gender, int age) {
        super(name, gender, age);
    }


    public void meltSnow(boolean isIndoors) {
        if (!isAlive()) {
            return;
        }
        if (isIndoors) {
            indoorTurns++;
            if (indoorTurns >= MAX_INDOOR_TURNS){
                setAlive(false);
                System.out.println("Oh no! It looks like " + getName() + " has melted!");
            }
        } else {
            indoorTurns = 0;
        }
    }


    @Override
    public void makeSound() {
        System.out.println("*- Drags its lower body on the ground -*");
    }

    @Override
    public void actFantastically() {
        System.out.println(getName() + " splits into several small snowmen and then reassembles.");
        modifyChristmasMagic(3);
    }


}
