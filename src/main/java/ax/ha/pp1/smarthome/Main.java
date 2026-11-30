package ax.ha.pp1.smarthome;

import ax.ha.pp1.smarthome.device.Blind;
import ax.ha.pp1.smarthome.device.Device;
import ax.ha.pp1.smarthome.device.DimmableLamp;
import ax.ha.pp1.smarthome.device.DoorLock;
import ax.ha.pp1.smarthome.device.Lamp;
import ax.ha.pp1.smarthome.device.MotionSensor;
import ax.ha.pp1.smarthome.device.Thermostat;
import ax.ha.pp1.smarthome.device.WallSocket;
import ax.ha.pp1.smarthome.home.Home;
import ax.ha.pp1.smarthome.scene.ActivateMotion;
import ax.ha.pp1.smarthome.scene.DimTo;
import ax.ha.pp1.smarthome.scene.LockAll;
import ax.ha.pp1.smarthome.scene.OpenAll;
import ax.ha.pp1.smarthome.scene.Scene;
import ax.ha.pp1.smarthome.scene.SetTemperature;
import ax.ha.pp1.smarthome.scene.SwitchOff;
import ax.ha.pp1.smarthome.scene.SwitchOn;

import java.util.List;

/**
 * Visar att smarta hemmet fungerar: bygger ett hem, skriver ut enheterna rum för rum, visar vilka
 * som behöver nya batterier och kör scenarierna Filmkväll och Godnatt.
 */
public class Main {

    private static final List<String> ROOMS = List.of("Hall", "Vardagsrum", "Sovrum", "Kök");

    public static void main(String[] args) {
        Home home = buildHome();

        System.out.println("Hemmet hos familjen Lindqvist");
        printHome(home);
        printLowBattery(home);

        run(home, filmkval());
        run(home, godnatt());
        run(home, morgon());
    }

    /** Ett hem med minst en enhet av varje slag, i fyra rum. */
    private static Home buildHome() {
        Home home = new Home();

        Lamp taklampa = new Lamp("hall-tak", "Taklampa", "Hall");
        taklampa.turnOn();
        home.addDevice(taklampa);
        home.addDevice(new MotionSensor("hall-rorelse", "Rörelsesensor", "Hall", 12));
        home.addDevice(new DoorLock("hall-ytterdorr", "Ytterdörr", "Hall", 55));

        DimmableLamp golvlampa = new DimmableLamp("vardagsrum-golv", "Golvlampa", "Vardagsrum");
        golvlampa.setBrightness(60);
        home.addDevice(golvlampa);
        home.addDevice(new Thermostat("vardagsrum-termostat", "Termostat", "Vardagsrum", 21));
        home.addDevice(new Blind("vardagsrum-persienn", "Persienn", "Vardagsrum"));

        home.addDevice(new DimmableLamp("sovrum-sang", "Sänglampa", "Sovrum"));
        home.addDevice(new Thermostat("sovrum-termostat", "Termostat", "Sovrum", 19));
        DoorLock altandorr = new DoorLock("sovrum-altandorr", "Altandörr", "Sovrum", 15);
        altandorr.lock();
        home.addDevice(altandorr);
        home.addDevice(new Blind("sovrum-persienn", "Persienn", "Sovrum"));

        Lamp koksLampa = new Lamp("kok-tak", "Kökslampa", "Kök");
        koksLampa.turnOn();
        home.addDevice(koksLampa);
        WallSocket kaffebryggare = new WallSocket("kok-kaffe", "Kaffebryggare", "Kök");
        kaffebryggare.turnOn();
        home.addDevice(kaffebryggare);

        return home;
    }

    /** Dimmar lamporna i vardagsrummet till 20 procent och släcker i köket. */
    private static Scene filmkval() {
        Scene scene = new Scene("Filmkväll");
        scene.addAction(new DimTo(20, "Vardagsrum"));
        scene.addAction(new SwitchOff("Kök"));
        return scene;
    }

    /** Släcker allt, låser alla dörrar, sänker värmen till 18 grader och aktiverar sensorn. */
    private static Scene godnatt() {
        Scene scene = new Scene("Godnatt");
        scene.addAction(new SwitchOff(null));
        scene.addAction(new SetTemperature(18, null));
        scene.addAction(new LockAll(null));
        scene.addAction(new ActivateMotion(null));
        return scene;
    }

    /** Öppnar alla persienner och tänder i köket. */
    private static Scene morgon() {
        Scene scene = new Scene("Morgon");
        scene.addAction(new OpenAll(100, null));
        scene.addAction(new SwitchOn("Kök"));
        return scene;
    }

    private static void run(Home home, Scene scene) {
        System.out.println("Kör " + scene.getName());
        int affected = scene.run(home);
        System.out.println("  " + scene.getName() + " påverkade " + affected + " enheter.");
        printHome(home);
    }

    private static void printHome(Home home) {
        for (String room : ROOMS) {
            System.out.println();
            System.out.println(room);
            for (Device device : home.devicesInRoom(room)) {
                System.out.println("  " + device.describe());
            }
        }
        System.out.println();
    }

    private static void printLowBattery(Home home) {
        System.out.println("Behöver nya batterier (under " + Home.LOW_BATTERY_PERCENT + " %):");
        List<Device> low = home.lowBatteryDevices();
        if (low.isEmpty()) {
            System.out.println("  inga");
        }
        for (Device device : low) {
            System.out.println("  " + device.describe());
        }
        System.out.println();
    }
}
