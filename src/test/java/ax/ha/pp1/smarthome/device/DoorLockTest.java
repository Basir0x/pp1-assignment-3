package ax.ha.pp1.smarthome.device;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Låset ska avvisa batterinivåer utanför 0–100 och kunna låsas och låsas upp.
 */
class DoorLockTest {

    @Test
    void batterinivaOverHundraAvvisas() {
        assertThrows(IllegalArgumentException.class,
                () -> new DoorLock("hall-ytterdorr", "Ytterdörr", "Hall", 101));
    }

    @Test
    void batterinivaUnderNollAvvisas() {
        assertThrows(IllegalArgumentException.class,
                () -> new DoorLock("hall-ytterdorr", "Ytterdörr", "Hall", -1));
    }

    @Test
    void lasOchLasUpp() {
        DoorLock las = new DoorLock("hall-ytterdorr", "Ytterdörr", "Hall", 55);

        las.lock();
        assertTrue(las.isLocked());

        las.unlock();
        assertFalse(las.isLocked());
    }

    @Test
    void beskrivningenVisarLasOchBatteri() {
        DoorLock las = new DoorLock("hall-ytterdorr", "Ytterdörr", "Hall", 55);

        las.lock();

        assertEquals("Ytterdörr (Hall): låst, batteri 55 %", las.describe());
    }
}
