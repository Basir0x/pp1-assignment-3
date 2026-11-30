package ax.ha.pp1.smarthome.scene;

import ax.ha.pp1.smarthome.device.DimmableLamp;
import ax.ha.pp1.smarthome.device.DoorLock;
import ax.ha.pp1.smarthome.device.Lamp;
import ax.ha.pp1.smarthome.home.Home;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Ett scenario ska bara påverka enheter med rätt förmåga, bara påverka det rum åtgärden gäller och
 * returnera antalet enheter som påverkades.
 */
class SceneTest {

    private Home home;
    private Lamp kokslampa;
    private DoorLock ytterdorr;
    private DimmableLamp golvlampa;

    @BeforeEach
    void setUp() {
        home = new Home();

        kokslampa = new Lamp("kok-tak", "Kökslampa", "Kök");
        kokslampa.turnOn();
        home.addDevice(kokslampa);

        ytterdorr = new DoorLock("hall-ytterdorr", "Ytterdörr", "Hall", 90);
        home.addDevice(ytterdorr);

        golvlampa = new DimmableLamp("vardagsrum-golv", "Golvlampa", "Vardagsrum");
        golvlampa.setBrightness(100);
        home.addDevice(golvlampa);
    }

    @Test
    void slackAlltPaverkarBaraEnheterSomKanSlackas() {
        Scene scen = new Scene("Godnatt");
        scen.addAction(new SwitchOff(null));

        int paverkade = scen.run(home);

        assertEquals(2, paverkade);
        assertFalse(kokslampa.isOn());
        assertFalse(golvlampa.isOn());
        assertFalse(ytterdorr.isLocked());
    }

    @Test
    void attDimmaEttLasGorIngenting() {
        Home baraLas = new Home();
        DoorLock las = new DoorLock("hall-ytterdorr", "Ytterdörr", "Hall", 90);
        baraLas.addDevice(las);

        Scene scen = new Scene("Test");
        scen.addAction(new DimTo(20, null));

        assertEquals(0, scen.run(baraLas));
        assertFalse(las.isLocked());
    }

    @Test
    void atgardForEttRumPaverkarInteAndraRum() {
        Scene scen = new Scene("Filmkväll");
        scen.addAction(new DimTo(20, "Vardagsrum"));

        int paverkade = scen.run(home);

        assertEquals(1, paverkade);
        assertEquals(20, golvlampa.getBrightness());
        assertTrue(kokslampa.isOn());
    }

    @Test
    void antaletPaverkadeEnheterSummeras() {
        Scene scen = new Scene("Allt");
        scen.addAction(new SwitchOff(null));
        scen.addAction(new SetTemperature(18, null));
        scen.addAction(new LockAll(null));

        assertEquals(3, scen.run(home));
        assertTrue(ytterdorr.isLocked());
    }

    @Test
    void scenarioUtanNamnAvvisas() {
        assertThrows(IllegalArgumentException.class, () -> new Scene(" "));
    }
}
