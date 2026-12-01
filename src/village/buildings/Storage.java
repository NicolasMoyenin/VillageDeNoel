package village.buildings;

import java.util.HashMap;
import java.util.Map;
import village.model.Food;
import village.characters.Character;

public class Storage extends Building {

    private Map<Food, Integer> foodStock;

    public Storage(String name, double area) {
        super(name, area, 0, false);
        this.foodStock = new HashMap<>();
    }

    @Override
    public boolean canHost(Character c) {
        return false;
    }

    public void addFood(Food food, int quantity) {

        if (food != null && quantity > 0) {
            int currentStock = foodStock.getOrDefault(food, 0);
            foodStock.put(food, currentStock + quantity);
        }
    }

    public boolean removeFood(Food food, int quantity) {
        if (food == null || quantity <= 0) {
            return false;
        }
        int currentStock = foodStock.getOrDefault(food, 0);
        if (currentStock >= quantity) {
            foodStock.put(food, currentStock - quantity);
            return true;
        }
        return false;
    }
}
