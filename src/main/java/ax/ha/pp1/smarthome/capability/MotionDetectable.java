package ax.ha.pp1.smarthome.capability;

/**
 * Förmågan att känna av rörelse. Har rörelsesensorn.
 */
public interface MotionDetectable {

    /** Aktiverar sensorn, så att den börjar registrera rörelse. */
    void activate();

    /** Avaktiverar sensorn, så att den slutar registrera rörelse. */
    void deactivate();

    /** Sant om sensorn är aktiverad. */
    boolean isActive();

    /**
     * Registrerar en rörelse.
     *
     * @return true om sensorn var aktiverad och rörelsen registrerades, annars false
     */
    boolean detectMotion();
}
