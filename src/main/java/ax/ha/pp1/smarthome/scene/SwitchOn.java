package ax.ha.pp1.smarthome.scene;

import ax.ha.pp1.smarthome.capability.Switchable;
import ax.ha.pp1.smarthome.device.Device;
import ax.ha.pp1.smarthome.home.Home;

/**
 * Tänder alla enheter som kan tändas, i hela hemmet eller i ett rum.
 */
public class SwitchOn extends RoomAction {

    /** @param room rummet åtgärden gäller, eller null för hela hemmet */
    public SwitchOn(String room) {
        super(room);
    }

    @Override
    public int apply(Home home) {
        int affected = 0;
        for (Device device : targets(home)) {
            if (device instanceof Switchable switchable) {
                switchable.turnOn();
                affected++;
            }
        }
        return affected;
    }
}
