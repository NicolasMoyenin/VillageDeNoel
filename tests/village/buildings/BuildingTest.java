package tests.village.buildings;

import org.junit.jupiter.api.Test;
import village.buildings.*;
import village.characters.creatures.Lycanthrope;
import village.characters.creatures.NorthSpirit;
import village.characters.creatures.Reindeer;
import village.characters.creatures.Snowman;
import village.characters.humanoids.ChristmasFairy;
import village.characters.humanoids.Elf;
import village.characters.humanoids.PostalElf;
import village.characters.humanoids.VisitingChild;
import village.model.CleanlinessState;

import static org.junit.jupiter.api.Assertions.*;

public class BuildingTest {

    // [1] : Vérifie les propriétés de base, la capacité et l'ajout/retrait d'un bâtiment
    @Test
    public void testBuildingBasicsAndCapacity() {
        Workshop workshop = new Workshop("Atelier Principal", 150.0, 2);
        Elf elf1 = new Elf("Pippin", "M", 120);
        Elf elf2 = new Elf("Trixie", "F", 95);
        Elf elf3 = new Elf("Bobo", "M", 80);

        assertEquals("Atelier Principal", workshop.getName());
        assertEquals(150.0, workshop.getArea());
        assertEquals(2, workshop.getMaxCapacity());
        assertFalse(workshop.isOpen());
        assertEquals(CleanlinessState.GOOD, workshop.getCleanlinessState());

        assertTrue(workshop.addCharacter(elf1));
        assertFalse(workshop.addCharacter(elf1));
        assertFalse(workshop.addCharacter(null));
        assertTrue(workshop.addCharacter(elf2));
        assertFalse(workshop.addCharacter(elf3));
        assertEquals(2, workshop.getPresentCharactersCount());

        assertTrue(workshop.removeCharacter(elf1));
        assertFalse(workshop.removeCharacter(elf1));
        assertEquals(1, workshop.getPresentCharactersCount());
    }

    // [2] : Vérifie que le nettoyage remet un bâtiment en bon état de propreté
    @Test
    public void testCleanBuilding() {
        Workshop workshop = new Workshop("Atelier", 100.0, 5);
        workshop.setCleanlinessState(CleanlinessState.BAD);
        assertEquals(CleanlinessState.BAD, workshop.getCleanlinessState());

        workshop.clean();
        assertEquals(CleanlinessState.GOOD, workshop.getCleanlinessState());
    }

    // [3] : Vérifie que l'atelier n'accueille que des lutins
    @Test
    public void testWorkshopCanHost() {
        Workshop workshop = new Workshop("Atelier", 100.0, 5);
        assertTrue(workshop.canHost(new Elf("Pippin", "M", 120)));
        assertFalse(workshop.canHost(new PostalElf("Posty", "M", 50)));
        assertFalse(workshop.canHost(new ChristmasFairy("Tinkerbell", "F", 200)));
        assertFalse(workshop.canHost(new Reindeer("Rudolph", "M", 5)));
    }

    // [4] : Vérifie que la boutique de jouets n'accueille que les lutins et les enfants visiteurs
    @Test
    public void testToyShopCanHost() {
        ToyShop toyShop = new ToyShop("Boutique", 80.0, 10);
        assertTrue(toyShop.canHost(new Elf("Pippin", "M", 120)));
        assertTrue(toyShop.canHost(new VisitingChild("Leo", "M", 8)));
        assertFalse(toyShop.canHost(new ChristmasFairy("Tinkerbell", "F", 200)));
        assertFalse(toyShop.canHost(new Snowman("Olaf", "M", 1)));
    }

    // [5] : Vérifie que le bureau de poste n'accueille que les elfes postiers
    @Test
    public void testPostOfficeCanHost() {
        PostOffice postOffice = new PostOffice("Bureau de Poste", 70.0, 5);
        assertTrue(postOffice.canHost(new PostalElf("Posty", "M", 50)));
        assertFalse(postOffice.canHost(new Elf("Pippin", "M", 120)));
        assertFalse(postOffice.canHost(new Reindeer("Rudolph", "M", 5)));
    }

    // [6] : Vérifie que l'aire de jeux n'accueille que les personnages divertissables
    @Test
    public void testPlaygroundCanHost() {
        Playground playground = new Playground("Place Enneigée", 200.0, 15);
        assertTrue(playground.isOpen());
        assertTrue(playground.canHost(new Elf("Pippin", "M", 120)));
        assertTrue(playground.canHost(new VisitingChild("Leo", "M", 8)));
        assertFalse(playground.canHost(new PostalElf("Posty", "M", 50)));
        assertFalse(playground.canHost(new Reindeer("Rudolph", "M", 5)));
    }

    // [7] : Vérifie que l'école de magie n'accueille que les fées de Noël et les esprits du nord
    @Test
    public void testMagicSchoolCanHost() {
        MagicSchool school = new MagicSchool("École de Magie", 120.0, 10);
        assertTrue(school.canHost(new ChristmasFairy("Tinkerbell", "F", 200)));
        assertTrue(school.canHost(new NorthSpirit("Boreas", "M", 500)));
        assertFalse(school.canHost(new Elf("Pippin", "M", 120)));
        assertFalse(school.canHost(new Lycanthrope("Fenrir", "M", 30)));
    }

    // [8] : Vérifie que l'enclos n'accueille que les créatures
    @Test
    public void testEnclosureCanHost() {
        Enclosure enclosure = new Enclosure("Enclos des Rennes", 300.0, 10);
        assertTrue(enclosure.isOpen());
        assertTrue(enclosure.canHost(new Reindeer("Rudolph", "M", 5)));
        assertTrue(enclosure.canHost(new Snowman("Olaf", "M", 1)));
        assertTrue(enclosure.canHost(new Lycanthrope("Fenrir", "M", 30)));
        assertTrue(enclosure.canHost(new NorthSpirit("Boreas", "M", 500)));
        assertFalse(enclosure.canHost(new Elf("Pippin", "M", 120)));
    }

    // [9] : Vérifie que le chalet dortoir accueille les humanoïdes et les lycanthropes s'il n'est pas vide
    @Test
    public void testDormitoryChaletCanHost() {
        DormitoryChalet dormitory = new DormitoryChalet("Chalet du Nord", 100.0, 8);
        Elf elf = new Elf("Pippin", "M", 120);
        Lycanthrope lycan = new Lycanthrope("Fenrir", "M", 40);
        Reindeer reindeer = new Reindeer("Rudolph", "M", 5);

        assertFalse(dormitory.isOpen());
        assertFalse(dormitory.canHost(lycan));
        assertFalse(dormitory.canHost(reindeer));
        assertTrue(dormitory.canHost(elf));

        assertTrue(dormitory.addCharacter(elf));
        assertTrue(dormitory.canHost(lycan));
        assertTrue(dormitory.addCharacter(lycan));
        assertFalse(dormitory.canHost(reindeer));
    }

    // [10] : Vérifie l'unicité et les caractéristiques des bâtiments singletons
    @Test
    public void testSingletonBuildings() {
        SantaHouse house1 = SantaHouse.getInstance();
        SantaHouse house2 = SantaHouse.getInstance();
        assertSame(house1, house2);
        assertEquals("Maison du Père Noël", house1.getName());
        assertEquals(350.0, house1.getArea());
        assertEquals(0, house1.getMaxCapacity());
        assertFalse(house1.canHost(new Elf("Pippin", "M", 120)));
        assertFalse(house1.addCharacter(new Elf("Pippin", "M", 120)));

        ClockTower tower1 = ClockTower.getInstance();
        ClockTower tower2 = ClockTower.getInstance();
        assertSame(tower1, tower2);
        assertEquals("Tour de l'horloge", tower1.getName());
        assertEquals(36.0, tower1.getArea());
        assertEquals(0, tower1.getMaxCapacity());
        assertFalse(tower1.canHost(new Elf("Pippin", "M", 120)));
        assertFalse(tower1.addCharacter(new Elf("Pippin", "M", 120)));
    }
}
