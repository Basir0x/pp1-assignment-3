package ax.ha.pp1.smarthome.scene;

import ax.ha.pp1.smarthome.device.Device;
import ax.ha.pp1.smarthome.home.Home;

import java.util.List;

/**
 * Gemensamt för de åtgärder som kan gälla hela hemmet eller ett enda rum. Rummet är null när
 * åtgärden gäller hela hemmet.
 */
public abstract class RoomAction implements Action {

    private final String room;

    protected RoomAction(String room) {
        this.room = room;
    }

    /** Rummet åtgärden gäller, eller null för hela hemmet. */
    public final String getRoom() {
        return room;
    }

    /** Enheterna som åtgärden ska prövas mot: alla i hemmet eller alla i rummet. */
    protected final List<Device> targets(Home home) {
        return room == null ? home.devices() : home.devicesInRoom(room);
    }
}
