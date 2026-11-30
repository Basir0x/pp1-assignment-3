package ax.ha.pp1.smarthome.device;

import ax.ha.pp1.smarthome.capability.BatteryPowered;
import ax.ha.pp1.smarthome.capability.Lockable;

/**
 * Ett smart dörrlås. Det kan låsas och låsas upp, och det går på batteri.
 */
public class DoorLock extends Device implements Lockable, BatteryPowered {

    private boolean locked;
    private final int batteryLevel;

    /**
     * @throws IllegalArgumentException om batterinivån ligger utanför 0–100
     */
    public DoorLock(String id, String name, String room, int batteryLevel) {
        super(id, name, room);
        this.batteryLevel = Percent.check(batteryLevel, "Batterinivån");
    }

    @Override
    public void lock() {
        locked = true;
    }

    @Override
    public void unlock() {
        locked = false;
    }

    @Override
    public boolean isLocked() {
        return locked;
    }

    @Override
    public int getBatteryLevel() {
        return batteryLevel;
    }

    @Override
    protected String state() {
        return (locked ? "låst" : "olåst") + ", batteri " + batteryLevel + " %";
    }
}
