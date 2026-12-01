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
                System.out.println("Oh non ! On dirait bien que " + getName() + " a fondu !");
            }
        } else {
            indoorTurns = 0;
        }
    }


    @Override
    public void makeSound() {
        System.out.println("*- Traine son bas du corps sur le sol -*");
    }

    @Override
    public void actFantastically() {
        System.out.println(getName() + " se divise en plusieurs petit bonhomme de neige puis se réassemble.");
        modifyChristmasMagic(3);
    }


}
