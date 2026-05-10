public class AirConditioner {

    private boolean isOn;
    private int temperature;
    private static final int MIN_TEMP = 16;
    private static final int MAX_TEMP = 30;


    public AirConditioner() {
        this.isOn = false;
        this.temperature = 24;
    }

    public void turnAirConditionerOn(){this.isOn = true;}

    public void turnAirConditionerOff(){ this.isOn = false;}

    public boolean isAirConditionerOn(){
        return this.isOn;
    }

    public int getTemperature(){
        if (isOn) return this.temperature;
        else return 0;
    }

    public int validTemperature(int newTemperature){
        if (newTemperature < MIN_TEMP) return MIN_TEMP;
        else if (newTemperature > MAX_TEMP) return MAX_TEMP;
        return newTemperature;
    }

    public void setTemperature(int newTemperature){
        if (isOn) this.temperature = validTemperature(newTemperature);
        else this.temperature = 0;
    }
}
