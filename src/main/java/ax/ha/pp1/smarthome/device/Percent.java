package ax.ha.pp1.smarthome.device;

/**
 * Hjälpklass för procentvärden. Kontrollerar att ett värde ligger mellan 0 och 100.
 */
final class Percent {

    private Percent() {
    }

    /**
     * @throws IllegalArgumentException om värdet ligger utanför 0–100
     */
    static int check(int value, String label) {
        if (value < 0 || value > 100) {
            throw new IllegalArgumentException(label + " måste vara 0-100, inte " + value);
        }
        return value;
    }
}
