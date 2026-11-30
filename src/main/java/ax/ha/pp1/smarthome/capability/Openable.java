package ax.ha.pp1.smarthome.capability;

/**
 * Förmågan att öppnas stegvis. Har persiennen.
 */
public interface Openable {

    /**
     * Öppnar enheten till en viss procent. 0 är stängd och 100 är helt öppen.
     *
     * @throws IllegalArgumentException om procent inte ligger i 0–100
     */
    void open(int percent);

    /** Hur öppen enheten är i procent, 0–100. */
    int getOpening();
}
