package ax.ha.pp1.smarthome.device;

import ax.ha.pp1.smarthome.capability.Switchable;

/**
 * Ett smart vägguttag. Det slås på och av precis som en lampa, men det är ingen lampa – därför
 * ärver det {@link Device} direkt och realiserar {@link Switchable}.
 */
public class WallSocket extends Device implements Switchable {

    private boolean on;

    public WallSocket(String id, String name, String room) {
        super(id, name, room);
    }

    @Override
    public void turnOn() {
        on = true;
    }

    @Override
    public void turnOff() {
        on = false;
    }

    @Override
    public boolean isOn() {
        return on;
    }

    @Override
    protected String state() {
        return on ? "på" : "av";
    }
}
