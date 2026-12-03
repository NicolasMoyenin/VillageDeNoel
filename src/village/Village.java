package village;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import village.buildings.*;
import village.interfaces.*;
import village.model.*;
import village.characters.*;
import village.characters.creatures.*;
import village.characters.humanoids.*;
import village.characters.Character;

public class Village {

    private SantaClaus santaClaus;
    private double maxArea;
    private int maxCapacity;
    private List<Building> buildings;

    public Village(double maxArea, int maxCapacity) {
        this.santaClaus = SantaClaus.getInstance();
        this.maxArea = maxArea;
        this.maxCapacity = maxCapacity;
        this.buildings = new ArrayList<>();
    }

    //ajout bat en verifiant superficie totale
    public boolean addBuilding(Building b) {
        if (b == null || buildings.contains(b)) {
            return false;
        }
        double currentArea = 0;
        for (Building bld : buildings) {
            currentArea += bld.getArea();
        }
        if (currentArea + b.getArea() <= maxArea) {
            buildings.add(b);
            return true;
        }
        System.out.println("Superficie max atteinte pour " + b.getName());
        return false;
    }

    //Affiche nombre total de personnages dans le village
    public void displayCharacterCount() {
        int total = 0;
        for (Building bld : buildings) {
            total += bld.getPresentCharactersCount();
        }
        System.out.println("Nombre total de personnages : " + total);
    }

    //Affiche personnages de tous les batiments
    public void displayAllBuildings() {
        for (Building bld : buildings) {
            bld.displayCharacteristics();
        }
    }

    //calculer magie totale du village pour victoire/défaite
    public int calculateTotalMagic() {
        int total = 0;
        for (Building b : buildings) {
            for (Character c : b.getPresentCharacters()) {
                total += c.getChristmasMagic();
            }
        }
        return total;
    }

    //intervalle de temps (événements aléatoires + activités)
    public void passTimeInterval() {
        Random random = new Random();
        System.out.println("\n--- Un intervalle de temps s'écoule dans le village... ---\n");

        for (Building b : buildings) {

            if (b instanceof Enclosure enclosure) {
                enclosure.getColony().passTimeInterval();
            }

            //a) Modifier l'état de propreté du batiment au hasard
            if (random.nextInt(100) < 30) {
                CleanlinessState[] states = CleanlinessState.values();
                b.setCleanlinessState(states[random.nextInt(states.length)]);
            }

            //b) Augmenter stocks dans les réserves au pif
            if (b instanceof Storage storage && random.nextInt(100) < 50) {
                Food[] foods = Food.values();
                storage.addFood(foods[random.nextInt(foods.length)], random.nextInt(5) + 1);
            }

            // Copie liste pour pouvoir retirer un personnage mort/fondu (sans erreur)
            List<Character> present = new ArrayList<>(b.getPresentCharacters());

            for (Character c : present) {
                //c) Fonte bonhomme de neige a l'interieur
                if (c instanceof Snowman sm) {
                    sm.meltSnow(!b.isOpen());
                    if (!sm.isAlive()) {
                        b.removeCharacter(sm);
                        continue;
                    }
                }

                //d) Affamer + fatiguer personnages aléatoirement
                if (random.nextBoolean()) {
                    c.modifyHunger(random.nextInt(10) + 1);
                    c.modifyFatigue(random.nextInt(10) + 1);
                }

                //e) Générer aléatoirement émission des sons
                if (random.nextInt(100) < 30) {
                    c.makeSound();
                }

                //f) Faire agir personnage (selon ses propriétés : Travailleur, Divertissable, EtreFantastique...)
                if (c instanceof Worker w) {
                    w.work();
                }
                if (c instanceof Entertainable e) {
                    e.entertain();
                }
                if (c instanceof FantasticBeing fb) {
                    fb.actFantastically();
                }
                if (b instanceof CandyShop cs) {
                    cs.serveRandomFood(c);
                }
            }

            // g) Generation aléatoire de rencontres funèbres (si Creature + Humanoide dans mrme bat)

            Creature presentCreature = null;
            Humanoid presentHumanoid = null;

            for (Character c : b.getPresentCharacters()) {
                if (c instanceof Creature cr && presentCreature == null) {
                    presentCreature = cr;
                } else if (c instanceof Humanoid h && presentHumanoid == null) {
                    presentHumanoid = h;
                }
            }

            // Si les deux sont dans le batiment, on tente une rencontre funebre
            if (presentCreature != null && presentHumanoid != null) {
                presentCreature.fatalEncounter(presentHumanoid, b.getPresentCharacters()); //rappel, y'a une liste de témoins possible
                if (!presentHumanoid.isAlive()) { //si meurt
                    b.removeCharacter(presentHumanoid);
                }
            }
        }
    }

    // Simulation
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Village village = new Village(2000.0, 50);

        // Initialisation de quelques bâtiments (dont les Singletons)
        village.addBuilding(SantaHouse.getInstance());
        village.addBuilding(ClockTower.getInstance());
        Workshop workshop = new Workshop("Atelier Principal", 150.0, 10);
        DormitoryChalet dormitory = new DormitoryChalet("Chalet du Nord", 100.0, 8);
        Enclosure enclosure = new Enclosure("Enclos des Rennes", 300.0, 10);
        CandyShop candyShop = new CandyShop("La Douceur Polaire", 60.0, 6);
        Playground playground = new Playground("Place Enneigée", 200.0, 15);
        Storage storage = new Storage("Grande Réserve", 80.0);

        village.addBuilding(workshop);
        village.addBuilding(dormitory);
        village.addBuilding(enclosure);
        village.addBuilding(candyShop);
        village.addBuilding(playground);
        village.addBuilding(storage);

        //Création personnages
        Elf elf1 = new Elf("Pippin", "M", 120);
        Elf elf2 = new Elf("Trixie", "F", 95);
        ChristmasFairy fairy = new ChristmasFairy("Tinkerbell", "F", 210);
        VisitingChild child = new VisitingChild("Leo", "M", 8);
        Reindeer reindeer = new Reindeer("Rudolph", "M", 5);
        Lycanthrope lycan = new Lycanthrope("Fenrir", "M", 40);
        Snowman olaf = new Snowman("Olaf", "M", 1);

        // Placement dans batiments compatibles
        workshop.addCharacter(elf1);
        workshop.addCharacter(fairy);
        dormitory.addCharacter(elf2);

        enclosure.addCharacter(lycan);

        playground.addCharacter(child);
        enclosure.addCharacter(reindeer);
        enclosure.addCharacter(olaf);


        // Ajout d'un loup solitaire dans la colonie de l'enclos pour la lier au TD4
        enclosure.getColony().addLoneWolf(lycan);

        // Boucle : victoire si magie >= 600, défaite si magie <= 100
        int totalMagic = village.calculateTotalMagic();
        while (totalMagic > 100 && totalMagic < 600) {
            village.displayCharacterCount();
            System.out.println("Magie de Noël totale du village : " + totalMagic);

            village.passTimeInterval();
            village.santaClaus.playTurn(village.buildings, 2, scanner); // 2 actions max par tour

            totalMagic = village.calculateTotalMagic();
        }

        if (totalMagic >= 600) {
            System.out.println("VICTOIRE !!!");
        }
        if (totalMagic <= 100) {
            System.out.println("Défaite...");
        }
        scanner.close();
    }
}
