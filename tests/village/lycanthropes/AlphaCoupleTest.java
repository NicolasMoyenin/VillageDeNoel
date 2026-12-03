package village.lycanthropes;

import org.junit.jupiter.api.Test;
import village.characters.creatures.Lycanthrope;
import village.model.AgeCategory;
import village.model.DominationRank;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class AlphaCoupleTest {

    // [1] : Vérifie les getters et qu'un couple alpha incomplet ne peut pas se reproduire
    @Test
    public void testGettersAndReproduceWithIncompleteCouple() {
        Lycanthrope male = new Lycanthrope("Fenrir", "M", 35, AgeCategory.ADULT, 80, 1.3);
        AlphaCouple incomplete = new AlphaCouple(male, null);

        assertSame(male, incomplete.getMale());
        assertNull(incomplete.getFemale());
        assertTrue(incomplete.reproduce(false).isEmpty());
        assertDoesNotThrow(incomplete::displayCharacteristics);
    }

    // [2] : Vérifie que les louveteaux reçoivent le rang BETA lorsqu'il n'y a pas de bêta
    @Test
    public void testReproduceAssignsBetaWhenNoBeta() {
        Lycanthrope male = new Lycanthrope("Fenrir", "M", 35, AgeCategory.ADULT, 80, 1.3);
        Lycanthrope female = new Lycanthrope("Luna", "F", 30, AgeCategory.ADULT, 70, 1.1);
        AlphaCouple couple = new AlphaCouple(male, female);

        List<Lycanthrope> cubs = couple.reproduce(false);
        assertFalse(cubs.isEmpty());
        for (Lycanthrope cub : cubs) {
            assertEquals(AgeCategory.YOUNG, cub.getAgeCategory());
            assertEquals(20, cub.getStrength());
            assertEquals(DominationRank.BETA, cub.getRank());
        }
    }

    // [3] : Vérifie que les louveteaux reçoivent le rang GAMMA lorsqu'il y a déjà un bêta
    @Test
    public void testReproduceAssignsGammaWhenHasBeta() {
        Lycanthrope male = new Lycanthrope("Fenrir", "M", 35, AgeCategory.ADULT, 80, 1.3);
        Lycanthrope female = new Lycanthrope("Luna", "F", 30, AgeCategory.ADULT, 70, 1.1);
        AlphaCouple couple = new AlphaCouple(male, female);

        List<Lycanthrope> cubs = couple.reproduce(true);
        assertFalse(cubs.isEmpty());
        for (Lycanthrope cub : cubs) {
            assertEquals(DominationRank.GAMMA, cub.getRank());
        }
    }
}
