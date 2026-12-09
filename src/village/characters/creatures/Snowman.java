package village.characters.creatures;
import village.interfaces.FantasticBeing;
import village.characters.Creature;


/**
 * Définit un bonhomme de neige, créature fantastique sensible à la chaleur intérieure.
 *
 * @author Nicolas & Aurèle
 */
public class Snowman extends Creature implements FantasticBeing {


    private int indoorTurns = 0; //permettra de compter pour suivre la fonte de la créature
    private static final int MAX_INDOOR_TURNS = 3;

    /**
     * Constructeur de la classe Snowman.
     *
     * @param name le nom du bonhomme de neige
     * @param gender le genre du bonhomme de neige
     * @param age l'âge du bonhomme de neige
     */
    public Snowman(String name, String gender, int age) {
        super(name, gender, age);
    }


    /**
     * Gère la fonte du bonhomme de neige lorsqu'il est à l'intérieur.
     *
     * @param isIndoors true s'il se trouve à l'intérieur, false sinon
     */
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


    /**
     * Émet le son du bonhomme de neige se déplaçant.
     */
    @Override
    public void makeSound() {
        System.out.println("*- Traine son bas du corps sur le sol -*");
    }

    /**
     * Effectue une action fantastique augmentant la magie de Noël.
     */
    @Override
    public void actFantastically() {
        System.out.println(getName() + " se divise en plusieurs petit bonhomme de neige puis se réassemble.");
        modifyChristmasMagic(3);
    }


}
