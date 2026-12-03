package village.characters;
import java.util.List;
import java.util.Random;
import village.characters.creatures.Lycanthrope;

public abstract non-sealed class Creature extends Character {

    public Creature(String name, String gender, int age) {
        super(name, gender, age);
    }

    public void fatalEncounter(Humanoid target, List<Character> witnesses) {
        if (!target.isAlive()) {
            return;
        }
        // chance de dévorer (en %) (d'apres énoncé)
        int risk = 10; // Risque bas ici
        if (target.isResting()) {
            risk += 50; // Surtout quand ils se reposent
        } else if (target.isNoisy()) {
            risk += 25; // quand ils sont bruyants.
        }
        if (this instanceof Lycanthrope) {
            risk += 20; // principalement par les lycanthropes
        }

        Random random = new Random();
        if (random.nextInt(100) < risk) {
            target.setAlive(false);
            System.out.println(target.getName() + " s'est tragiquement fait dévorer...");
            for (Character c : witnesses) {
                if (c instanceof Humanoid h && c.isAlive()) {
                    c.modifyChristmasMagic(-30);
                }
            }
        }
    }
}
