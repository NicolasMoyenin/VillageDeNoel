package village.model;

/**
 * Définit l'énumération DominationRank représentant les rangs de domination.
 *
 * @author Nicolas & Aurèle
 */
public enum DominationRank {
    ALPHA,
    BETA,
    GAMMA,
    DELTA,
    EPSILON,
    ZETA,
    ETA,
    THETA,
    OMEGA;


    //savoir si rang > a un autre
    /**
     * Indique si ce rang est supérieur à un autre rang.
     *
     * @param other l'autre rang à comparer
     * @return true si ce rang est supérieur, false sinon
     */
    public boolean isHigherThan(DominationRank other) {
        if(this.ordinal() < other.ordinal()){
            return true;
        }
        return false;
    }
}
