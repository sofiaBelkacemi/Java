package station;

/**
 * an abstract class for Observable 
 */
public interface  Observable {
    

    /**
     * sets the given observer as the observable's observer 
     * @param o the given observer 
     */
    public void addObserver(StationObserver o);
    
    /**
     * removes the observable's observer
     */
    public void removeObserver();

    /**
     * sends a given message to its observer
     * @param message the given message 
     */
    public abstract void notifyObserver(String message);
    

}