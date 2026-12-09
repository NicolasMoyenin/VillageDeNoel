package village.buildings;

import java.util.HashMap;
import java.util.Map;
import village.model.Food;
import village.characters.Character;
import village.model.InsufficientStockException;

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
            if (currentStock - quantity <= 0) {
                cleanEmptyStocks();
            }
            return true;
        }
        return false;

    }

    // Itérateur sur HashMap pour retirer les stocks tombés a 0 ou moins
    public void cleanEmptyStocks() {
        var it = foodStock.entrySet().iterator();
        while (it.hasNext()) {
            var entry = it.next();
            if (entry.getValue() <= 0) {
                it.remove();
            }
        }
    }


    public void withdrawFood(Food food, int quantity) throws InsufficientStockException {
        if (food == null || quantity <= 0) {
            throw new InsufficientStockException("Erreur dans l'aliment ou la quantité.");
        }

        int currentStock = foodStock.getOrDefault(food, 0);
        if (currentStock < quantity) {
            throw new InsufficientStockException("Stock insuffisant pour " + food + " (disponible : " + currentStock + ",quantité demandé : " + quantity + ").");
        }

        foodStock.put(food, currentStock - quantity);

        if(currentStock - quantity <= 0){
            cleanEmptyStocks();
        }
    }
}