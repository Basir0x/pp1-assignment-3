package ax.ha.pp1.smarthome.capability;

/**
 * Förmågan att låsas och låsas upp. Har dörrlåsen.
 */
public interface Lockable {

    /** Låser enheten. */
    void lock();

    /** Låser upp enheten. */
    void unlock();

    /** Sant om enheten är låst. */
    boolean isLocked();
}
