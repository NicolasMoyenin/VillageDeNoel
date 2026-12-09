package village.lycanthropes;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import village.model.AgeCategory;
import village.model.HowlType;
import village.characters.creatures.Lycanthrope;

/**
 * Définit la classe Colony, qui gère les meutes et les lycanthropes solitaires d'une colonie.
 *
 * @author Nicolas & Aurèle
 */
public class Colony {

    private List<Pack> packs;
    private List<Lycanthrope> solitaries;
    private boolean matingSeason;

    /**
     * Constructeur de la classe Colony.
     */
    public Colony() {
        this.packs = new ArrayList<>();
        this.solitaries = new ArrayList<>();
        this.matingSeason = false;
    }

    /**
     * Ajoute une meute à la colonie.
     *
     * @param p la meute à ajouter
     */
    public void addPack(Pack p) {
        if (p != null && !packs.contains(p)) {
            packs.add(p);
        }
    }

    /**
     * Ajoute un lycanthrope solitaire à la colonie.
     *
     * @param l le lycanthrope solitaire à ajouter
     */
    public void addLoneWolf(Lycanthrope l) {
        if (l != null && l.getPack() == null && !solitaries.contains(l)) {
            solitaries.add(l);
        }
    }

    /**
     * Affiche tous les lycanthropes de la colonie.
     */
    public void displayAllLycanthropes() {
        System.out.println("\n================ ÉTAT DE LA COLONIE ================");
        for (Pack p : packs) {
            p.displayCharacteristics();
        }
        System.out.println("\n--- Solitaires (" + solitaries.size() + ") ---");
        for (Lycanthrope s : solitaries) {
            s.displayCharacteristics();
            System.out.println();
        }
    }

    /**
     * Vérifie si un couple de solitaires peut former une nouvelle meute.
     */
    public void checkNewPackCreation() {
        Lycanthrope solitaryMale = null;
        Lycanthrope solitaryFemale = null;

        for (Lycanthrope s : solitaries) {
            if ("M".equals(s.getGender()) && solitaryMale == null) solitaryMale = s;
            if ("F".equals(s.getGender()) && solitaryFemale == null) solitaryFemale = s;
        }

        if (solitaryMale != null && solitaryFemale != null) {
            List<Lycanthrope> founders = new ArrayList<>();
            founders.add(solitaryMale);
            founders.add(solitaryFemale);
            Pack newPack = new Pack("Meute_" + (packs.size() + 1), founders);
            packs.add(newPack);
            solitaries.remove(solitaryMale);
            solitaries.remove(solitaryFemale);
            System.out.println("\n>>> Une nouvelle meute a été créée : " + newPack.getName() + " avec " + solitaryMale.getName() + " et " + solitaryFemale.getName() + " comme fondateurs. <<<");
        }
    }

    /**
     * Simule un intervalle de temps dans la colonie.
     */
    public void passTimeInterval() {
        Random random = new Random();
        matingSeason = random.nextBoolean();
        System.out.println("\n>>> Nouvel intervalle dans la colonie (Saison des amours : " + matingSeason + ") <<<");

        checkNewPackCreation();

        for (Pack p : packs) {
            if (matingSeason) {
                p.startReproduction();
            }

            List<Lycanthrope> members = new ArrayList<>(p.getMembers());
            if (members.size() >= 2) {
                Lycanthrope aggressor = members.get(random.nextInt(members.size()));
                Lycanthrope target = members.get(random.nextInt(members.size()));
                aggressor.attemptDomination(target);
            }

            p.decreaseRanksNaturally();
            p.declareOmegas();

            for (Lycanthrope l : new ArrayList<>(p.getMembers())) {
                if (random.nextInt(100) < 20) {
                    if (l.getAgeCategory() == AgeCategory.YOUNG) l.setAgeCategory(AgeCategory.ADULT);
                    else if (l.getAgeCategory() == AgeCategory.ADULT) l.setAgeCategory(AgeCategory.OLD);
                }

                if (random.nextInt(100) < 25) {
                    Howl h = l.howl(HowlType.BELONGING);
                    for (Lycanthrope other : p.getMembers()) {
                        other.hearHowl(h);
                    }
                }

                if (random.nextInt(100) < 10) {
                    l.transformToHuman();
                }
            }
        }
    }

    /**
     * Point d'entrée pour tester la colonie de lycanthropes.
     *
     * @param args les arguments de la ligne de commande
     */
    public static void main(String[] args) {
        Colony colony = new Colony();

        Lycanthrope l1 = new Lycanthrope("Fenrir", "M", 35, AgeCategory.ADULT, 80, 1.3);
        Lycanthrope l2 = new Lycanthrope("Luna", "F", 30, AgeCategory.ADULT, 70, 1.1);
        Lycanthrope l3 = new Lycanthrope("Brog", "M", 25, AgeCategory.ADULT, 55, 1.4);
        Lycanthrope l4 = new Lycanthrope("Nyx", "F", 12, AgeCategory.YOUNG, 25, 1.0);

        List<Lycanthrope> founders = List.of(l1, l2, l3, l4);
        Pack northPack = new Pack("Crocs du Nord", founders);
        colony.addPack(northPack);

        colony.addLoneWolf(new Lycanthrope("Shadow", "M", 28, AgeCategory.ADULT, 65, 1.2));
        colony.addLoneWolf(new Lycanthrope("Freya", "F", 26, AgeCategory.ADULT, 60, 1.1));

        for (int turn = 1; turn <= 3; turn++) {
            colony.displayAllLycanthropes();
            colony.passTimeInterval();
        }
    }
}
