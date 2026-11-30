package ax.ha.pp1.smarthome.capability;

/**
 * Förmågan att tändas och släckas. Har en lampa, en dimbar lampa och ett vägguttag.
 */
public interface Switchable {

    /** Tänder enheten. */
    void turnOn();

    /** Släcker enheten. */
    void turnOff();

    /** Sant om enheten är på. */
    boolean isOn();
}
