package village.buildings;

import java.util.ArrayList;
import java.util.List;
import village.model.CleanlinessState;
import village.characters.Character;

public abstract class Building {
    private String name;
    private double area;
    private int maxCapacity;
    private CleanlinessState cleanlinessState;
    private List<Character> presentCharacters;
    private boolean open; //true exterieur ou ouvert, false interieur ou fermé

    public Building(String name, double area, int maxCapacity, boolean open) {
        this.name = name;
        this.area = area;
        this.maxCapacity = maxCapacity;
        this.open = open;
        this.presentCharacters = new ArrayList<>();
        this.cleanlinessState = CleanlinessState.GOOD; // propre par défaut
    }

    public abstract boolean canHost(Character c);

    public boolean addCharacter(Character c) {
        if (c != null && presentCharacters.size() < maxCapacity && !presentCharacters.contains(c) && canHost(c) == true) {
            presentCharacters.add(c);
            return true;
        }
        return false;
    }

    public boolean removeCharacter(Character c) {
        return presentCharacters.remove(c);
    }

    public void clean() {
        this.cleanlinessState = CleanlinessState.GOOD;
        System.out.println("Le bâtiment " + name + " a été nettoyé.");
    }


    // Getters et Setters utiles
    public String getName() {
        return name;
    }

    public double getArea() {
        return area;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public int getPresentCharactersCount() {
        return presentCharacters.size();
    }

    public List<Character> getPresentCharacters() {
        return presentCharacters;
    }

    public CleanlinessState getCleanlinessState() {
        return cleanlinessState;
    }

    public void setCleanlinessState(CleanlinessState cleanlinessState) {
        this.cleanlinessState = cleanlinessState;
    }

    public boolean isOpen() {
        return open;
    }

    public void displayCharacteristics() {
        System.out.println("Nom : " + getName() + ", Superficie : " + getArea() + ", Nb de personnes/capacité : " + getPresentCharactersCount() + "/" + getMaxCapacity() +
                ", Etat du batiment : " + getCleanlinessState() + ", Personnes présentes : " + getPresentCharacters());

    }
}
