package ax.ha.pp1.smarthome.device;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Den dimbara lampan ska avvisa ljusstyrkor utanför 0–100 och tändas när den dimmas.
 */
class DimmableLampTest {

    @Test
    void ljusstyrkaUnderNollAvvisas() {
        DimmableLamp lampa = new DimmableLamp("vardagsrum-golv", "Golvlampa", "Vardagsrum");

        assertThrows(IllegalArgumentException.class, () -> lampa.setBrightness(-1));
    }

    @Test
    void ljusstyrkaOverHundraAvvisas() {
        DimmableLamp lampa = new DimmableLamp("vardagsrum-golv", "Golvlampa", "Vardagsrum");

        assertThrows(IllegalArgumentException.class, () -> lampa.setBrightness(101));
    }

    @Test
    void dimningTillTjugoTanderLampan() {
        DimmableLamp lampa = new DimmableLamp("vardagsrum-golv", "Golvlampa", "Vardagsrum");

        lampa.setBrightness(20);

        assertTrue(lampa.isOn());
        assertEquals(20, lampa.getBrightness());
        assertEquals("Golvlampa (Vardagsrum): på, 20 %", lampa.describe());
    }

    @Test
    void dimningTillNollSlackerLampan() {
        DimmableLamp lampa = new DimmableLamp("vardagsrum-golv", "Golvlampa", "Vardagsrum");

        lampa.setBrightness(0);

        assertFalse(lampa.isOn());
    }
}
