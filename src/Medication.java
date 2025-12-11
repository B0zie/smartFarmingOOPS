import java.util.*;
public class Medication {
    private String name;
    private int dosage;
    private Date dateAdministered;

    Medication(String name, int dosage){
        this.name = name;
        this.dosage = dosage;
        this.dateAdministered = new Date();
    }
    public String getName(){
        return this.name;
    }

    public int getDosage(){
        return this.dosage;
    }

    public Date getDateAdministered(){
        return this.dateAdministered;
    }

    @Override
    public String toString(){
        return this.name + " " + this.dosage + "MG " + this.dateAdministered;
    }
}
