package village.characters;
import java.util.List;
import java.util.Random;
import village.characters.creatures.Lycanthrope;

/**
 * Définit une créature du village de Noël.
 *
 * @author Nicolas & Aurèle
 */
public abstract non-sealed class Creature extends Character {

    /**
     * Constructeur de la classe Creature.
     *
     * @param name le nom de la créature
     * @param gender le genre de la créature
     * @param age l'âge de la créature
     */
    public Creature(String name, String gender, int age) {
        super(name, gender, age);
    }

    /**
     * Tente une rencontre fatale avec un humanoïde devant des témoins.
     *
     * @param target l'humanoïde ciblé
     * @param witnesses la liste des témoins présents
     */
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
