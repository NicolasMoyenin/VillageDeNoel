package village.model;

/**
 * Définit l'énumération Food représentant les types de nourriture.
 *
 * @author Nicolas & Aurèle
 */
public enum Food {
    COOKIE(15),
    HOT_CHOCOLATE(20),
    MARSHMALLOW(100),
    OATMEAL(25),
    CANDY_CANE(10),
    CANDY(5);


    private final int nutritionalValue;

    Food(int nutritionalValue){
        this.nutritionalValue = nutritionalValue;
    }

    /**
     * Retourne la valeur nutritionnelle de l'aliment.
     *
     * @return la valeur nutritionnelle
     */
    public int getNutritionalValue(){
        return nutritionalValue;
    }
}
