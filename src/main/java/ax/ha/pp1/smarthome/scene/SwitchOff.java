package ax.ha.pp1.smarthome.scene;

import ax.ha.pp1.smarthome.capability.Switchable;
import ax.ha.pp1.smarthome.device.Device;
import ax.ha.pp1.smarthome.home.Home;

/**
 * Släcker alla enheter som kan släckas, i hela hemmet eller i ett rum. En enhet som inte är
 * {@link Switchable} lämnas orörd.
 */
public class SwitchOff extends RoomAction {

    /** @param room rummet åtgärden gäller, eller null för hela hemmet */
    public SwitchOff(String room) {
        super(room);
    }

    @Override
    public int apply(Home home) {
        int affected = 0;
        for (Device device : targets(home)) {
            if (device instanceof Switchable switchable) {
                switchable.turnOff();
                affected++;
            }
        }
        return affected;
    }
}
