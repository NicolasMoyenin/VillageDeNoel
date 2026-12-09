package village.model;

import java.util.ArrayList;
import java.util.List;


/**
 * Définit la classe CharacterSorter, qui tri les personnages en fonction de leur magie.
 *
 * @author Nicolas & Aurèle
 */
public class Generic<T> {

    private final List<T> entries = new ArrayList<>();


    /**
     * Ajoute l'item dans la liste que s'il existe.
     *
     * @param item objet à ajouter dans la liste.
     */
    public void add(T item) {
        if(item != null){
            entries.add(item);
        }
    }


    /**
     * Renvoie une copie de la liste pour protéger la liste interne (entries).
     *
     * @return une copie de la liste T.
     */
    public List<T> getAll() {
        List<T> copy = new ArrayList<>(entries);
        return copy;
    }

    public int count() {
        return entries.size();
    }
}