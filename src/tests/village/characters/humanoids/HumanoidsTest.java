package village.characters.humanoids;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class HumanoidsTest {

    // [1] : Vérifie les actions de travail, de magie et de son de la fée de Noël
    @Test
    public void testChristmasFairy() {
        ChristmasFairy fairy = new ChristmasFairy("Tinkerbell", "F", 210);
        assertEquals("Tinkerbell", fairy.getName());
        assertEquals(50, fairy.getChristmasMagic());

        fairy.work();
        assertEquals(55, fairy.getChristmasMagic());

        fairy.actFantastically();
        assertEquals(58, fairy.getChristmasMagic());

        assertDoesNotThrow(fairy::makeSound);
    }

    // [2] : Vérifie le travail et l'émission de son de l'elfe postier
    @Test
    public void testPostalElf() {
        PostalElf postalElf = new PostalElf("Posty", "M", 75);
        assertEquals("Posty", postalElf.getName());
        assertEquals(50, postalElf.getChristmasMagic());

        postalElf.work();
        assertEquals(55, postalElf.getChristmasMagic());

        assertDoesNotThrow(postalElf::makeSound);
    }

    // [3] : Vérifie que le divertissement double la magie de Noël de l'enfant visiteur
    @Test
    public void testVisitingChild() {
        VisitingChild child = new VisitingChild("Leo", "M", 8);
        assertEquals("Leo", child.getName());
        assertEquals(50, child.getChristmasMagic());

        child.entertain();
        assertEquals(100, child.getChristmasMagic());

        child.entertain();
        assertEquals(200, child.getChristmasMagic());

        assertDoesNotThrow(child::makeSound);
    }
}
