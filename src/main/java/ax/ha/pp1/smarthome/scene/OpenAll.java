package ax.ha.pp1.smarthome.scene;

import ax.ha.pp1.smarthome.capability.Openable;
import ax.ha.pp1.smarthome.device.Device;
import ax.ha.pp1.smarthome.home.Home;

/**
 * Öppnar alla persienner, i hela hemmet eller i ett rum, till en viss procent.
 */
public class OpenAll extends RoomAction {

    private final int percent;

    /**
     * @param percent hur öppna persiennerna ska bli, 0–100
     * @param room    rummet åtgärden gäller, eller null för hela hemmet
     */
    public OpenAll(int percent, String room) {
        super(room);
        this.percent = percent;
    }

    @Override
    public int apply(Home home) {
        int affected = 0;
        for (Device device : targets(home)) {
            if (device instanceof Openable openable) {
                openable.open(percent);
                affected++;
            }
        }
        return affected;
    }
}
