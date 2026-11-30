package ax.ha.pp1.smarthome.scene;

import ax.ha.pp1.smarthome.capability.Dimmable;
import ax.ha.pp1.smarthome.device.Device;
import ax.ha.pp1.smarthome.home.Home;

/**
 * Dimmar alla enheter som kan dimmas, i hela hemmet eller i ett rum, till en ljusstyrka i procent.
 * En enhet som inte är {@link Dimmable} lämnas orörd, så att till exempel ett lås inte påverkas.
 */
public class DimTo extends RoomAction {

    private final int percent;

    /**
     * @param percent ljusstyrkan i procent
     * @param room    rummet åtgärden gäller, eller null för hela hemmet
     */
    public DimTo(int percent, String room) {
        super(room);
        this.percent = percent;
    }

    @Override
    public int apply(Home home) {
        int affected = 0;
        for (Device device : targets(home)) {
            if (device instanceof Dimmable dimmable) {
                dimmable.setBrightness(percent);
                affected++;
            }
        }
        return affected;
    }
}
