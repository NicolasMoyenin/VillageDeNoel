package village.characters.creatures;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SnowmanTest {

    // [1] : Vérifie que le bonhomme de neige fond après trois tours en intérieur et se réinitialise en extérieur
    @Test
    public void testMeltSnowIndoorsAndResetOutdoors() {
        Snowman olaf = new Snowman("Olaf", "M", 1);
        assertTrue(olaf.isAlive());

        olaf.meltSnow(true);
        assertTrue(olaf.isAlive());

        olaf.meltSnow(true);
        assertTrue(olaf.isAlive());

        olaf.meltSnow(false);
        assertTrue(olaf.isAlive());

        olaf.meltSnow(true);
        olaf.meltSnow(true);
        assertTrue(olaf.isAlive());

        olaf.meltSnow(true);
        assertFalse(olaf.isAlive());
    }

    // [2] : Vérifie l'action fantastique et l'émission de son du bonhomme de neige
    @Test
    public void testActFantasticallyAndSound() {
        Snowman olaf = new Snowman("Olaf", "M", 1);
        olaf.actFantastically();
        assertEquals(53, olaf.getChristmasMagic());
        assertDoesNotThrow(olaf::makeSound);
    }
}
