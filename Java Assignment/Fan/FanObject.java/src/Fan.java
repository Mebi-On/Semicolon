class Fan{
    private boolean isOn;
    private boolean isTurning;
    private int speed;

    Fan(boolean isOn, boolean isTurning, int speed){
        this.isOn = isOn;
        this.isTurning = isTurning;
        this.speed = speed;
    }

    public boolean getIsOn() {
        return isOn;
    }

    public boolean getIsTurning(){
        return isTurning;
    }

    public int getSpeed(){
        return speed;
    }

    public boolean turnOnOff(boolean onOff) {
        if (this.isOn == onOff) {
            System.out.printf("Fan is already %s\n", onOff ? "ON" : "OFF");
            return isOn;
        }
        this.isOn = onOff;
        if(!isOn){
            this.isTurning = false;
            this.speed = 0;
        }
        System.out.printf("Fan turned %s\n", onOff ? "ON" : "OFF");
        return isOn;
    }


    public boolean setTurning(boolean turning) {
        if(!isOn){
            System.out.println("Fan is Off");
            return isTurning;
        }
        if (isTurning == turning){
            System.out.printf("Fan is already %s\n", turning);
            return isTurning;
        }
        this.isTurning = turning;
        System.out.printf("Fan is now %s\n", turning ? "TURNING" : "NOT TURNING");
        return isTurning;
    }

    public int setSpeed(int speed){
        if (!isOn){
            System.out.println("Fan is Off");
            return speed;
        }
        if (speed > 0 && speed <= 5){
            this.speed = speed;
            System.out.printf("Speed has been set to %d\n", speed);
            return speed;
        }
        System.out.println("Speed must be between 1-5");
        return speed;
    }

    @Override
    public String toString() {
        if (!isOn) {
            return "Fan is OFF";
        }
        return String.format("Fan is ON, %s, speed %d",
                isTurning ? "TURNING" : "STOPPED", speed);
    }
}