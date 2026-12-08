package village.lycanthropes;

import org.junit.jupiter.api.Test;
import village.characters.creatures.Lycanthrope;
import village.model.AgeCategory;
import village.model.DominationRank;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class PackTest {

    // [1] : Vérifie la création de la hiérarchie et la désignation du couple alpha
    @Test
    public void testCreateHierarchyAndAlphaCouple() {
        Lycanthrope strongMale = new Lycanthrope("Fenrir", "M", 35, AgeCategory.ADULT, 80, 1.3);
        Lycanthrope weakMale = new Lycanthrope("Brog", "M", 25, AgeCategory.ADULT, 55, 1.2);
        Lycanthrope strongFemale = new Lycanthrope("Luna", "F", 30, AgeCategory.ADULT, 70, 1.1);
        Lycanthrope youngFemale = new Lycanthrope("Nyx", "F", 12, AgeCategory.YOUNG, 25, 1.0);

        Pack pack = new Pack("Crocs du Nord", List.of(strongMale, weakMale, strongFemale, youngFemale));

        assertEquals("Crocs du Nord", pack.getName());
        assertEquals(4, pack.getMembers().size());
        assertNotNull(pack.getAlphaCouple());
        assertSame(strongMale, pack.getAlphaCouple().getMale());
        assertSame(strongFemale, pack.getAlphaCouple().getFemale());
        assertEquals(DominationRank.ALPHA, strongMale.getRank());
        assertEquals(DominationRank.ALPHA, strongFemale.getRank());
        assertEquals(DominationRank.BETA, weakMale.getRank());
        assertEquals(DominationRank.BETA, youngFemale.getRank());
    }

    // [2] : Vérifie l'ajout et le retrait d'un lycanthrope dans une meute
    @Test
    public void testAddAndRemoveLycanthrope() {
        Lycanthrope male = new Lycanthrope("Fenrir", "M", 35, AgeCategory.ADULT, 80, 1.3);
        Pack pack = new Pack("Meute Test", List.of(male));
        Lycanthrope newcomer = new Lycanthrope("Shadow", "M", 28, AgeCategory.ADULT, 60, 1.2);

        pack.addLycanthrope(newcomer);
        pack.addLycanthrope(newcomer);
        pack.addLycanthrope(null);

        assertEquals(2, pack.getMembers().size());
        assertSame(pack, newcomer.getPack());
        assertEquals(DominationRank.BETA, newcomer.getRank());

        pack.removeLycanthrope(newcomer);
        assertEquals(1, pack.getMembers().size());
        assertNull(newcomer.getPack());
        assertNull(newcomer.getRank());
    }

    // [3] : Vérifie que la reproduction ajoute des louveteaux rattachés à la meute
    @Test
    public void testStartReproduction() {
        Lycanthrope male = new Lycanthrope("Fenrir", "M", 35, AgeCategory.ADULT, 80, 1.3);
        Lycanthrope female = new Lycanthrope("Luna", "F", 30, AgeCategory.ADULT, 70, 1.1);
        Pack pack = new Pack("Crocs du Nord", List.of(male, female));

        int before = pack.getMembers().size();
        pack.startReproduction();
        assertTrue(pack.getMembers().size() > before);
        for (Lycanthrope m : pack.getMembers()) {
            assertSame(pack, m.getPack());
        }
    }

    // [4] : Vérifie que les adultes non-alpha sous la force moyenne deviennent OMEGA
    @Test
    public void testDeclareOmegas() {
        Lycanthrope alphaMale = new Lycanthrope("Fenrir", "M", 35, AgeCategory.ADULT, 100, 1.3);
        Lycanthrope alphaFemale = new Lycanthrope("Luna", "F", 30, AgeCategory.ADULT, 90, 1.1);
        Lycanthrope weakAdult = new Lycanthrope("Brog", "M", 25, AgeCategory.ADULT, 20, 1.0);
        Lycanthrope young = new Lycanthrope("Nyx", "F", 10, AgeCategory.YOUNG, 10, 1.0);

        Pack pack = new Pack("Crocs du Nord", List.of(alphaMale, alphaFemale, weakAdult, young));
        pack.declareOmegas();

        assertEquals(DominationRank.ALPHA, alphaMale.getRank());
        assertEquals(DominationRank.ALPHA, alphaFemale.getRank());
        assertEquals(DominationRank.OMEGA, weakAdult.getRank());
        assertEquals(DominationRank.BETA, young.getRank());
    }

    // [5] : Vérifie la baisse naturelle de rang lorsqu'un membre a un faible facteur de domination
    @Test
    public void testDecreaseRanksNaturally() {
        Lycanthrope alphaMale = new Lycanthrope("Fenrir", "M", 35, AgeCategory.ADULT, 90, 1.3);
        Lycanthrope beta1 = new Lycanthrope("Brog", "M", 25, AgeCategory.ADULT, 60, 1.0);
        Lycanthrope beta2 = new Lycanthrope("Krag", "M", 26, AgeCategory.ADULT, 60, 1.0);
        beta1.modifyDominationFactor(-5);

        Pack pack = new Pack("Crocs du Nord", List.of(alphaMale, beta1, beta2));
        pack.decreaseRanksNaturally();

        assertEquals(DominationRank.GAMMA, beta1.getRank());
        assertEquals(DominationRank.BETA, beta2.getRank());
    }
}
