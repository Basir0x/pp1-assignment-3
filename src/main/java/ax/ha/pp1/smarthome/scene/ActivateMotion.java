package ax.ha.pp1.smarthome.scene;

import ax.ha.pp1.smarthome.capability.MotionDetectable;
import ax.ha.pp1.smarthome.device.Device;
import ax.ha.pp1.smarthome.home.Home;

/**
 * Aktiverar alla rörelsesensorer, i hela hemmet eller i ett rum.
 */
public class ActivateMotion extends RoomAction {

    /** @param room rummet åtgärden gäller, eller null för hela hemmet */
    public ActivateMotion(String room) {
        super(room);
    }

    @Override
    public int apply(Home home) {
        int affected = 0;
        for (Device device : targets(home)) {
            if (device instanceof MotionDetectable sensor) {
                sensor.activate();
                affected++;
            }
        }
        return affected;
    }
}
