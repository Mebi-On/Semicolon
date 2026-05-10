import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;


class TestNumberGuessingApp {
    private AirConditioner airConditioner;


    @BeforeEach
    void setUp() {
        airConditioner = new AirConditioner();
    }

    @Test
    void testIfTheACIsOff() {
        assertFalse(airConditioner.isAirConditionerOn());
    }

    @Test
    void testIfTheACIsOn() {
        airConditioner.turnAirConditionerOn();
        assertTrue(airConditioner.isAirConditionerOn());
    }

    @Test
    void testIfTheACIsOffAfterTurningOn() {
        airConditioner.turnAirConditionerOn();
        airConditioner.turnAirConditionerOff();
        assertFalse(airConditioner.isAirConditionerOn());
    }

    @Test
    void testWhenTemperatureIsIncreased() {
        airConditioner.turnAirConditionerOn();
        airConditioner.setTemperature(26);
        assertEquals(26, airConditioner.getTemperature());
    }

    @Test
    void testWhenTemperatureIsDecreased() {
        airConditioner.turnAirConditionerOn();
        airConditioner.setTemperature(18);
        assertEquals(18, airConditioner.getTemperature());
    }

    @Test
    void testWhenTemperatureIsIncreasedBeyond30() {
        airConditioner.turnAirConditionerOn();
        airConditioner.setTemperature(35);
        assertEquals(30, airConditioner.getTemperature());
    }

    @Test
    void testWhenTemperatureIsDecreasedBelow16() {
        airConditioner.turnAirConditionerOn();
        airConditioner.setTemperature(12);
        assertEquals(16, airConditioner.getTemperature());
    }
}

