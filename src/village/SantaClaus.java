package village;

import village.buildings.Building;
import village.characters.Character;
import java.util.List;
import java.util.Scanner;

public class SantaClaus {

    private static SantaClaus instance;

    private SantaClaus() {
        // l'énoncé donne aucune caractéristiques
    }

    public static SantaClaus getInstance() {//singleton
        if (instance == null) {
            instance = new SantaClaus();
        }
        return instance;
    }

    public void examineBuilding(Building b) {
        if (b != null) {
            b.displayCharacteristics();
        }
    }

    public void requestMaintenance(Building b) {
        if (b != null) {
            b.clean();
        }
    }

    public boolean transferCharacter(Character c, Building source, Building destination) {
        if (c == null || source == null || destination == null) {
            System.out.println("Transfer failed: invalid character or building.");
            return false;
        }
        if (!source.getPresentCharacters().contains(c)) {
            System.out.println("Transfer failed: " + c.getName() + " is not in " + source.getName() + ".");
            return false;
        }
        if (!destination.canHost(c)) {
            System.out.println("Transfer failed: " + destination.getName() + " does not accept this type of character.");
            return false;
        }
        if (destination.getPresentCharactersCount() >= destination.getMaxCapacity()) {
            System.out.println("Transfer failed: " + destination.getName() + " is already full.");
            return false;
        }

        // Si tout bon, alors on fait le transfert :
        destination.addCharacter(c);
        source.removeCharacter(c);
        System.out.println(c.getName() + " has been transferred to " + destination.getName() + ".");
        return true;
    }


    //Menu pour pere noel
    public void playTurn(List<Building> buildings, int maxActions, Scanner scanner) {
        int remainingActions = maxActions;

        while (remainingActions > 0) {
            System.out.println("\n=== SANTA CLAUS MENU (Remaining actions: " + remainingActions + ") ===\n");
            System.out.println("1. Examine a building");
            System.out.println("2. Request building maintenance");
            System.out.println("3. Transfer a character");
            System.out.println("0. End turn");
            System.out.print("Your choice: ");

            int choice = scanner.nextInt();
            if (choice == 0) {
                break;
            }

            // afficher batiments numerotés pour aider utilisateur a choisir
            for (int i = 0; i < buildings.size(); i++) {
                System.out.println("  [" + i + "] " + buildings.get(i).getName());
            }

            if (choice == 1) {
                int idx = scanner.nextInt();
                if (0 <= idx && idx < buildings.size()) {
                    examineBuilding((buildings.get(idx)));
                    remainingActions--;
                }

            } else if (choice == 2) {
                int idx = scanner.nextInt();
                if (0 <= idx && idx < buildings.size()) {
                    requestMaintenance((buildings.get(idx)));
                    remainingActions--;
                }

            } else if (choice == 3) {
                System.out.print("Starting building number: ");
                int idxSource = scanner.nextInt();

                if (idxSource >= 0 && idxSource < buildings.size()) {
                    Building source = buildings.get(idxSource);
                    List<Character> present = source.getPresentCharacters();

                    if (present.isEmpty()) {
                        System.out.println("This building is empty!");
                    } else {
                        // affiche perso presents dans batiment source
                        for (int i = 0; i < present.size(); i++) {
                            System.out.println("  [" + i + "] " + present.get(i).getName());
                        }
                        System.out.print("Number of the character to transfer: ");
                        int idxChar = scanner.nextInt();

                        System.out.print("Destination building number: ");
                        int idxDest = scanner.nextInt();

                        if (idxChar >= 0 && idxChar < present.size() && idxDest >= 0 && idxDest < buildings.size()) {
                            transferCharacter(present.get(idxChar), source, buildings.get(idxDest));
                            remainingActions--;
                        }
                    }
                }
            }
        }
    }
}
