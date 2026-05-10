public static void main(String[] args) {
    Fan fan = new Fan(false, false, 0);
    System.out.println(fan.toString());

    fan.turnOnOff(true);
    fan.setSpeed(3);
    fan.setTurning(true);
    System.out.println(fan.toString());

    fan.turnOnOff(false);
    fan.setSpeed(4);
}
