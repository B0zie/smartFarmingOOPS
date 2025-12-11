import java.util.Date;

public class AdvancedIrrigationStrategy extends IrrigationStrategy {
    SoilMoistureSensor _soilMoistureSensor;
    WeatherSensor _weatherSensor;

    AdvancedIrrigationStrategy(SoilMoistureSensor soilMoistureSensor, WeatherSensor weatherSensor){
        this.duration = duration;
        this.frequency = frequency;
        this._soilMoistureSensor = soilMoistureSensor;
        this._weatherSensor = weatherSensor;

    }

    //If they want to switch from basic to advanced
    //use this constructor to transfor into advanced
    AdvancedIrrigationStrategy(BasicIrrigationStrategy basicIrrigationStrategy){
        this.duration = basicIrrigationStrategy.getDuration();
        this.frequency = basicIrrigationStrategy.getFrequency();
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
    }

    public void scheduleIrrigation(int duration, int frequency){
        isScheduled = true;
        this.duration = duration;
        this.frequency = frequency;
    }

    @Override
    public void suspendIrrigation(){
        isScheduled = false;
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

    public void setDuration(int duration) {
        this.duration = duration;
    }

    @Override
    public int getFrequency() {
        return frequency;
    }

    public void setFrequency(int frequency) {
        this.frequency = frequency;
    }

    @Override
    public double getWaterPerSession(){
        return this.duration * super.rate;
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
