package village;

import village.buildings.Building;
import village.characters.Character;
import java.util.List;
import java.util.Scanner;

/**
 * Définit la classe SantaClaus représentant le Père Noël (singleton).
 *
 * @author Nicolas & Aurèle
 */
public class SantaClaus {

    private static SantaClaus instance;

    private SantaClaus() {
        // l'énoncé donne aucune caractéristiques
    }

    /**
     * Retourne l'instance unique de SantaClaus.
     *
     * @return l'instance unique de SantaClaus
     */
    public static SantaClaus getInstance() {//singleton
        if (instance == null) {
            instance = new SantaClaus();
        }
        return instance;
    }

    /**
     * Examine un bâtiment en affichant ses caractéristiques.
     *
     * @param b le bâtiment à examiner
     */
    public void examineBuilding(Building b) {
        if (b != null) {
            b.displayCharacteristics();
        }
    }

    /**
     * Demande l'entretien d'un bâtiment.
     *
     * @param b le bâtiment à nettoyer
     */
    public void requestMaintenance(Building b) {
        if (b != null) {
            b.clean();
        }
    }

    /**
     * Transfère un personnage d'un bâtiment source vers un bâtiment destination.
     *
     * @param c le personnage à transférer
     * @param source le bâtiment de départ
     * @param destination le bâtiment d'arrivée
     * @return true si le transfert a réussi, false sinon
     */
    public boolean transferCharacter(Character c, Building source, Building destination) {
        if (c == null || source == null || destination == null) {
            System.out.println("Échec de transfert : personnage ou bâtiment invalide.");
            return false;
        }
        if (!source.getPresentCharacters().contains(c)) {
            System.out.println("Échec de transfert : " + c.getName() + " n'est pas dans " + source.getName() + ".");
            return false;
        }
        if (!destination.canHost(c)) {
            System.out.println("Échec de transfert : " + destination.getName() + " n'accepte pas ce type de personnage.");
            return false;
        }
        if (destination.getPresentCharactersCount() >= destination.getMaxCapacity()) {
            System.out.println("Échec de transfert : " + destination.getName() + " est déjà complet.");
            return false;
        }

        // Si tout bon, alors on fait le transfert :
        destination.addCharacter(c);
        source.removeCharacter(c);
        System.out.println(c.getName() + " a été transféré vers " + destination.getName() + ".");
        return true;
    }


    //Menu pour pere noel
    /**
     * Lance le tour de jeu du Père Noël.
     *
     * @param buildings la liste des bâtiments du village
     * @param maxActions le nombre maximal d'actions autorisées
     * @param scanner le scanner pour lire les entrées utilisateur
     */
    public void playTurn(List<Building> buildings, int maxActions, Scanner scanner) {
        int remainingActions = maxActions;

        while (remainingActions > 0) {
            System.out.print("\033[H\033[2J");
            System.out.flush();
            System.out.println("\n <=(¤)=> MENU DU PÈRE NOËL (Actions restantes : " + remainingActions + ") <=(¤)=>\n");
            System.out.println("[1] - Examiner un bâtiment");
            System.out.println("[2] - Demander l'entretien d'un bâtiment");
            System.out.println("[3] - Transférer un personnage");
            System.out.println("[0] - Terminer le tour");
            System.out.print("Votre choix -> ");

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
                System.out.print("Numéro du bâtiment de départ : ");
                int idxSource = scanner.nextInt();

                if (idxSource >= 0 && idxSource < buildings.size()) {
                    Building source = buildings.get(idxSource);
                    List<Character> present = source.getPresentCharacters();

                    if (present.isEmpty()) {
                        System.out.println("Ce bâtiment est vide !");
                    } else {
                        // affiche perso presents dans batiment source
                        for (int i = 0; i < present.size(); i++) {
                            System.out.println("  [" + i + "] " + present.get(i).getName());
                        }
                        System.out.print("Numéro du personnage à transférer : ");
                        int idxChar = scanner.nextInt();

                        System.out.print("Numéro du bâtiment de destination : ");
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
