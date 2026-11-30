package ax.ha.pp1.smarthome.device;

import ax.ha.pp1.smarthome.capability.Dimmable;

/**
 * En lampa som också kan dimmas. Den ärver tända och släck från {@link Lamp} och lägger till
 * ljusstyrkan. Att dimma till 0 släcker lampan, att dimma till över 0 tänder den.
 */
public class DimmableLamp extends Lamp implements Dimmable {

    private int brightness = 100;

    public DimmableLamp(String id, String name, String room) {
        super(id, name, room);
    }

    @Override
    public void setBrightness(int percent) {
        brightness = Percent.check(percent, "Ljusstyrkan");
        if (brightness > 0) {
            turnOn();
        } else {
            turnOff();
        }
    }

    @Override
    public int getBrightness() {
        return brightness;
    }

    @Override
    protected String state() {
        return isOn() ? "på, " + brightness + " %" : "av";
    }
}
