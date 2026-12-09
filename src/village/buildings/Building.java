package village.buildings;

import java.util.ArrayList;
import java.util.List;
import village.model.CleanlinessState;
import village.characters.Character;

/**
 * Définit la classe abstraite Building, qui représente un bâtiment du village.
 *
 * @author Nicolas & Aurèle
 */
public abstract class Building {
    private String name;
    private double area;
    private int maxCapacity;
    private CleanlinessState cleanlinessState;
    private List<Character> presentCharacters;
    private boolean open; //true exterieur ou ouvert, false interieur ou fermé

    /**
     * Constructeur de la classe Building.
     *
     * @param name nom du bâtiment
     * @param area superficie du bâtiment
     * @param maxCapacity capacité maximale du bâtiment
     * @param open true si le bâtiment est ouvert, false sinon
     */
    public Building(String name, double area, int maxCapacity, boolean open) {
        this.name = name;
        this.area = area;
        this.maxCapacity = maxCapacity;
        this.open = open;
        this.presentCharacters = new ArrayList<>();
        this.cleanlinessState = CleanlinessState.GOOD; // propre par défaut
    }

    /**
     * Indique si le bâtiment peut accueillir un personnage.
     *
     * @param c le personnage à vérifier
     * @return true si le personnage peut être accueilli, false sinon
     */
    public abstract boolean canHost(Character c);

    /**
     * Ajoute un personnage au bâtiment.
     *
     * @param c le personnage à ajouter
     * @return true si le personnage a été ajouté, false sinon
     */
    public boolean addCharacter(Character c) {
        if (c != null && presentCharacters.size() < maxCapacity && !presentCharacters.contains(c) && canHost(c) == true) {
            presentCharacters.add(c);
            return true;
        }
        return false;
    }

    /**
     * Retire un personnage du bâtiment.
     *
     * @param c le personnage à retirer
     * @return true si le personnage a été retiré, false sinon
     */
    public boolean removeCharacter(Character c) {
        return presentCharacters.remove(c);
    }

    /**
     * Nettoie le bâtiment.
     */
    public void clean() {
        this.cleanlinessState = CleanlinessState.GOOD;
        System.out.println("Le bâtiment " + name + " a été nettoyé.");
    }


    // Getters et Setters utiles
    /**
     * Retourne le nom du bâtiment.
     *
     * @return le nom du bâtiment
     */
    public String getName() {
        return name;
    }

    /**
     * Retourne la superficie du bâtiment.
     *
     * @return la superficie du bâtiment
     */
    public double getArea() {
        return area;
    }

    /**
     * Retourne la capacité maximale du bâtiment.
     *
     * @return la capacité maximale
     */
    public int getMaxCapacity() {
        return maxCapacity;
    }

    /**
     * Retourne le nombre de personnages présents dans le bâtiment.
     *
     * @return le nombre de personnages présents
     */
    public int getPresentCharactersCount() {
        return presentCharacters.size();
    }

    /**
     * Retourne la liste des personnages présents dans le bâtiment.
     *
     * @return la liste des personnages présents
     */
    public List<Character> getPresentCharacters() {
        return presentCharacters;
    }

    /**
     * Retourne l'état de propreté du bâtiment.
     *
     * @return l'état de propreté
     */
    public CleanlinessState getCleanlinessState() {
        return cleanlinessState;
    }

    /**
     * Modifie l'état de propreté du bâtiment.
     *
     * @param cleanlinessState le nouvel état de propreté
     */
    public void setCleanlinessState(CleanlinessState cleanlinessState) {
        this.cleanlinessState = cleanlinessState;
    }

    /**
     * Indique si le bâtiment est ouvert.
     *
     * @return true si le bâtiment est ouvert, false sinon
     */
    public boolean isOpen() {
        return open;
    }

    /**
     * Affiche les caractéristiques du bâtiment.
     */
    public void displayCharacteristics() {
        System.out.println("Nom : " + getName() + ", Superficie : " + getArea() + ", Nb de personnes/capacité : " + getPresentCharactersCount() + "/" + getMaxCapacity() +
                ", Etat du batiment : " + getCleanlinessState() + ", Personnes présentes : " + getPresentCharacters());

    }
}
