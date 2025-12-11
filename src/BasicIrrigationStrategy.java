import java.util.*;

public class BasicIrrigationStrategy extends IrrigationStrategy {
    SoilMoistureSensor _soilMoistureSensor;
    WeatherSensor _weatherSensor;

    BasicIrrigationStrategy(SoilMoistureSensor soilMoistureSensor, WeatherSensor weatherSensor) {
        this.frequency = 2;
        this.duration = 15;
        this.isScheduled = false;
        this._soilMoistureSensor = soilMoistureSensor;
        this._weatherSensor = weatherSensor;
    }

    //Converts Advanced to Basic
    BasicIrrigationStrategy(AdvancedIrrigationStrategy basicIrrigationStrategy){
        this.frequency = 2;
        this.duration = 15;
        this.isScheduled = basicIrrigationStrategy.isScheduled;
        this._soilMoistureSensor = basicIrrigationStrategy._soilMoistureSensor;
        this._weatherSensor = basicIrrigationStrategy._weatherSensor;

    }

    @Override
    public double determineIrrigationAmount() {
        double moistureLevel = _soilMoistureSensor.getMoistureLevel();
        String weatherCondition = _weatherSensor.getCondition();
        if(moistureLevel >= 0.6) {
            suspendIrrigation();
            return 0.0;
        }
        else{
            if(weatherCondition.equals("Rainy") || weatherCondition.equals("Saturated")){
                suspendIrrigation();
                return 0.0;
            }
            else if(weatherCondition.equals("Cloudy") || weatherCondition.equals("Partly Cloudy")){
                return 15.0;
            }
            else{
                return 20.0;
            }
        }
    }

    @Override
    public void scheduleIrrigation(){
        isScheduled = true;
        printIrrigationSchedule();
    }

    @Override
    public void suspendIrrigation(){
        isScheduled = false;
        System.out.println("Irrigation suspended");
    }

    @Override
    public void printIrrigationSchedule() {
        if(isScheduled){
            System.out.println("Irrigation is Scheduled for:");
                System.out.println("for "+duration+" minutes");
                System.out.println(frequency+"x Daily");

        }
        else{
            System.out.println("No Irrigation's Scheduled");
        }
    }

    @Override
    public int getDuration() {
        return duration;
    }

    @Override
    public int getFrequency() {
        return frequency;
    }

    @Override
    public double getWaterPerSession(){
        return this.duration * super.rate * Crop.count;
    }

    @Override
    public void printWaterPerSession(){
        System.out.println(getWaterPerSession()+" Gallons/Session");
    }
    @Override
    public double getWaterPerDay(){
        return getWaterPerSession() * this.frequency;
    }
    @Override
    public void printWaterPerDay(){
        System.out.println(getWaterPerDay()+" Gallons/Day");
    }
    @Override
    public double getWaterPerMonth(){
        return getWaterPerDay()*30;
    }

    @Override
    public void printWaterPerMonth(){
        System.out.println(getWaterPerMonth()+ " Gallons/Month");
    }


}
