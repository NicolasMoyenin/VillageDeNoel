package village.characters.creatures;

import org.junit.jupiter.api.Test;
import village.lycanthropes.Howl;
import village.lycanthropes.Pack;
import village.model.AgeCategory;
import village.model.DominationRank;
import village.model.HowlType;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class LycanthropeTest {

    // [1] : Vérifie la détermination de la catégorie d'âge selon l'âge
    @Test
    public void testDetermineAgeCategory() {
        assertEquals(AgeCategory.YOUNG, Lycanthrope.determineAgeCategory(10));
        assertEquals(AgeCategory.YOUNG, Lycanthrope.determineAgeCategory(17));
        assertEquals(AgeCategory.ADULT, Lycanthrope.determineAgeCategory(18));
        assertEquals(AgeCategory.ADULT, Lycanthrope.determineAgeCategory(40));
        assertEquals(AgeCategory.ADULT, Lycanthrope.determineAgeCategory(60));
        assertEquals(AgeCategory.OLD, Lycanthrope.determineAgeCategory(61));
    }

    // [2] : Vérifie le constructeur par défaut et le calcul du niveau selon l'âge, le rang et la domination
    @Test
    public void testDefaultConstructorAndCalculateLevel() {
        Lycanthrope young = new Lycanthrope("Cub", "M", 10);
        assertEquals(AgeCategory.YOUNG, young.getAgeCategory());
        assertEquals(50, young.getStrength());
        assertEquals(1.2, young.getImpetuosityFactor());
        assertNull(young.getRank());
        assertNull(young.getPack());
        assertEquals(50.0, young.calculateLevel());

        Lycanthrope adult = new Lycanthrope("Fenrir", "M", 35, AgeCategory.ADULT, 80, 1.3);
        assertEquals(100.0, adult.calculateLevel());

        adult.setRank(DominationRank.ALPHA);
        assertEquals(150.0, adult.calculateLevel());

        adult.modifyDominationFactor(5);
        assertEquals(155.0, adult.calculateLevel());

        Lycanthrope old = new Lycanthrope("Elder", "F", 70, AgeCategory.OLD, 40, 1.0);
        assertEquals(50.0, old.calculateLevel());
    }

    // [3] : Vérifie l'action fantastique, l'émission de hurlement et l'affichage du lycanthrope
    @Test
    public void testActFantasticallyAndHowl() {
        Lycanthrope lycan = new Lycanthrope("Fenrir", "M", 35);
        lycan.actFantastically();
        assertEquals(53, lycan.getChristmasMagic());

        Howl howl = lycan.howl(HowlType.BELONGING);
        assertSame(lycan, howl.getEmitter());
        assertEquals(HowlType.BELONGING, howl.getType());

        assertDoesNotThrow(lycan::makeSound);
        assertDoesNotThrow(lycan::displayCharacteristics);
    }

    // [4] : Vérifie la réussite et l'échec d'une tentative de domination avec échange de rang
    @Test
    public void testAttemptDominationSuccessAndFailure() {
        Lycanthrope strong = new Lycanthrope("Fenrir", "M", 35, AgeCategory.ADULT, 90, 1.5);
        strong.setRank(DominationRank.BETA);
        Lycanthrope weak = new Lycanthrope("Brog", "M", 25, AgeCategory.ADULT, 50, 1.0);
        weak.setRank(DominationRank.GAMMA);

        strong.attemptDomination(weak);
        assertEquals(DominationRank.GAMMA, strong.getRank());
        assertEquals(DominationRank.BETA, weak.getRank());
        assertEquals(1, strong.getDominationFactor());
        assertEquals(-1, weak.getDominationFactor());

        Lycanthrope challenger = new Lycanthrope("Challenger", "M", 25, AgeCategory.ADULT, 60, 1.5);
        challenger.setRank(DominationRank.DELTA);
        Lycanthrope leader = new Lycanthrope("Leader", "M", 35, AgeCategory.ADULT, 80, 1.2);
        leader.setRank(DominationRank.ALPHA);

        challenger.attemptDomination(leader);
        assertEquals(DominationRank.DELTA, challenger.getRank());
        assertEquals(DominationRank.ALPHA, leader.getRank());
        assertEquals(-1, challenger.getDominationFactor());
    }

    // [5] : Vérifie qu'une tentative de domination ignore une femelle alpha ou une cible invalide
    @Test
    public void testAttemptDominationIgnoresAlphaFemaleAndInvalidTargets() {
        Lycanthrope male = new Lycanthrope("Fenrir", "M", 35, AgeCategory.ADULT, 90, 1.5);
        male.setRank(DominationRank.BETA);
        Lycanthrope alphaFemale = new Lycanthrope("Luna", "F", 30, AgeCategory.ADULT, 40, 1.0);
        alphaFemale.setRank(DominationRank.ALPHA);

        male.attemptDomination(alphaFemale);
        assertEquals(DominationRank.BETA, male.getRank());
        assertEquals(DominationRank.ALPHA, alphaFemale.getRank());
        assertEquals(0, male.getDominationFactor());

        male.attemptDomination(null);
        male.attemptDomination(male);
        assertEquals(0, male.getDominationFactor());
    }

    // [6] : Vérifie la réception d'un hurlement et le départ d'une meute
    @Test
    public void testLeavePackAndHearHowl() {
        Lycanthrope l1 = new Lycanthrope("Fenrir", "M", 35, AgeCategory.ADULT, 80, 1.3);
        Lycanthrope l2 = new Lycanthrope("Luna", "F", 30, AgeCategory.ADULT, 70, 1.1);
        Pack pack = new Pack("Crocs du Nord", List.of(l1, l2));

        assertSame(pack, l1.getPack());
        Howl howl = l1.howl(HowlType.BELONGING);
        assertDoesNotThrow(() -> l2.hearHowl(howl));

        l1.leavePack();
        assertNull(l1.getPack());
        assertNull(l1.getRank());
        assertFalse(pack.getMembers().contains(l1));
    }
}
