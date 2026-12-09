package village.buildings;

import village.model.Food;
import village.characters.Humanoid;
import village.characters.Character;

/**
 * Définit la classe CandyShop, qui représente une confiserie du village.
 *
 * @author Nicolas & Aurèle
 */
public class CandyShop extends Building {

    /**
     * Constructeur de la classe CandyShop.
     *
     * @param name nom de la confiserie
     * @param area superficie de la confiserie
     * @param maxCapacity capacité maximale de la confiserie
     */
    public CandyShop(String name, double area, int maxCapacity) {
        super(name, area, maxCapacity, false);
    }

    /**
     * Indique si la confiserie peut accueillir un personnage.
     *
     * @param c le personnage à vérifier
     * @return true si le personnage est un humanoïde, false sinon
     */
    @Override
    public boolean canHost(Character c) {
        return c instanceof Humanoid;  //Seuls les humanoides rentre
    }

    /**
     * Sert un aliment aléatoire à un personnage présent dans la confiserie.
     *
     * @param c le personnage à servir
     */
    public void serveRandomFood(Character c) {
        if (getPresentCharacters().contains(c)) {
            Food[] choices = Food.values();
            Food randomFood = choices[new java.util.Random().nextInt(choices.length)];
            c.eat(randomFood);
        }
    }
}
