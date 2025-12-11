import java.util.Objects;
import java.util.Random;

public class SoilMoistureSensor implements Sensor{
    private final String condition;
    private final double moistureLevel;

    SoilMoistureSensor(String mode){
        if(mode.equals("Test")){
            this.moistureLevel = randomMoistureLevel();
        }
        else{
            this.moistureLevel = 0;
        }
        this.condition = conditionString(this.moistureLevel);

    }
    public int getMoistureLevel(){
        return (int)(this.moistureLevel*100);
    }

    public String getCondition(){
        return this.condition;
    }

    private double randomMoistureLevel(){
        return new Random().nextInt(101)/100.0;

    }

    private String conditionString(double moistureLevel){
        if(moistureLevel <= 0.15) {
            return "Wilting Point";
        }
        else if (moistureLevel <= 0.3){
            return "Dry";
        }
        else if (moistureLevel <= 0.6){
            return "Normal Range";
        }
        else if(moistureLevel <= 0.8){
            return "Wet";
        }
        else{
            return "Saturated";
        }
    }

    public void printSensorData(){


        System.out.println("Current Soil Condition ->"+condition);
        System.out.println("Soil Moisture Level -> "+moistureLevel+"%");
    }
}
