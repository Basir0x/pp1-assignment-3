package ax.ha.pp1.smarthome.scene;

import ax.ha.pp1.smarthome.capability.TemperatureAdjustable;
import ax.ha.pp1.smarthome.device.Device;
import ax.ha.pp1.smarthome.home.Home;

/**
 * Ställer in temperaturen på alla termostater, i hela hemmet eller i ett rum.
 */
public class SetTemperature extends RoomAction {

    private final int celsius;

    /**
     * @param celsius temperaturen i grader
     * @param room    rummet åtgärden gäller, eller null för hela hemmet
     */
    public SetTemperature(int celsius, String room) {
        super(room);
        this.celsius = celsius;
    }

    @Override
    public int apply(Home home) {
        int affected = 0;
        for (Device device : targets(home)) {
            if (device instanceof TemperatureAdjustable thermostat) {
                thermostat.setTargetTemperature(celsius);
                affected++;
            }
        }
        return affected;
    }
}
