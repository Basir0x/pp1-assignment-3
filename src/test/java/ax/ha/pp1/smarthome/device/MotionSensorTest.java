package ax.ha.pp1.smarthome.device;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Rörelsesensorn ska bara registrera rörelse när den är aktiverad.
 */
class MotionSensorTest {

    @Test
    void registrerarIngenRorelseNarDenArAvaktiverad() {
        MotionSensor sensor = new MotionSensor("hall-rorelse", "Rörelsesensor", "Hall", 80);

        assertFalse(sensor.detectMotion());
    }

    @Test
    void registrerarRorelseNarDenArAktiverad() {
        MotionSensor sensor = new MotionSensor("hall-rorelse", "Rörelsesensor", "Hall", 80);

        sensor.activate();

        assertTrue(sensor.isActive());
        assertTrue(sensor.detectMotion());
    }

    @Test
    void registrerarIngenRorelseEfterAttDenAvaktiverats() {
        MotionSensor sensor = new MotionSensor("hall-rorelse", "Rörelsesensor", "Hall", 80);
        sensor.activate();

        sensor.deactivate();

        assertFalse(sensor.isActive());
        assertFalse(sensor.detectMotion());
    }

    @Test
    void batterinivaOverHundraAvvisas() {
        assertThrows(IllegalArgumentException.class,
                () -> new MotionSensor("hall-rorelse", "Rörelsesensor", "Hall", 101));
    }
}
