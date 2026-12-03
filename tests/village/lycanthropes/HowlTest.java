package village.lycanthropes;

import org.junit.jupiter.api.Test;
import village.characters.creatures.Lycanthrope;
import village.model.HowlType;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class HowlTest {

    // [1] : Vérifie les propriétés et l'affichage d'un hurlement pour un solitaire puis un membre de meute
    @Test
    public void testHowlSolitaryAndInPack() {
        Lycanthrope solitary = new Lycanthrope("Shadow", "M", 28);
        Howl solitaryHowl = new Howl(solitary, HowlType.AGGRESSION);

        assertSame(solitary, solitaryHowl.getEmitter());
        assertEquals(HowlType.AGGRESSION, solitaryHowl.getType());
        assertDoesNotThrow(solitaryHowl::displayCharacteristics);

        Pack pack = new Pack("Crocs du Nord", List.of(solitary));
        Howl packHowl = new Howl(solitary, HowlType.BELONGING);
        assertSame(pack, solitary.getPack());
        assertDoesNotThrow(packHowl::displayCharacteristics);
    }
}
