import java.util.Random;

public class WeatherSensor implements Sensor{

    private final String condition;
    private final double moistureLevel;

    WeatherSensor(String mode){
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
        if(moistureLevel <= 0.2) {
            return "Sunny";
        }
        else if (moistureLevel <= 0.4){
            return "Partly Cloudy";
        }
        else if (moistureLevel <= 0.6){
            return "Cloudy";
        }
        else if(moistureLevel <= 0.8){
            return "Rainy";
        }
        else{
            return "Saturated";
        }
    }

    public void printSensorData(){

        System.out.println("Current Weather -> "+ condition);
        System.out.println("Current Humidity -> "+ moistureLevel+"%");
    }
}
