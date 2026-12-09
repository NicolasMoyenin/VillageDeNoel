package village.lycanthropes;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import village.model.AgeCategory;
import village.model.DominationRank;
import village.characters.creatures.Lycanthrope;

/**
 * Définit la classe AlphaCouple, représentant le couple alpha d'une meute de lycanthropes.
 *
 * @author Nicolas & Aurèle
 */
public class AlphaCouple {

    private Lycanthrope male;
    private Lycanthrope female;

    /**
     * Constructeur de la classe AlphaCouple.
     *
     * @param male le mâle alpha
     * @param female la femelle alpha
     */
    public AlphaCouple(Lycanthrope male, Lycanthrope female) {
        this.male = male;
        this.female = female;
    }

    /**
     * Affiche les caractéristiques du couple alpha.
     */
    public void displayCharacteristics() {
        System.out.println("Couple Alpha : Mâle = " + (male != null ? male.getName() : "Aucun") + " | Femelle = " + (female != null ? female.getName() : "Aucune"));
    }

    /**
     * Génère une portée de jeunes lycanthropes.
     *
     * @param hasBeta indique si la meute possède déjà un bêta
     * @return la liste des jeunes lycanthropes créés
     */
    public List<Lycanthrope> reproduce(boolean hasBeta) {
        List<Lycanthrope> litter = new ArrayList<>();
        if (male == null || female == null) {
            return litter;
        }
        Random random = new Random();
        int numCubs = random.nextInt(7) + 1; // 1 a 7 jeunes

        //On ajoute les petits
        for (int i = 0; i <= numCubs; i++) {
            String gender = random.nextBoolean() ? "M" : "F";
            Lycanthrope cub = new Lycanthrope("Louveteau_" + (i + 1), gender, 1, AgeCategory.YOUNG, 20, 1.0);

            if (!hasBeta) {
                cub.setRank(DominationRank.BETA);
            } else {
                cub.setRank(DominationRank.GAMMA);
            }
            litter.add(cub);
        }

        return litter;
    }

    /**
     * Retourne le mâle du couple alpha.
     *
     * @return le mâle alpha
     */
    public Lycanthrope getMale() { return male; }

    /**
     * Retourne la femelle du couple alpha.
     *
     * @return la femelle alpha
     */
    public Lycanthrope getFemale() { return female; }
}
