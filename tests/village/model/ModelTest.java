package village.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ModelTest {

    // [1] : Vérifie la comparaison des rangs de domination
    @Test
    public void testDominationRankIsHigherThan() {
        assertTrue(DominationRank.ALPHA.isHigherThan(DominationRank.BETA));
        assertTrue(DominationRank.ALPHA.isHigherThan(DominationRank.OMEGA));
        assertTrue(DominationRank.GAMMA.isHigherThan(DominationRank.DELTA));
        assertFalse(DominationRank.BETA.isHigherThan(DominationRank.ALPHA));
        assertFalse(DominationRank.OMEGA.isHigherThan(DominationRank.ALPHA));
        assertFalse(DominationRank.ALPHA.isHigherThan(DominationRank.ALPHA));
    }

    // [2] : Vérifie les valeurs nutritionnelles des aliments
    @Test
    public void testFoodNutritionalValues() {
        assertEquals(15, Food.COOKIE.getNutritionalValue());
        assertEquals(20, Food.HOT_CHOCOLATE.getNutritionalValue());
        assertEquals(100, Food.MARSHMALLOW.getNutritionalValue());
        assertEquals(25, Food.OATMEAL.getNutritionalValue());
        assertEquals(10, Food.CANDY_CANE.getNutritionalValue());
        assertEquals(5, Food.CANDY.getNutritionalValue());
    }

    // [3] : Vérifie le nombre de valeurs des énumérations du modèle
    @Test
    public void testEnumsValues() {
        assertEquals(3, AgeCategory.values().length);
        assertEquals(3, CleanlinessState.values().length);
        assertEquals(4, HowlType.values().length);
        assertEquals(5, Prank.values().length);
    }
}
