package village.model;

/**
 * Définit l'exception InsufficientStockException levée lors d'un stock insuffisant.
 *
 * @author Nicolas & Aurèle
 */
public class InsufficientStockException extends Exception {

    /**
     * Constructeur de l'exception InsufficientStockException.
     *
     * @param message le message d'erreur
     */
    public InsufficientStockException(String message){
        super(message);
    }
}
