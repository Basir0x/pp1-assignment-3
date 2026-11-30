package ax.ha.pp1.smarthome.scene;

import ax.ha.pp1.smarthome.home.Home;

/**
 * En åtgärd som ett scenario utför. En åtgärd är ett objekt, så att ett scenario kan sättas ihop av
 * en räcka åtgärder utan att någon klass behöver ändras.
 */
public interface Action {

    /**
     * Utför åtgärden på alla enheter den gäller.
     *
     * @return antalet enheter som påverkades
     */
    int apply(Home home);
}
