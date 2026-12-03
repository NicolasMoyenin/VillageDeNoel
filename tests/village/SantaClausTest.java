package village;

import org.junit.jupiter.api.Test;
import village.buildings.Building;
import village.buildings.DormitoryChalet;
import village.buildings.Enclosure;
import village.buildings.Workshop;
import village.characters.humanoids.Elf;
import village.model.CleanlinessState;

import java.util.List;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

public class SantaClausTest {

    // [1] : Vérifie que le Père Noël est bien un singleton
    @Test
    public void testSingleton() {
        SantaClaus s1 = SantaClaus.getInstance();
        SantaClaus s2 = SantaClaus.getInstance();
        assertNotNull(s1);
        assertSame(s1, s2);
    }

    // [2] : Vérifie l'examen et la demande d'entretien d'un bâtiment
    @Test
    public void testExamineAndMaintenance() {
        SantaClaus santa = SantaClaus.getInstance();
        Workshop workshop = new Workshop("Atelier", 100.0, 5);
        workshop.setCleanlinessState(CleanlinessState.BAD);

        assertDoesNotThrow(() -> santa.examineBuilding(null));
        assertDoesNotThrow(() -> santa.examineBuilding(workshop));
        assertDoesNotThrow(() -> santa.requestMaintenance(null));

        santa.requestMaintenance(workshop);
        assertEquals(CleanlinessState.GOOD, workshop.getCleanlinessState());
    }

    // [3] : Vérifie le transfert d'un personnage entre bâtiments et les cas d'échec
    @Test
    public void testTransferCharacter() {
        SantaClaus santa = SantaClaus.getInstance();
        Workshop workshop = new Workshop("Atelier", 100.0, 2);
        DormitoryChalet dormitory = new DormitoryChalet("Chalet", 80.0, 1);
        Enclosure enclosure = new Enclosure("Enclos", 200.0, 5);
        Elf elf1 = new Elf("Pippin", "M", 120);
        Elf elf2 = new Elf("Trixie", "F", 95);

        assertFalse(santa.transferCharacter(null, workshop, dormitory));
        assertFalse(santa.transferCharacter(elf1, null, dormitory));
        assertFalse(santa.transferCharacter(elf1, workshop, null));
        assertFalse(santa.transferCharacter(elf1, workshop, dormitory));

        workshop.addCharacter(elf1);
        workshop.addCharacter(elf2);

        assertFalse(santa.transferCharacter(elf1, workshop, enclosure));
        assertTrue(santa.transferCharacter(elf1, workshop, dormitory));
        assertFalse(workshop.getPresentCharacters().contains(elf1));
        assertTrue(dormitory.getPresentCharacters().contains(elf1));

        assertFalse(santa.transferCharacter(elf2, workshop, dormitory));
        assertTrue(workshop.getPresentCharacters().contains(elf2));
    }

    // [4] : Vérifie le déroulement d'un tour du Père Noël via le menu interactif
    @Test
    public void testPlayTurn() {
        SantaClaus santa = SantaClaus.getInstance();
        Workshop workshop = new Workshop("Atelier", 100.0, 5);
        DormitoryChalet dormitory = new DormitoryChalet("Chalet", 80.0, 5);
        workshop.setCleanlinessState(CleanlinessState.BAD);
        Elf elf = new Elf("Pippin", "M", 120);
        workshop.addCharacter(elf);

        List<Building> buildings = List.of(workshop, dormitory);
        Scanner scanner = new Scanner("2 0 3 0 0 1 0\n");

        santa.playTurn(buildings, 3, scanner);

        assertEquals(CleanlinessState.GOOD, workshop.getCleanlinessState());
        assertFalse(workshop.getPresentCharacters().contains(elf));
        assertTrue(dormitory.getPresentCharacters().contains(elf));
    }
}
