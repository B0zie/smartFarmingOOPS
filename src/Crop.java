import java.util.*;

public abstract class Crop {
    static int count;
    Crop(){
        count++;
    }

    public static int getCropCount(){
        return count;
    }

    public static void cropReport(List<Crop> cropList){
        System.out.println("======================Crop Report=========================");
        int cornCount=0;
        for(Crop c : cropList){
            if(c instanceof Corn){
                cornCount++;
            }
            //put other crop checks here
        }
        System.out.println("Corn: "+cornCount + " Acres");
    }


}
