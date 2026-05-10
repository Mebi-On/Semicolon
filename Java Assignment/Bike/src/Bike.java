public class Bike {
    private boolean isOn;
    private int speed;
    private int gear;


    public Bike (boolean isOn, int speed) {
        this.isOn = isOn;
        this.speed = speed;
    }

    public boolean isBikeOn(){
        return this.isOn;
    }

    public boolean turnBikeOn(boolean turnBikeOn){
        if (turnBikeOn == isBikeOn()){
            return false; //Bike already ON
        }
        return this.isOn = true;
    }

    public boolean turnBikeOff(boolean turnBikeOff){
        if (!turnBikeOff == isBikeOn()){
            return false; //Bike already OFF
        }
        return this.isOn = false;
    }

    public int getSpeed(){
        return this.speed;
    }

    public void setSpeed(int new_speed){
        if (isOn) {
            this.speed = validSpeed(new_speed);
            findGear();
        }
    }

    public int validSpeed(int new_speed){
        if (new_speed < 0) return 0;
        else if (new_speed > 200) return 200;
        return new_speed;
    }

    public void findGear(){
        if (this.speed >= 0 && this.speed <= 20) {
            this.gear = 1;
        } else if (this.speed <= 30) {
            this.gear = 2;
        } else if (this.speed <= 40) {
            this.gear = 3;
        } else {
            this.gear = 4;
        }
    }

    public int getGear(){
        findGear();
        return this.gear;
    }

    public void acceleration(){
        if (isOn) {
            if (gear == 1) this.speed = validSpeed(this.speed + 1);
            else if (gear == 2) this.speed = validSpeed(this.speed + 2);
            else if (gear == 3) this.speed = validSpeed(this.speed + 3);
            else if (gear == 4) this.speed = validSpeed(this.speed + 4);
            findGear();
        }
    }

    public void decceleration(){
        if (isOn) {
            if (gear == 1) this.speed = validSpeed(this.speed - 1);
            else if (gear == 2) this.speed = validSpeed(this.speed - 2);
            else if (gear == 3) this.speed = validSpeed(this.speed - 3);
            else if (gear == 4) this.speed = validSpeed(this.speed - 4);
            findGear();
        }
    }
}
