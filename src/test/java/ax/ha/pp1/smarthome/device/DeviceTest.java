package ax.ha.pp1.smarthome.device;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Enheterna ska avvisa ogiltiga värden. Här prövas det gemensamma i {@link Device} och att
 * beskrivningen av läget blir rätt.
 */
class DeviceTest {

    @Test
    void tomtIdAvvisas() {
        var e = assertThrows(IllegalArgumentException.class, () -> new Lamp(" ", "Taklampa", "Hall"));
        assertTrue(e.getMessage().contains("Id"));
    }

    @Test
    void tomtNamnAvvisas() {
        var e = assertThrows(IllegalArgumentException.class, () -> new Lamp("hall-tak", "", "Hall"));
        assertTrue(e.getMessage().contains("Namn"));
    }

    @Test
    void tomtRumAvvisas() {
        var e = assertThrows(IllegalArgumentException.class, () -> new Lamp("hall-tak", "Taklampa", null));
        assertTrue(e.getMessage().contains("Rum"));
    }

    @Test
    void beskrivningenVisarNamnRumOchLage() {
        Lamp lamp = new Lamp("hall-tak", "Taklampa", "Hall");
        lamp.turnOn();

        assertEquals("Taklampa (Hall): på", lamp.describe());
    }

    @Test
    void sammaNamnMenOlikaId() {
        Lamp iHall = new Lamp("hall-tak", "Taklampa", "Hall");
        Lamp iKok = new Lamp("kok-tak", "Taklampa", "Kök");

        assertEquals(iHall.getName(), iKok.getName());
        assertNotEquals(iHall.getId(), iKok.getId());
    }
}
