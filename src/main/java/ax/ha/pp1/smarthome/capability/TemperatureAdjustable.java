package ax.ha.pp1.smarthome.capability;

/**
 * Förmågan att ställas in på en temperatur. Har termostaterna.
 */
public interface TemperatureAdjustable {

    /**
     * Ställer in önskad temperatur.
     *
     * @throws IllegalArgumentException om temperaturen inte ligger i 5–30 grader
     */
    void setTargetTemperature(int celsius);

    /** Önskad temperatur i grader. */
    int getTargetTemperature();
}
