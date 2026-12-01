package village.model;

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

    public int getNutritionalValue(){
        return nutritionalValue;
    }
}
