package station;

/**
 * a class for the time
 */
public class Time {

    private int currentTime = 0;

    /**
     * increases the current time by 1
     */
    public void incrementTime() {
        this.currentTime++;
    }
    /**
     * returns the current time
     * @return the current time
     */

    public int getCurrentTime() {
        return this.currentTime;
    }
    /**
     * sets the current time to a given time
     * @param t the given time
     */
    public void setTime(int t){
        this.currentTime=t;
    } 
}
