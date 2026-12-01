package village.lycanthropes;

import village.model.HowlType;
import village.characters.creatures.Lycanthrope;

public class Howl {

    private Lycanthrope emitter;
    private HowlType type;

    public Howl(Lycanthrope emitter, HowlType type) {
        this.emitter = emitter;
        this.type = type;
    }

    public void displayCharacteristics() {
        String packName;
        if (emitter.getPack() != null) {
            packName = emitter.getPack().getName();
        } else {
            packName = "Solitaire";
        }
        System.out.println("Hurlement [" + type + "] émis par " + emitter.getName() + " (" + packName + ")");
    }

    public Lycanthrope getEmitter() { return emitter; }
    public HowlType getType() { return type; }
}
