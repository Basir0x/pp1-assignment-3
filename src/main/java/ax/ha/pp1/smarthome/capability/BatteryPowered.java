package ax.ha.pp1.smarthome.capability;

/**
 * Förmågan att gå på batteri. Har låsen och rörelsesensorn.
 */
public interface BatteryPowered {

    /** Batterinivån i procent, 0–100. */
    int getBatteryLevel();
}
