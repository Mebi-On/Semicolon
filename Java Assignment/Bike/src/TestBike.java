import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;


class TestNumberGuessingApp {
    private Bike bike;


    @BeforeEach
    void setUp() {
        bike = new Bike(false, 20);
    }

    @Test
    void testIfTheBikeIsOn() {
        assertFalse(bike.isBikeOn());
    }

    @Test
    void testIfBikeIsOffAfterTurningOn(){
        bike.turnBikeOff(true);
        assertFalse(bike.isBikeOn());
    }

    @Test
    void testIfBikeIsOnAfterTurningOff(){
        bike.turnBikeOff(true);
        bike.turnBikeOn(true);
        boolean actual = (bike.isBikeOn());
        assertTrue(actual);
    }

    @Test
    void testBikeSpeedSetToBelow0(){
        bike.turnBikeOn(true);
        bike.setSpeed(-5);
        assertEquals(0, bike.getSpeed());
    }

    @Test
    void testBikeSpeedSetToAbove200(){
        bike.turnBikeOn(true);
        bike.setSpeed(250);
        assertEquals(200, bike.getSpeed());
    }

    @Test
    void testIfBikeAccelerationGear1(){
        bike.turnBikeOn(true);
        bike.setSpeed(17);
        int initialSpeed = bike.getSpeed();
        bike.acceleration();
        assertEquals(initialSpeed + 1, bike.getSpeed());
    }

    @Test
    void testIfBikeAccelerationGear2(){
        bike.turnBikeOn(true);
        bike.setSpeed(23);
        int initialSpeed = bike.getSpeed();
        bike.acceleration();
        assertEquals(initialSpeed + 2, bike.getSpeed());
    }

    @Test
    void testIfBikeAccelerationGear3(){
        bike.turnBikeOn(true);
        bike.setSpeed(35);
        int initialSpeed = bike.getSpeed();
        bike.acceleration();
        assertEquals(initialSpeed + 3, bike.getSpeed());
    }

    @Test
    void testIfBikeAccelerationGear4(){
        bike.turnBikeOn(true);
        bike.setSpeed(44);
        int initialSpeed = bike.getSpeed();
        bike.acceleration();
        assertEquals(initialSpeed + 4, bike.getSpeed());
    }

    @Test
    void testIfBikeDeccelerationGear1(){
        bike.turnBikeOn(true);
        bike.setSpeed(17);
        int initialSpeed = bike.getSpeed();
        bike.decceleration();
        assertEquals(initialSpeed - 1, bike.getSpeed());
    }

    @Test
    void testIfBikeDeccelerationGear2(){
        bike.turnBikeOn(true);
        bike.setSpeed(23);
        int initialSpeed = bike.getSpeed();
        bike.decceleration();
        assertEquals(initialSpeed - 2, bike.getSpeed());
    }

    @Test
    void testIfBikeDeccelerationGear3(){
        bike.turnBikeOn(true);
        bike.setSpeed(35);
        int initialSpeed = bike.getSpeed();
        bike.decceleration();
        assertEquals(initialSpeed - 3, bike.getSpeed());
    }

    @Test
    void testIfBikeDeccelerationGear4(){
        bike.turnBikeOn(true);
        bike.setSpeed(44);
        int initialSpeed = bike.getSpeed();
        bike.decceleration();
        assertEquals(initialSpeed - 4, bike.getSpeed());
    }
}