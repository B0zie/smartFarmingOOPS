import java.util.*;
public abstract class Livestock {
    String name;
    String health;
    double weight;
    List<Date> feedDates = new ArrayList<>();
    List<Medication> medList = new ArrayList<>();



    abstract void feed();
    abstract String getHealth();
    abstract void populateRandom();
    abstract String getType();
    public void administerMedication(Medication medication){
        this.medList.add(medication);
        System.out.println("Medication added");
    }

    Date getLastFeeding(){
        Date lastFeeding = null;
        try{
            lastFeeding = feedDates.getLast();
        }
        catch(Exception e){

        }
        return lastFeeding;
    }
    public void printMeds(){
        System.out.println(name);
        for(Medication med : medList){
            System.out.println(med.getName() + " " + med.getDosage() + " MG" + med.getDateAdministered());
        }
    }

    public static void liveStockReport(List<Livestock> livestock){
        System.out.println("======================Livestock Report=========================");
        System.out.println("Name  |  Health   |  Weight(lb)  |   Last Feeding");
        for(Livestock l : livestock){
            System.out.println(l.name+" | "+l.health+" | "+l.weight+" | "+ (l.getLastFeeding() != null ? l.getLastFeeding() : "No Record"));
            System.out.println();
            System.out.println("Medication List:");
            for(Medication m : l.medList){
                System.out.println(m.getName() + " " + m.getDosage() + " MG Date: " + m.getDateAdministered());
            }
            System.out.println();
            System.out.println();
        }
    }
}
