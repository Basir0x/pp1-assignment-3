Här är ett förslag på en ren, utbyggbar design i Java som uppfyller kraven.

### Övergripande princip
Vi använder **Capability-interfaces** (ISP) i stället för en stor Device-hierarki. Enheter implementerar bara de beteenden de faktiskt har. Scener arbetar enbart mot capability-interfaces, aldrig mot konkreta klasser. Då kan man nästa år lägga till `SmartBlind` (eller vad som helst) utan att röra befintliga scener eller annan kod.

---

### Paket `capability`

```java
public interface Switchable {
    void turnOn();
    void turnOff();
    boolean isOn();
}

public interface Dimmable extends Switchable {
    /** 0–100. 0 = av. */
    void setBrightness(int percent);
    int getBrightness();
}

public interface TemperatureControllable {
    /** Måste ligga i intervallet 5–30. */
    void setTargetTemperature(double celsius);
    double getTargetTemperature();
}

public interface Lockable {
    void lock();
    void unlock();
    boolean isLocked();
}

public interface MotionSensing {
    void activate();
    void deactivate();
    boolean isActivated();
    boolean isMotionDetected();   // kan vara en simulering eller verklig sensor
}

public interface BatteryPowered {
    /** 0–100 */
    int getBatteryLevel();
}
```

---

### Paket `device`

```java
public abstract class Device {
    private final String id;          // UUID – unikt även om namnen är lika
    private final String name;
    private final String roomName;    // eller referens till Room

    protected Device(String name, String roomName) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.roomName = roomName;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getRoomName() { return roomName; }

    @Override
    public boolean equals(Object o) { /* baserat på id */ }
    @Override
    public int hashCode() { /* baserat på id */ }
}

// Konkreta enheter – bara de capabilities de har
public class Light extends Device implements Switchable { ... }

public class DimmableLight extends Device implements Dimmable { ... }

public class Thermostat extends Device implements TemperatureControllable { ... }

public class SmartLock extends Device implements Lockable, BatteryPowered { ... }

public class MotionSensor extends Device implements MotionSensing, BatteryPowered { ... }

public class SmartOutlet extends Device implements Switchable { ... }
```

Alla konkreta klasser innehåller den enkla tillståndslogiken (boolean on, int brightness, double temperature, etc.) och validering (t.ex. 5–30 °C, 0–100 %).

---

### Paket `home`

```java
public class Room {
    private final String name;
    private final List<Device> devices = new ArrayList<>();

    public void addDevice(Device d) { ... }
    public List<Device> getDevices() { ... }
    public String getName() { ... }
}

public class House {
    private final List<Room> rooms = new ArrayList<>();

    public void addRoom(Room r) { ... }

    /** Alla enheter i huset */
    public List<Device> getAllDevices() { ... }

    /** Enheter som har en viss capability */
    public <T> List<T> findDevices(Class<T> capability) {
        return getAllDevices().stream()
                .filter(capability::isInstance)
                .map(capability::cast)
                .toList();
    }

    /** Samma sak men begränsat till ett rum */
    public <T> List<T> findDevicesInRoom(String roomName, Class<T> capability) { ... }

    /** Batteri < 20 % */
    public List<BatteryPowered> getLowBatteryDevices() {
        return findDevices(BatteryPowered.class).stream()
                .filter(b -> b.getBatteryLevel() < 20)
                .toList();
    }
}
```

---

### Paket `scene`

```java
/** En enskild handling som kan utföras på huset */
@FunctionalInterface
public interface SceneAction {
    void execute(House house);
}

public class Scene {
    private final String name;
    private final List<SceneAction> actions;

    public Scene(String name, List<SceneAction> actions) {
        this.name = name;
        this.actions = List.copyOf(actions);
    }

    public void activate(House house) {
        actions.forEach(a -> a.execute(house));
    }

    public String getName() { return name; }
}

/** Fabrik / builder för att skapa scener enkelt */
public class SceneBuilder {
    private final String name;
    private final List<SceneAction> actions = new ArrayList<>();

    public SceneBuilder(String name) { this.name = name; }

    public SceneBuilder turnOffAllLightsAndOutlets() {
        actions.add(house ->
            house.findDevices(Switchable.class).forEach(Switchable::turnOff));
        return this;
    }

    public SceneBuilder lockAllDoors() {
        actions.add(house ->
            house.findDevices(Lockable.class).forEach(Lockable::lock));
        return this;
    }

    public SceneBuilder setAllThermostatsTo(double temp) {
        actions.add(house ->
            house.findDevices(TemperatureControllable.class)
                 .forEach(t -> t.setTargetTemperature(temp)));
        return this;
    }

    public SceneBuilder activateMotionSensors() {
        actions.add(house ->
            house.findDevices(MotionSensing.class).forEach(MotionSensing::activate));
        return this;
    }

    public SceneBuilder dimRoomTo(String roomName, int percent) {
        actions.add(house ->
            house.findDevicesInRoom(roomName, Dimmable.class)
                 .forEach(d -> d.setBrightness(percent)));
        return this;
    }

    public SceneBuilder turnOffRoom(String roomName) {
        actions.add(house ->
            house.findDevicesInRoom(roomName, Switchable.class)
                 .forEach(Switchable::turnOff));
        return this;
    }

    // ... fler färdiga hjälpmetoder efter behov

    public Scene build() {
        return new Scene(name, actions);
    }
}
```

Exempel på användning:

```java
Scene godnatt = new SceneBuilder("Godnatt")
    .turnOffAllLightsAndOutlets()
    .lockAllDoors()
    .setAllThermostatsTo(18)
    .activateMotionSensors()
    .build();

Scene filmkväll = new SceneBuilder("Filmkväll")
    .dimRoomTo("Vardagsrum", 20)
    .turnOffRoom("Kök")
    .build();
```

Användaren kan också skapa helt egna `SceneAction`-lambdas om de vill.

---

### Motivering till designen

| Krav | Hur det löses |
|------|---------------|
| Olika typer av lampor | `Light` (bara `Switchable`) vs `DimmableLight` (`Dimmable`) |
| Termostater, lås, sensor, uttag | Egna klasser som implementerar rätt interfaces |
| Batterinivå + lista < 20 % | `BatteryPowered` + `House.getLowBatteryDevices()` |
| Samma namn i olika rum | `Device` har stabilt `id` (UUID) + `roomName` |
| Scener som påverkar många enheter | `Scene` + `SceneAction` som arbetar mot capability-interfaces |
| Scener påverkar bara det som är meningsfullt | Eftersom vi bara anropar metoder på t.ex. `Dimmable` händer ingenting med ett lås |
| Utbyggbart utan omskrivning | Nya enheter (persienner, etc.) implementerar bara de interfaces de behöver. Befintliga scener fortsätter fungera |
| Användaren kan skapa egna scener | `SceneBuilder` + möjlighet att lägga till egna `SceneAction` |

Designen är enkel, tydlig och följer Open/Closed-principen – man utökar genom att lägga till nya klasser och interfaces, inte genom att ändra befintlig kod.
