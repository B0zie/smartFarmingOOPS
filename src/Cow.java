import java.util.Date;
import java.util.Random;

public class Cow extends Livestock{
    static final String type = "Cow";
    static int cowCount = 0;

    Cow (String mode){
        if(mode.equals("Test")){
            populateRandom();
        }
        System.out.println(type+" Added.");
    }

    @Override
    void feed(){
        feedDates.add(new Date());
    };

    @Override
    String getHealth(){
        return super.health;
    }


    @Override
    public void populateRandom(){
        name = getClass().getSimpleName()+(++cowCount);
        Random rand = new Random();
        switch(rand.nextInt(3)){
            case 0:
                health = "Healthy";
                break;
            case 1:
                health = "Well";
                break;
            case 2:
                health = "Hurt";
                break;
            case 3:
                health = "Dire";
        }
        weight = rand.nextInt(1500,2500);
    }

    @Override
    public String toString(){
        return name;
    }

    @Override
    public String getType(){
        return type;
    }


}
