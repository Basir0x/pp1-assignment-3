package ax.ha.pp1.smarthome.home;

import ax.ha.pp1.smarthome.device.DoorLock;
import ax.ha.pp1.smarthome.device.Lamp;
import ax.ha.pp1.smarthome.device.MotionSensor;
import ax.ha.pp1.smarthome.device.WallSocket;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Hemmet ska hålla id:n unika, hitta enheter med id och rum och lista de batteridrivna enheter som
 * har mindre än 20 procent kvar.
 */
class HomeTest {

    private Home home;
    private DoorLock ytterdorr;
    private MotionSensor rorelsesensor;

    @BeforeEach
    void setUp() {
        home = new Home();

        home.addDevice(new Lamp("hall-tak", "Taklampa", "Hall"));
        ytterdorr = new DoorLock("hall-ytterdorr", "Ytterdörr", "Hall", 15);
        home.addDevice(ytterdorr);

        home.addDevice(new Lamp("sovrum-sang", "Sänglampa", "Sovrum"));
        home.addDevice(new DoorLock("sovrum-altandorr", "Altandörr", "Sovrum", 55));

        home.addDevice(new WallSocket("kok-kaffe", "Kaffebryggare", "Kök"));
        rorelsesensor = new MotionSensor("kok-rorelse", "Rörelsesensor", "Kök", 12);
        home.addDevice(rorelsesensor);
    }

    @Test
    void tvaEnheterMedSammaIdAvvisas() {
        Lamp dubblett = new Lamp("hall-tak", "Annan lampa", "Kök");

        assertThrows(IllegalArgumentException.class, () -> home.addDevice(dubblett));
    }

    @Test
    void enhetHittasMedId() {
        assertSame(ytterdorr, home.findById("hall-ytterdorr"));
    }

    @Test
    void okantIdGerNull() {
        assertNull(home.findById("finns-inte"));
    }

    @Test
    void allaEnheterIRummetReturneras() {
        assertEquals(2, home.devicesInRoom("Hall").size());
        assertEquals(2, home.devicesInRoom("Kök").size());
        assertEquals(0, home.devicesInRoom("Vind").size());
    }

    @Test
    void baraEnheterUnderTjugoProcentReturneras() {
        var slut = home.lowBatteryDevices();

        assertEquals(2, slut.size());
        assertEquals("hall-ytterdorr", slut.get(0).getId());
        assertEquals("kok-rorelse", slut.get(1).getId());
    }

    @Test
    void hemmetReturnerarAllaEnheter() {
        assertEquals(6, home.devices().size());
    }
}
