package station;

/**
 * interface for observers
 */
public interface StationObserver {
    /**
     * displays a given message
     * @param message the given message
     */
    public void update(String message);

}
