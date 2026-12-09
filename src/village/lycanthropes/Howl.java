package village.lycanthropes;

import village.model.HowlType;
import village.characters.creatures.Lycanthrope;

/**
 * Définit la classe Howl, représentant un hurlement émis par un lycanthrope.
 *
 * @author Nicolas & Aurèle
 */
public class Howl {

    private Lycanthrope emitter;
    private HowlType type;

    /**
     * Constructeur de la classe Howl.
     *
     * @param emitter le lycanthrope émetteur du hurlement
     * @param type le type de hurlement
     */
    public Howl(Lycanthrope emitter, HowlType type) {
        this.emitter = emitter;
        this.type = type;
    }

    /**
     * Affiche les caractéristiques du hurlement.
     */
    public void displayCharacteristics() {
        String packName;
        if (emitter.getPack() != null) {
            packName = emitter.getPack().getName();
        } else {
            packName = "Solitaire";
        }
        System.out.println("Hurlement [" + type + "] émis par " + emitter.getName() + " (" + packName + ")");
    }

    /**
     * Retourne le lycanthrope émetteur du hurlement.
     *
     * @return l'émetteur du hurlement
     */
    public Lycanthrope getEmitter() { return emitter; }

    /**
     * Retourne le type du hurlement.
     *
     * @return le type du hurlement
     */
    public HowlType getType() { return type; }
}
