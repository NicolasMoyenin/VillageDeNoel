package tests.village.buildings;

import org.junit.jupiter.api.Test;
import village.buildings.CandyShop;
import village.characters.creatures.Reindeer;
import village.characters.humanoids.Elf;

import static org.junit.jupiter.api.Assertions.*;

public class CandyShopTest {

    // [1] : Vérifie que la confiserie n'accueille que des humanoïdes
    @Test
    public void testCanHost() {
        CandyShop shop = new CandyShop("La Douceur Polaire", 60.0, 6);
        assertFalse(shop.isOpen());
        assertTrue(shop.canHost(new Elf("Pippin", "M", 120)));
        assertFalse(shop.canHost(new Reindeer("Rudolph", "M", 5)));
    }

    // [2] : Vérifie que la confiserie nourrit uniquement les personnages présents
    @Test
    public void testServeRandomFood() {
        CandyShop shop = new CandyShop("La Douceur Polaire", 60.0, 6);
        Elf elf = new Elf("Pippin", "M", 120);
        elf.modifyHunger(50);

        shop.serveRandomFood(elf);
        assertEquals(50, elf.getHunger());

        shop.addCharacter(elf);
        shop.serveRandomFood(elf);
        assertTrue(elf.getHunger() < 50);
    }
}
