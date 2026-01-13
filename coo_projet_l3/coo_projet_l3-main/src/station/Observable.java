package station;

public abstract class Observable {
    protected StationObserver observer;

    /**
     * sets the given observer as the observable's observer 
     * @param o the given observer 
     */
    public void addObserver(StationObserver o){ 
        this.observer=o; 

    } 
    
    /**
     * removes the observable's observer
     */
    public void removeObserver(){ 
        this.observer=null; 

    } 
    public abstract void notifyObserver(String message);
    

}
