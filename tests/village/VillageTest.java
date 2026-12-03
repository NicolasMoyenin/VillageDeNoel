package village;

import org.junit.jupiter.api.Test;
import village.buildings.CandyShop;
import village.buildings.Enclosure;
import village.buildings.Playground;
import village.buildings.Storage;
import village.buildings.Workshop;
import village.characters.creatures.Snowman;
import village.characters.humanoids.Elf;
import village.characters.humanoids.VisitingChild;

import static org.junit.jupiter.api.Assertions.*;

public class VillageTest {

    // [1] : Vérifie que l'ajout de bâtiments respecte la superficie maximale et empêche les doublons
    @Test
    public void testAddBuildingRespectsMaxAreaAndDuplicates() {
        Village village = new Village(200.0, 20);
        Workshop workshop = new Workshop("Atelier", 120.0, 10);
        CandyShop shop = new CandyShop("Confiserie", 80.0, 5);
        Enclosure tooBig = new Enclosure("Enclos", 10.0, 5);

        assertFalse(village.addBuilding(null));
        assertTrue(village.addBuilding(workshop));
        assertFalse(village.addBuilding(workshop));
        assertTrue(village.addBuilding(shop));
        assertFalse(village.addBuilding(tooBig));
    }

    // [2] : Vérifie le calcul de la magie de Noël totale du village
    @Test
    public void testCalculateTotalMagic() {
        Village village = new Village(500.0, 30);
        Workshop workshop = new Workshop("Atelier", 150.0, 10);
        Playground playground = new Playground("Place Enneigée", 200.0, 15);
        Elf elf = new Elf("Pippin", "M", 120);
        VisitingChild child = new VisitingChild("Leo", "M", 8);

        workshop.addCharacter(elf);
        playground.addCharacter(child);
        village.addBuilding(workshop);
        village.addBuilding(playground);

        assertEquals(100, village.calculateTotalMagic());

        elf.work();
        assertEquals(105, village.calculateTotalMagic());
    }

    // [3] : Vérifie le déroulement d'un intervalle de temps et les méthodes d'affichage du village
    @Test
    public void testPassTimeIntervalAndDisplayMethods() {
        Village village = new Village(1000.0, 50);
        Workshop workshop = new Workshop("Atelier", 150.0, 10);
        Enclosure enclosure = new Enclosure("Enclos", 200.0, 10);
        Storage storage = new Storage("Réserve", 80.0);
        Elf elf = new Elf("Pippin", "M", 120);
        Snowman snowman = new Snowman("Olaf", "M", 1);

        workshop.addCharacter(elf);
        enclosure.addCharacter(snowman);
        village.addBuilding(workshop);
        village.addBuilding(enclosure);
        village.addBuilding(storage);

        int magicBefore = village.calculateTotalMagic();
        assertDoesNotThrow(village::displayCharacterCount);
        assertDoesNotThrow(village::displayAllBuildings);
        assertDoesNotThrow(village::passTimeInterval);

        assertTrue(village.calculateTotalMagic() > magicBefore);
        assertTrue(snowman.isAlive());
    }
}
