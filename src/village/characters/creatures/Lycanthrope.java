package village.characters.creatures;

import village.interfaces.FantasticBeing;
import village.characters.Creature;
import java.util.Random;
import village.lycanthropes.Howl;
import village.model.AgeCategory;
import village.model.DominationRank;
import village.model.HowlType;
import village.lycanthropes.Pack;

/**
 * Définit un lycanthrope, créature fantastique capable de hurler et de vivre en meute.
 *
 * @author Nicolas & Aurèle
 */
public class Lycanthrope extends Creature implements FantasticBeing {
    private AgeCategory ageCategory;
    private int strength;
    private int dominationFactor;
    private DominationRank rank; //null si solitaire
    private double impetuosityFactor;
    private Pack pack;         //null si solitaire

    /**
     * Constructeur par défaut de la classe Lycanthrope.
     *
     * @param name le nom du lycanthrope
     * @param gender le genre du lycanthrope
     * @param age l'âge du lycanthrope
     */
    public Lycanthrope(String name, String gender, int age) {
        this(name, gender, age, determineAgeCategory(age), 50, 1.2); //valeur par défaut, 50 = force de base, 1.2 = focteurImpetuosite
    }

    /**
     * Constructeur complet de la classe Lycanthrope.
     *
     * @param name le nom du lycanthrope
     * @param gender le genre du lycanthrope
     * @param age l'âge du lycanthrope
     * @param ageCategory la catégorie d'âge
     * @param strength la force du lycanthrope
     * @param impetuosityFactor le facteur d'impétuosité
     */
    public Lycanthrope(String name, String gender, int age, AgeCategory ageCategory, int strength, double impetuosityFactor) {
        super(name, gender, age);
        this.ageCategory = ageCategory;
        this.strength = strength;
        this.dominationFactor = 0;
        this.rank = null;
        this.impetuosityFactor = impetuosityFactor;
        this.pack = null;
    }

    /**
     * Détermine la catégorie d'âge en fonction de l'âge.
     *
     * @param age l'âge du lycanthrope
     * @return la catégorie d'âge correspondante
     */
    public static AgeCategory determineAgeCategory(int age) {
        if (age < 18) return AgeCategory.YOUNG;
        if (age > 60) return AgeCategory.OLD;
        return AgeCategory.ADULT;
    }

    /**
     * Effectue une action fantastique augmentant la magie de Noël.
     */
    @Override
    public void actFantastically() {
        System.out.println(getName() + " se lèche les babines.");
        modifyChristmasMagic(3);
    }

    /**
     * Émet un hurlement d'appartenance.
     */
    @Override
    public void makeSound() {
        System.out.println("*- AOUUUUUUH -*");
        howl(HowlType.BELONGING);
    }


    /**
     * Calcule le niveau global du lycanthrope.
     *
     * @return le niveau calculé
     */
    public double calculateLevel() {

        double ageBonus = 0.0;
        double rankBonus = 0.0;
        switch (this.getAgeCategory()) {
            case OLD:
                ageBonus = 10.0;
                break;
            case ADULT:
                ageBonus = 20.0;
                break;
            default:
                break;
        }
        if (rank != null) { rankBonus = (10 - rank.ordinal()) * 5; }
        return strength + dominationFactor + ageBonus + rankBonus;
    }

    /**
     * Affiche les caractéristiques du lycanthrope.
     */
    public void displayCharacteristics() {
        System.out.println("Nom : " + this.getName() + ", Sexe : " + this.getGender() + ", Force : " + this.getStrength() + ", Facteur de Domination : " + this.getDominationFactor() + ", Rang : ");
        if (this.getRank() == null) {
            System.out.print("Solitaire");
        } else {
            System.out.print(this.getRank());
        }
        System.out.print(", Niveau : " + this.calculateLevel() + ", Meute : " + this.getPack());
    }

    /**
     * Émet un hurlement d'un type donné.
     *
     * @param type le type de hurlement
     * @return le hurlement créé
     */
    public Howl howl(HowlType type) {
        Howl h = new Howl(this, type);
        h.displayCharacteristics();
        return h;
    }

    /**
     * Réagit à un hurlement entendu.
     *
     * @param h le hurlement entendu
     */
    public void hearHowl(Howl h) {
        if (this.isAlive() && !this.isResting() && h != null && h.getEmitter() != this) {
            System.out.println(this.getName() + " à entendu le hurlement.");
            if (h.getType() == HowlType.BELONGING && this.getPack() != null
                    && this.getPack() == h.getEmitter().getPack()) // Pour ne pas que le loup réponde aux hurlements d'une autre meute
            {
                howl(HowlType.BELONGING);
            }
        }
    }

    /**
     * Tente de dominer un autre lycanthrope.
     *
     * @param target le lycanthrope ciblé
     */
    public void attemptDomination(Lycanthrope target) {
        if (target == null || target == this) return; //securité
        boolean isAlphaFemale = target.getRank() == DominationRank.ALPHA && "F".equals(target.getGender());
        if (target != null && target != this && !isAlphaFemale && (this.strength * this.impetuosityFactor) >= target.getStrength()) {
            if (this.calculateLevel() > target.calculateLevel() || target.getRank() == DominationRank.OMEGA) {
                System.out.println("Domination réussie ! ");
                this.howl(HowlType.DOMINATION);
                target.howl(HowlType.SUBMISSION);
                this.dominationFactor++;
                target.dominationFactor--;

                //echange de rang
                DominationRank temp = this.getRank();
                this.setRank(target.getRank());
                target.setRank(temp);
            } else {
                System.out.println("Échec !");
                target.howl(HowlType.AGGRESSION);
                this.dominationFactor--;
            }
        }

    }

    /**
     * Fait quitter sa meute au lycanthrope.
     */
    public void leavePack() {
        if (this.pack != null) {
            pack.removeLycanthrope(this);
            this.pack = null;
            this.rank = null;
        }
    }

    /**
     * Tente de transformer le lycanthrope en humain.
     */
    public void transformToHuman() {
        System.out.println(getName() + " se transforme en humain !");
        Random die = new Random();
        if (die.nextInt(99) < (calculateLevel()) / 2) {
            leavePack();
            setAlive(false);
        }
    }

    // Getters et Setters
    /**
     * Retourne la catégorie d'âge.
     *
     * @return la catégorie d'âge
     */
    public AgeCategory getAgeCategory() { return ageCategory; }
    /**
     * Définit la catégorie d'âge.
     *
     * @param ageCategory la nouvelle catégorie d'âge
     */
    public void setAgeCategory(AgeCategory ageCategory) { this.ageCategory = ageCategory; }
    /**
     * Retourne la force du lycanthrope.
     *
     * @return la force
     */
    public int getStrength() { return strength; }
    /**
     * Définit la force du lycanthrope.
     *
     * @param strength la nouvelle force
     */
    public void setStrength(int strength) { this.strength = strength; }
    /**
     * Retourne le facteur de domination.
     *
     * @return le facteur de domination
     */
    public int getDominationFactor() { return dominationFactor; }
    /**
     * Modifie le facteur de domination.
     *
     * @param delta la variation du facteur de domination
     */
    public void modifyDominationFactor(int delta) { this.dominationFactor += delta; }
    /**
     * Retourne le rang de domination.
     *
     * @return le rang de domination
     */
    public DominationRank getRank() { return rank; }
    /**
     * Définit le rang de domination.
     *
     * @param rank le nouveau rang
     */
    public void setRank(DominationRank rank) { this.rank = rank; }
    /**
     * Retourne le facteur d'impétuosité.
     *
     * @return le facteur d'impétuosité
     */
    public double getImpetuosityFactor() { return impetuosityFactor; }
    /**
     * Retourne la meute du lycanthrope.
     *
     * @return la meute
     */
    public Pack getPack() { return pack; }
    /**
     * Définit la meute du lycanthrope.
     *
     * @param pack la nouvelle meute
     */
    public void setPack(Pack pack) { this.pack = pack; }
}
