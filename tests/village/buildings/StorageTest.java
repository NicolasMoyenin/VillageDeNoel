package tests.village.buildings;

import org.junit.jupiter.api.Test;
import village.buildings.Storage;
import village.characters.humanoids.Elf;
import village.model.Food;

import static org.junit.jupiter.api.Assertions.*;

public class StorageTest {

    // [1] : Vérifie que la réserve ne peut accueillir aucun personnage
    @Test
    public void testCanHostAlwaysFalse() {
        Storage storage = new Storage("Grande Réserve", 80.0);
        assertFalse(storage.canHost(new Elf("Pippin", "M", 120)));
        assertFalse(storage.addCharacter(new Elf("Pippin", "M", 120)));
        assertEquals(0, storage.getMaxCapacity());
        assertFalse(storage.isOpen());
    }

    // [2] : Vérifie l'ajout et le retrait de nourriture dans le stock de la réserve
    @Test
    public void testAddAndRemoveFood() {
        Storage storage = new Storage("Grande Réserve", 80.0);

        assertFalse(storage.removeFood(Food.COOKIE, 1));
        assertFalse(storage.removeFood(null, 1));
        assertFalse(storage.removeFood(Food.COOKIE, 0));
        assertFalse(storage.removeFood(Food.COOKIE, -5));

        storage.addFood(null, 5);
        storage.addFood(Food.COOKIE, 0);
        storage.addFood(Food.COOKIE, -3);
        assertFalse(storage.removeFood(Food.COOKIE, 1));

        storage.addFood(Food.COOKIE, 10);
        assertTrue(storage.removeFood(Food.COOKIE, 4));
        assertFalse(storage.removeFood(Food.COOKIE, 7));
        assertTrue(storage.removeFood(Food.COOKIE, 6));
        assertFalse(storage.removeFood(Food.COOKIE, 1));
    }
}
