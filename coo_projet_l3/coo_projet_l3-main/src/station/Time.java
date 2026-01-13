package station;
public class Time {

    private int currentTime = 0;

    public void incrementTime() {
        this.currentTime++;
    }

    public int getCurrentTime() {
        return this.currentTime;
    }

    public void setTime(int t){
        this.currentTime=t;
    } 
}
