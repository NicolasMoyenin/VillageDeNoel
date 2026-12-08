package village.characters.humanoids;

import org.junit.jupiter.api.Test;
import village.characters.Character;
import village.characters.creatures.Reindeer;
import village.model.Food;
import village.model.Prank;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ElfTest {

    // [1] : Vérifie l'état initial et les méthodes communes d'un personnage
    @Test
    public void testInitialStateAndCharacterMethods() {
        Elf elf = new Elf("Pippin", "M", 120);

        assertEquals("Pippin", elf.getName());
        assertEquals("M", elf.getGender());
        assertEquals(120, elf.getAge());
        assertEquals(0, elf.getHunger());
        assertEquals(0, elf.getFatigue());
        assertFalse(elf.isResting());
        assertEquals(50, elf.getChristmasMagic());
        assertTrue(elf.isAlive());
        assertFalse(elf.isNoisy());
        assertFalse(elf.isAtWork());
        assertEquals("Pippin", elf.toString());

        elf.modifyHunger(30);
        assertEquals(30, elf.getHunger());
        elf.eat(Food.COOKIE);
        assertEquals(15, elf.getHunger());
        elf.eat(Food.MARSHMALLOW);
        assertEquals(0, elf.getHunger());

        elf.modifyHunger(20);
        elf.changeRestState(true);
        assertTrue(elf.isResting());
        elf.eat(Food.COOKIE);
        assertEquals(20, elf.getHunger());

        elf.changeRestState(false);
        elf.eat(null);
        assertEquals(20, elf.getHunger());

        elf.modifyFatigue(10);
        assertEquals(10, elf.getFatigue());
        elf.modifyFatigue(-50);
        assertEquals(0, elf.getFatigue());

        elf.modifyChristmasMagic(-100);
        assertEquals(0, elf.getChristmasMagic());
    }

    // [2] : Vérifie que le travail, le divertissement et l'action fantastique augmentent la magie du lutin
    @Test
    public void testWorkEntertainAndActFantastically() {
        Elf elf = new Elf("Trixie", "F", 95);

        elf.work();
        assertEquals(55, elf.getChristmasMagic());

        elf.entertain();
        assertEquals(58, elf.getChristmasMagic());

        elf.actFantastically();
        assertEquals(61, elf.getChristmasMagic());
    }

    // [3] : Vérifie l'effet d'une farce sur les humanoïdes et les créatures selon le mode farceur
    @Test
    public void testPlayPrank() {
        Elf prankster = new Elf("Pippin", "M", 120);
        Elf freeElf = new Elf("Trixie", "F", 95);
        Elf workingElf = new Elf("Bobo", "M", 80);
        workingElf.setAtWork(true);
        Reindeer reindeer = new Reindeer("Rudolph", "M", 5);

        List<Character> witnesses = List.of(freeElf, workingElf, reindeer);

        prankster.playPrank(Prank.MAGIC_MILK, witnesses);
        assertEquals(50, freeElf.getChristmasMagic());
        assertEquals(50, workingElf.getChristmasMagic());
        assertEquals(50, reindeer.getChristmasMagic());

        prankster.setPrankster(true);
        prankster.playPrank(Prank.SOCK_SOUP, witnesses);
        assertEquals(52, freeElf.getChristmasMagic());
        assertEquals(50, workingElf.getChristmasMagic());
        assertEquals(48, reindeer.getChristmasMagic());
    }
}
