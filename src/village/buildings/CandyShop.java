package village.buildings;

import village.model.Food;
import village.characters.Humanoid;
import village.characters.Character;

public class CandyShop extends Building {

    public CandyShop(String name, double area, int maxCapacity) {
        super(name, area, maxCapacity, false);
    }

    @Override
    public boolean canHost(Character c) {
        return c instanceof Humanoid;  //Seuls les humanoides rentre
    }

    public void serveRandomFood(Character c) {
        if (getPresentCharacters().contains(c)) {
            Food[] choices = Food.values();
            Food randomFood = choices[new java.util.Random().nextInt(choices.length)];
            c.eat(randomFood);
        }
    }
}
