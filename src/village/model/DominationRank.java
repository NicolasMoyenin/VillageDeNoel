package village.model;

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
    public boolean isHigherThan(DominationRank other) {
        if(this.ordinal() < other.ordinal()){
            return true;
        }
        return false;
    }
}
