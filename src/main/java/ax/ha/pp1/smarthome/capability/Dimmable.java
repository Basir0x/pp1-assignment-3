package ax.ha.pp1.smarthome.capability;

/**
 * Förmågan att dimmas steglöst. En dimbar enhet kan alltid också tändas och släckas.
 */
public interface Dimmable extends Switchable {

    /**
     * Ställer in ljusstyrkan i procent. 0 släcker enheten, över 0 tänder den.
     *
     * @throws IllegalArgumentException om procent inte ligger i 0–100
     */
    void setBrightness(int percent);

    /** Ljusstyrkan i procent, 0–100. */
    int getBrightness();
}
