import java.util.*;

public class Main {
    //Author Robert Fisher

    static WeatherSensor wSensor = new WeatherSensor("Test");
    static SoilMoistureSensor sSensor = new SoilMoistureSensor("Test");
    static List<Livestock> liveStockList = new ArrayList<>();
    static IrrigationStrategy iStrat = new BasicIrrigationStrategy(sSensor, wSensor);
    static List<Crop> cropList = new ArrayList<>();

    public static void main(String[] args) {
        int choice = 0;
        while(choice!=8){
            displayMenu();
            try{
                choice = getChoice();
                switch(choice){
                    case 1:
                        wSensor.printSensorData();
                        sSensor.printSensorData();
                        break;
                    case 2:
                        settingsMenu(iStrat);
                        break;
                    case 3:
                        System.out.print("Action menu in development");
                        break;
                    case 4:
                        generateReportsMenu();
                        break;
                    case 5:
                        liveStockMenu();
                        break;
                    case 6:
                        cropMenu();
                        break;
                    case 7:
                        System.out.println("===RANDOMIZING SENSOR DATA FOR TESTING===");
                         wSensor = new WeatherSensor("Test");
                         sSensor = new SoilMoistureSensor("Test");
                        break;
                    case 8:
                        System.out.println("Exiting Program");
                        break;
                    default: System.out.println("Invalid choice");
                }
            }
            catch(Exception e){
                System.out.println("Invalid choice");
            }

        }
    }

    public static void displayMenu(){
        System.out.println("======MENU======");
        System.out.println("1. View Sensor Data:");
        System.out.println("2. Settings:");
        System.out.println("3. Actions");
        System.out.println("4. Reports:");
        System.out.println("5. Livestock:");
        System.out.println("6. Crops:");
        System.out.println("7. Generate Random Sensor Data:");
        System.out.println("8. Exit:");
        System.out.println("================");
    }

    public static void settingsMenu(IrrigationStrategy iStrat){
        int choice = 0;
        while (choice!=3){
            System.out.println("=====Settings=====");
            System.out.println("1. Irrigation Settings");
            System.out.println("3.Exit");
            System.out.println("==================");
            choice = getChoice();
            switch(choice){
                case 1:
                    IrrigationSettingsMenu(iStrat);
                    break;
                case 3:
                    break;
                default:
                    System.out.println("Invalid choice");
                    break;
            }
        }
    }

    public static void IrrigationSettingsMenu(IrrigationStrategy iStrat){
        int choice1 = 0;
        int choice2;
        while (choice1!=8){
            System.out.println("1. Basic:");
            System.out.println("2. Advanced:");
            System.out.println("8. Back");
            System.out.println("==================");
            choice1 = getChoice();
            choice2 = 0;
            switch(choice1){
                case 1:
                    while (choice2!=8){
                        if(!(iStrat instanceof BasicIrrigationStrategy)){
                            iStrat = new BasicIrrigationStrategy((AdvancedIrrigationStrategy)iStrat);
                        }
                        System.out.println("=====BasicIrrigation=====");
                        System.out.println("1. Check Irrigation Schedule:");
                        System.out.println("2. Schedule Irrigation:");
                        System.out.println("3. Smart Irrigation Amount:");
                        System.out.println("4. Suspend Irrigation:");
                        System.out.println("8. Back");
                        System.out.println("==================");
                        choice2 = getChoice();
                        switch(choice2){
                            case 1:
                                iStrat.printIrrigationSchedule();
                                break;
                            case 2:
                                iStrat.scheduleIrrigation();
                                break;
                            case 3:
                                System.out.println(iStrat.determineIrrigationAmount()+"MM of water recommended.");
                                break;
                            case 4:
                                iStrat.suspendIrrigation();
                                System.out.println("Irrigation suspended, schedule an Irrigation to resume");
                                break;
                            case 8:
                                break;
                            default: System.out.println("Invalid choice");
                        }
                    }
                    break;
                case 2:
                    while (choice2!=8){
                        if(!(iStrat instanceof AdvancedIrrigationStrategy)){
                            iStrat = new AdvancedIrrigationStrategy((BasicIrrigationStrategy)iStrat);
                        }
                        System.out.println("=====AdvancedIrrigation=====");
                        System.out.println("1. Check Irrigation Schedule:");
                        System.out.println("2. Schedule Irrigation:");
                        System.out.println("3. Smart Irrigation Amount:");
                        System.out.println("4. Suspend Irrigation:");
                        System.out.println("8. Back");
                        System.out.println("==================");
                        choice2 = getChoice();
                        switch(choice2){
                            case 1:
                                iStrat.printIrrigationSchedule();
                                break;
                            case 2:
                                iStrat.scheduleIrrigation();
                                break;
                            case 3:
                                //Show recommended and make adjustment Automatically
                                break;
                            case 4:
                                iStrat.suspendIrrigation();
                                System.out.println("Irrigation suspended, schedule an Irrigation to resume");
                                break;
                            case 8:
                                break;
                            default: System.out.println("Invalid choice");
                        }
                    }
                    break;
                case 3:
                    break;
                default:
                    System.out.println("Invalid choice");
                    break;
            }
        }

    }

    static public void advancedIrrigationScheduleMenu(IrrigationStrategy iStrat){
    }
    static public void generateReportsMenu(){
        int choice = 0;
        while (choice!=8){
            System.out.println("=====Generate Reports=====");
            System.out.println("1. Power Usage");
            System.out.println("2. Water usage");
            System.out.println("3. Livestock Report");
            System.out.println("4. Crop Report");
            System.out.println("8. Back:");
            System.out.println("==================");
            choice = getChoice();
            switch(choice){
                case 1:
                    iStrat.powerUsageReport();
                    break;
                case 2:
                    iStrat.waterUsageReport();
                    break;
                case 3:
                    Livestock.liveStockReport(liveStockList);
                    break;
                case 4:
                    Crop.cropReport(cropList);
                case 8:
                    break;
                default:
                    System.out.println("Invalid choice");
                    break;
            }
        }
    }

    static public void liveStockMenu(){
        int choice = 0;
        while (choice!=8){
            System.out.println("=====LIVE STOCK=====");
            System.out.println("1. Feed");
            System.out.println("2. Medication");
            System.out.println("3. Add Livestock");
            System.out.println("4. Livestock List");
            System.out.println("8. Back:");
            System.out.println("==================");
            choice = getChoice();
            switch(choice){
                case 1:
                    break;
                case 2:
                    addMedicationMenu();
                    break;
                case 3:
                    addLivestockMenu();
                    break;
                case 4:
                    System.out.println(liveStockList.toString());
                    break;
                case 8:
                    break;
                default:
                    System.out.println("Invalid choice");
                    break;
            }
        }
    }
    public static void addLivestockMenu(){
        int choice = 0;
        while (choice!=8){
            System.out.println("===Add Livestock===");
            System.out.println("1. Cow");
            System.out.println("8. Back:");
            System.out.println("==================");
            choice = getChoice();
            switch(choice){
                case 1:
                    liveStockList.add(new Cow("Test"));
                    break;
                case 8:
                    break;
                default:
                    System.out.println("Invalid choice");
                    break;
            }
        }
    }

    public static void addMedicationMenu(){
        int choice = 0;
        while (choice!=100){
            System.out.println("===Add Medication Menu===");
            System.out.println("Select which livestock to medicate");
            for(int i=0;i<liveStockList.size();i++){
                System.out.println((i+1)+(". ")+liveStockList.get(i).toString());
            }
            System.out.println("101. Back:");
            System.out.println("==================");
            choice = getChoice()-1;

            if (choice >= 0 && choice < liveStockList.size()){
                System.out.println("Medication Name:");
                String medName = getStringChoice();
                Boolean isNumber = false;
                while(!isNumber) {
                    try{
                        System.out.println("Medication Dosage");
                        int medDosage = getChoice();
                        isNumber = true;
                        liveStockList.get(choice).administerMedication(new Medication(medName,medDosage));
                    } catch (Exception e) {
                        System.out.println("Invalid choice");
                        System.out.println("Please enter a valid Integer");
                        isNumber = false;
                    }
                }
            }
            else if(choice == 100){
                break;
            }
            else{
                System.out.println("Invalid choice");
            }
        }
    }

    static void cropMenu(){
        int choice = 0;
        while (choice!=8){
            System.out.println("=====Crop Menu=====");
            System.out.println("1.Add Corn (1 acre)");
            System.out.println("8.Exit");
            System.out.println("==================");
            choice = Main.getChoice();
            switch(choice){
                case 1:
                    cropList.add(new Corn());

                case 8:
                    break;
                default:
                    System.out.println("Invalid choice");
                    break;
            }
        }
    }


    public static int getChoice(){
        Scanner input = new Scanner(System.in);
        String choice = input.nextLine();
        return Integer.parseInt(choice.trim());
    }

    public static String getStringChoice(){
        Scanner input = new Scanner(System.in);
        String choice = input.nextLine();
        return choice.trim();
    }

}
