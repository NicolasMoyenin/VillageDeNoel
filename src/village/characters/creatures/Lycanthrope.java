package village.characters.creatures;

import village.interfaces.FantasticBeing;
import village.characters.Creature;
import java.util.Random;
import village.lycanthropes.Howl;
import village.model.AgeCategory;
import village.model.DominationRank;
import village.model.HowlType;
import village.lycanthropes.Pack;

public class Lycanthrope extends Creature implements FantasticBeing {
    private AgeCategory ageCategory;
    private int strength;
    private int dominationFactor;
    private DominationRank rank; //null si solitaire
    private double impetuosityFactor;
    private Pack pack;         //null si solitaire

    public Lycanthrope(String name, String gender, int age) {
        this(name, gender, age, determineAgeCategory(age), 50, 1.2); //valeur par défaut, 50 = force de base, 1.2 = focteurImpetuosite
    }

    public Lycanthrope(String name, String gender, int age, AgeCategory ageCategory, int strength, double impetuosityFactor) {
        super(name, gender, age);
        this.ageCategory = ageCategory;
        this.strength = strength;
        this.dominationFactor = 0;
        this.rank = null;
        this.impetuosityFactor = impetuosityFactor;
        this.pack = null;
    }

    public static AgeCategory determineAgeCategory(int age) {
        if (age < 18) return AgeCategory.YOUNG;
        if (age > 60) return AgeCategory.OLD;
        return AgeCategory.ADULT;
    }

    @Override
    public void actFantastically() {
        System.out.println(getName() + " se lèche les babines.");
        modifyChristmasMagic(3);
    }

    @Override
    public void makeSound() {
        System.out.println("*- AOUUUUUUH -*");
        howl(HowlType.BELONGING);
    }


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

    public void displayCharacteristics() {
        System.out.println("Nom : " + this.getName() + ", Sexe : " + this.getGender() + ", Force : " + this.getStrength() + ", Facteur de Domination : " + this.getDominationFactor() + ", Rang : ");
        if (this.getRank() == null) {
            System.out.print("Solitaire");
        } else {
            System.out.print(this.getRank());
        }
        System.out.print(", Niveau : " + this.calculateLevel() + ", Meute : " + this.getPack());
    }

    public Howl howl(HowlType type) {
        Howl h = new Howl(this, type);
        h.displayCharacteristics();
        return h;
    }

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

    public void leavePack() {
        if (this.pack != null) {
            pack.removeLycanthrope(this);
            this.pack = null;
            this.rank = null;
        }
    }

    public void transformToHuman() {
        System.out.println(getName() + " se transforme en humain !");
        Random die = new Random();
        if (die.nextInt(99) < (calculateLevel()) / 2) {
            leavePack();
            setAlive(false);
        }
    }

    // Getters et Setters
    public AgeCategory getAgeCategory() { return ageCategory; }
    public void setAgeCategory(AgeCategory ageCategory) { this.ageCategory = ageCategory; }
    public int getStrength() { return strength; }
    public void setStrength(int strength) { this.strength = strength; }
    public int getDominationFactor() { return dominationFactor; }
    public void modifyDominationFactor(int delta) { this.dominationFactor += delta; }
    public DominationRank getRank() { return rank; }
    public void setRank(DominationRank rank) { this.rank = rank; }
    public double getImpetuosityFactor() { return impetuosityFactor; }
    public Pack getPack() { return pack; }
    public void setPack(Pack pack) { this.pack = pack; }
}
