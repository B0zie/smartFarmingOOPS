import java.util.*;

public abstract class IrrigationStrategy {
    int duration;
    int frequency;
    Boolean isScheduled;
    final double rate = 1.0; //Gallons per minute
    abstract double determineIrrigationAmount();
    abstract void scheduleIrrigation();
    abstract void printIrrigationSchedule();
    abstract int getDuration();
    abstract int  getFrequency();
    abstract void suspendIrrigation();
    abstract double getWaterPerSession();
    abstract void printWaterPerSession();
    abstract double getWaterPerDay();
    abstract void printWaterPerDay();
    abstract double getWaterPerMonth();
    abstract void printWaterPerMonth();
    public void waterUsageReport(){
        System.out.println("=====Water Usage Report=====");
        printWaterPerSession();
        printWaterPerDay();
        printWaterPerMonth();
        System.out.println("============================");
    }
    public double getKwPerHour(){
        int powerKW = 1;
        int acres = Crop.count;
        double time = (duration*frequency)/60.0;
        return powerKW * time * acres;
    }

    public double getKwPerDay(){
        return getKwPerHour()*24;
    }

    public double getKwPerMonth(){
        return getKwPerDay()*30;
    }

    public void powerUsageReport(){
        System.out.println("=====Power Usage Report=====");
        System.out.println(getKwPerHour() + " KW/Hour");
        System.out.println(getKwPerDay() + " KW/Day");
        System.out.println(getKwPerMonth() + " KW/Month");
        System.out.println("============================");
    }



}
