package ax.ha.pp1.smarthome.device;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Termostaten ska bara ta emot temperaturer mellan 5 och 30 grader.
 */
class ThermostatTest {

    @Test
    void temperaturUnderFemAvvisas() {
        assertThrows(IllegalArgumentException.class,
                () -> new Thermostat("sovrum-termostat", "Termostat", "Sovrum", 4));
    }

    @Test
    void temperaturOverTrettioAvvisas() {
        assertThrows(IllegalArgumentException.class,
                () -> new Thermostat("sovrum-termostat", "Termostat", "Sovrum", 31));
    }

    @Test
    void temperaturUtanforOmradetAvvisasAvenNarDenAndras() {
        Thermostat termostat = new Thermostat("sovrum-termostat", "Termostat", "Sovrum", 20);

        assertThrows(IllegalArgumentException.class, () -> termostat.setTargetTemperature(31));
        assertEquals(20, termostat.getTargetTemperature());
    }

    @Test
    void temperaturenSparas() {
        Thermostat termostat = new Thermostat("sovrum-termostat", "Termostat", "Sovrum", 20);

        termostat.setTargetTemperature(18);

        assertEquals(18, termostat.getTargetTemperature());
        assertEquals("Termostat (Sovrum): 18 °C", termostat.describe());
    }
}
