package ax.ha.pp1.smarthome.device;

import ax.ha.pp1.smarthome.capability.Switchable;

/**
 * En vanlig lampa som bara kan tändas och släckas.
 */
public class Lamp extends Device implements Switchable {

    private boolean on;

    public Lamp(String id, String name, String room) {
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
