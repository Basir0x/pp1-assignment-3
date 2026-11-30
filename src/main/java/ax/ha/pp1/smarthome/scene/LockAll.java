package ax.ha.pp1.smarthome.scene;

import ax.ha.pp1.smarthome.capability.Lockable;
import ax.ha.pp1.smarthome.device.Device;
import ax.ha.pp1.smarthome.home.Home;

/**
 * Låser alla lås, i hela hemmet eller i ett rum.
 */
public class LockAll extends RoomAction {

    /** @param room rummet åtgärden gäller, eller null för hela hemmet */
    public LockAll(String room) {
        super(room);
    }

    @Override
    public int apply(Home home) {
        int affected = 0;
        for (Device device : targets(home)) {
            if (device instanceof Lockable lockable) {
                lockable.lock();
                affected++;
            }
        }
        return affected;
    }
}
