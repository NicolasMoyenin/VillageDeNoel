package village.lycanthropes;

import org.junit.jupiter.api.Test;
import village.characters.creatures.Lycanthrope;
import village.model.AgeCategory;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ColonyTest {

    // [1] : Vérifie la création automatique d'une nouvelle meute avec un mâle et une femelle solitaires
    @Test
    public void testCheckNewPackCreation() {
        Colony colony = new Colony();
        Lycanthrope male = new Lycanthrope("Shadow", "M", 28, AgeCategory.ADULT, 65, 1.2);
        Lycanthrope female = new Lycanthrope("Freya", "F", 26, AgeCategory.ADULT, 60, 1.1);

        colony.addSolitary(male);
        colony.checkNewPackCreation();
        assertNull(male.getPack());

        colony.addSolitary(female);
        colony.checkNewPackCreation();

        assertNotNull(male.getPack());
        assertSame(male.getPack(), female.getPack());
        assertEquals("Meute_1", male.getPack().getName());
    }

    // [2] : Vérifie qu'un lycanthrope déjà dans une meute n'est pas ajouté comme solitaire
    @Test
    public void testAddSolitaryRejectsPackMember() {
        Lycanthrope l1 = new Lycanthrope("Fenrir", "M", 35, AgeCategory.ADULT, 80, 1.3);
        Pack pack = new Pack("Crocs du Nord", List.of(l1));
        Colony colony = new Colony();
        colony.addPack(pack);
        colony.addSolitary(l1);

        assertSame(pack, l1.getPack());
    }

    // [3] : Vérifie l'affichage et le déroulement d'un intervalle de temps dans la colonie
    @Test
    public void testPassTimeIntervalAndDisplay() {
        Colony colony = new Colony();
        Lycanthrope l1 = new Lycanthrope("Fenrir", "M", 35, AgeCategory.ADULT, 80, 1.3);
        Lycanthrope l2 = new Lycanthrope("Luna", "F", 30, AgeCategory.ADULT, 70, 1.1);
        Pack pack = new Pack("Crocs du Nord", List.of(l1, l2));
        colony.addPack(pack);
        colony.addSolitary(new Lycanthrope("Shadow", "M", 28, AgeCategory.ADULT, 65, 1.2));

        assertDoesNotThrow(colony::displayAllLycanthropes);
        assertDoesNotThrow(colony::passTimeInterval);
    }
}
