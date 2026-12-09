package village.buildings;

import java.util.HashMap;
import java.util.Map;
import village.model.Food;
import village.characters.Character;
import village.model.InsufficientStockException;

/**
 * Définit la classe Storage, qui représente un entrepôt de nourriture du village.
 *
 * @author Nicolas & Aurèle
 */
public class Storage extends Building {

    private Map<Food, Integer> foodStock;

    /**
     * Constructeur de la classe Storage.
     *
     * @param name nom de l'entrepôt
     * @param area superficie de l'entrepôt
     */
    public Storage(String name, double area) {
        super(name, area, 0, false);
        this.foodStock = new HashMap<>();
    }

    /**
     * Indique si l'entrepôt peut accueillir un personnage.
     *
     * @param c le personnage à vérifier
     * @return false dans tous les cas
     */
    @Override
    public boolean canHost(Character c) {
        return false;
    }

    /**
     * Ajoute une quantité d'un aliment au stock.
     *
     * @param food l'aliment à ajouter
     * @param quantity la quantité à ajouter
     */
    public void addFood(Food food, int quantity) {

        if (food != null && quantity > 0) {
            int currentStock = foodStock.getOrDefault(food, 0);
            foodStock.put(food, currentStock + quantity);
        }
    }

    /**
     * Retire une quantité d'un aliment du stock.
     *
     * @param food l'aliment à retirer
     * @param quantity la quantité à retirer
     * @return true si le retrait a réussi, false sinon
     */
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

    /**
     * Supprime les aliments dont le stock est épuisé.
     */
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


    /**
     * Prélève une quantité d'un aliment du stock.
     *
     * @param food l'aliment à prélever
     * @param quantity la quantité à prélever
     */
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