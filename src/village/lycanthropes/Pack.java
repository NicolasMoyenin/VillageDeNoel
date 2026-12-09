package village.lycanthropes;

import java.util.ArrayList;
import java.util.List;
import village.model.AgeCategory;
import village.model.DominationRank;
import village.characters.creatures.Lycanthrope;

/**
 * Définit la classe Pack, représentant une meute de lycanthropes et sa hiérarchie.
 *
 * @author Nicolas & Aurèle
 */
public class Pack {

    private String name;
    private AlphaCouple alphaCouple;
    private List<Lycanthrope> members;

    /**
     * Constructeur de la classe Pack.
     *
     * @param name le nom de la meute
     * @param founders la liste des lycanthropes fondateurs
     */
    public Pack(String name, List<Lycanthrope> founders) {
        this.name = name;
        this.members = new ArrayList<>();
        createHierarchy(founders);
    }

    /**
     * Crée la hiérarchie initiale de la meute.
     *
     * @param group le groupe de lycanthropes à intégrer
     */
    public void createHierarchy(List<Lycanthrope> group) {
        if (group == null) return;
        for (Lycanthrope l : group) {
            addLycanthrope(l);
        }
        Lycanthrope bestMale = null;
        for (Lycanthrope l : members) {
            if (l.getAgeCategory() == AgeCategory.ADULT && l.getGender() == "M") {
                if (bestMale == null || l.getStrength() > bestMale.getStrength()) {
                    bestMale = l;
                }
            }
        }
        if (bestMale != null) {
            formAlphaCouple(bestMale, DominationRank.BETA);
        }
    }

    /**
     * Forme un nouveau couple alpha autour d'un mâle alpha.
     *
     * @param newAlphaMale le nouveau mâle alpha
     * @param oldMaleRank l'ancien rang attribué à l'ancienne femelle alpha
     */
    public void formAlphaCouple(Lycanthrope newAlphaMale, DominationRank oldMaleRank) {
        if (newAlphaMale == null) return;

        if (alphaCouple != null && alphaCouple.getFemale() != null && alphaCouple.getFemale() != newAlphaMale) {
            alphaCouple.getFemale().setRank(oldMaleRank != null ? oldMaleRank : DominationRank.BETA);
        }

        newAlphaMale.setRank(DominationRank.ALPHA);

        //On fait pareil que dans creerHierarchie mais pour la femelle
        Lycanthrope bestFemale = null;
        for (Lycanthrope l : members) {
            if (l.getAgeCategory() == AgeCategory.ADULT && "F".equals(l.getGender())) {
                if (bestFemale == null || l.calculateLevel() > bestFemale.calculateLevel()) {
                    bestFemale = l;
                }
            }
        }

        if (bestFemale != null) {
            bestFemale.setRank(DominationRank.ALPHA);
        }
        this.alphaCouple = new AlphaCouple(newAlphaMale, bestFemale);

    }

    /**
     * Lance la reproduction du couple alpha de la meute.
     */
    public void startReproduction() {
        if (alphaCouple == null) return;
        boolean hasBeta = false;
        for (Lycanthrope l : members) {
            if (l.getRank() == DominationRank.BETA) {
                hasBeta = true;
                break;
            }
        }
        List<Lycanthrope> cubs = alphaCouple.reproduce(hasBeta);
        for (Lycanthrope c : cubs) {
            c.setPack(this);
            members.add(c);
        }
        System.out.println("La meute " + name + " accueille " + cubs.size() + " nouveau(x) jeune(s) !");
    }

    /**
     * Déclare comme omégas les adultes les plus faibles de la meute.
     */
    public void declareOmegas() {
        if (members.isEmpty()) return;
        double strengthSum = 0;
        for (Lycanthrope l : members) {
            strengthSum += l.getStrength();
        }
        double average = strengthSum / members.size();

        for (Lycanthrope l : members) {
            if (l.getAgeCategory() == AgeCategory.ADULT && l.getRank() != DominationRank.ALPHA && l.getStrength() < average) {
                l.setRank(DominationRank.OMEGA);
            }
        }
    }

    /**
     * Diminue naturellement le rang des membres ayant un facteur de domination trop bas.
     */
    public void decreaseRanksNaturally() {
        DominationRank[] ranks = DominationRank.values();
        for (Lycanthrope l : members) {
            if (l.getDominationFactor() < -3 && l.getRank() != null && l.getRank() != DominationRank.OMEGA) {
                boolean otherMemberSameGender = false;
                for (Lycanthrope m : members) {
                    if (m != l && m.getGender() == l.getGender() && m.getRank() == l.getRank()) {
                        otherMemberSameGender = true;
                        break;
                    }
                }
                if (otherMemberSameGender) {
                    l.setRank(ranks[l.getRank().ordinal() + 1]);
                }
            }
        }
    }

    /**
     * Ajoute un lycanthrope à la meute.
     *
     * @param l le lycanthrope à ajouter
     */
    public void addLycanthrope(Lycanthrope l) {
        if (l != null && !members.contains(l)) {
            members.add(l);
            l.setPack(this);
            if (l.getRank() == null) {
                l.setRank(DominationRank.BETA);
            }
        }
    }

    /**
     * Retire un lycanthrope de la meute.
     *
     * @param l le lycanthrope à retirer
     */
    public void removeLycanthrope(Lycanthrope l) {
        if (members.remove(l)) {
            l.setPack(null);
            l.setRank(null);
        }
    }

    /**
     * Affiche les caractéristiques de la meute et de ses membres.
     */
    public void displayCharacteristics() {
        System.out.println("\n=== Meute : " + name + " (" + members.size() + " membres) ===");
        if (alphaCouple != null) alphaCouple.displayCharacteristics();
        for (Lycanthrope l : members) {
            l.displayCharacteristics();
            System.out.println();
        }
    }

    /**
     * Retourne le nom de la meute.
     *
     * @return le nom de la meute
     */
    public String getName() { return name; }

    /**
     * Retourne le couple alpha de la meute.
     *
     * @return le couple alpha
     */
    public AlphaCouple getAlphaCouple() { return alphaCouple; }

    /**
     * Retourne la liste des membres de la meute.
     *
     * @return la liste des membres
     */
    public List<Lycanthrope> getMembers() { return members; }
}
