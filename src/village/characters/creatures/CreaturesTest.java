package village.characters.creatures;

import org.junit.jupiter.api.Test;
import village.characters.Character;
import village.characters.creatures.Lycanthrope;
import village.characters.creatures.NorthSpirit;
import village.characters.creatures.Reindeer;
import village.characters.humanoids.Elf;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class CreaturesTest {

    // [1] : Vérifie l'action fantastique et le son de l'esprit du nord
    @Test
    public void testNorthSpirit() {
        NorthSpirit spirit = new NorthSpirit("Boreas", "M", 500);
        assertEquals("Boreas", spirit.getName());
        assertEquals(50, spirit.getChristmasMagic());

        spirit.actFantastically();
        assertEquals(53, spirit.getChristmasMagic());

        assertDoesNotThrow(spirit::makeSound);
    }

    // [2] : Vérifie les caractéristiques de base et le son du renne
    @Test
    public void testReindeer() {
        Reindeer reindeer = new Reindeer("Rudolph", "M", 5);
        assertEquals("Rudolph", reindeer.getName());
        assertEquals(50, reindeer.getChristmasMagic());
        assertDoesNotThrow(reindeer::makeSound);
    }

    // [3] : Vérifie qu'une rencontre funèbre sur une cible déjà morte n'a aucun effet
    @Test
    public void testFatalEncounterDeadTargetDoesNothing() {
        Lycanthrope lycan = new Lycanthrope("Fenrir", "M", 40);
        Elf target = new Elf("Pippin", "M", 120);
        Elf witness = new Elf("Trixie", "F", 95);
        target.setAlive(false);

        lycan.fatalEncounter(target, List.of(target, witness));
        assertEquals(50, witness.getChristmasMagic());
    }

    // [4] : Vérifie la cohérence de la perte de magie des témoins lors d'une rencontre funèbre
    @Test
    public void testFatalEncounterConsistency() {
        Lycanthrope lycan = new Lycanthrope("Fenrir", "M", 40);
        Elf target = new Elf("Pippin", "M", 120);
        target.changeRestState(true);
        Elf witness = new Elf("Trixie", "F", 95);
        Reindeer creatureWitness = new Reindeer("Rudolph", "M", 5);
        List<Character> witnesses = List.of(target, witness, creatureWitness);

        lycan.fatalEncounter(target, witnesses);

        if (!target.isAlive()) {
            assertEquals(20, witness.getChristmasMagic());
        } else {
            assertEquals(50, witness.getChristmasMagic());
        }
        assertEquals(50, creatureWitness.getChristmasMagic());
    }
}
