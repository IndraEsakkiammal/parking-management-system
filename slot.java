import java.util.*;

public class slot {
    String id;
    String status = "unoccupied";
    int timeOfPark = 0;
    int vehNum=0;
    int endtime = 0;

    public int calculateFare(int timeOfPark, int endtime) {
        int fare = Math.abs((endtime - timeOfPark) * 20);
        return fare;
    }
    
    public slot(String id){
        this.id = id;
    }
}
