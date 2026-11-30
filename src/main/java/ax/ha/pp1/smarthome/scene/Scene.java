package ax.ha.pp1.smarthome.scene;

import ax.ha.pp1.smarthome.home.Home;

import java.util.ArrayList;
import java.util.List;

/**
 * Ett scenario: ett namn och en räcka åtgärder som utförs på hemmets enheter.
 *
 * <p>Ett scenario känner bara till {@link Action} och {@link Home}, aldrig någon konkret enhetsklass.
 * Nya scenarier sätts ihop av nya åtgärdsobjekt, utan att den här klassen ändras.
 */
public class Scene {

    private final String name;
    private final List<Action> actions = new ArrayList<>();

    /**
     * @throws IllegalArgumentException om scenariot inte har något namn
     */
    public Scene(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Scenariot måste ha ett namn");
        }
        this.name = name;
    }

    public String getName() {
        return name;
    }

    /** @throws IllegalArgumentException om åtgärden är null */
    public void addAction(Action action) {
        if (action == null) {
            throw new IllegalArgumentException("Åtgärden får inte vara null");
        }
        actions.add(action);
    }

    /**
     * Kör alla åtgärder i tur och ordning.
     *
     * @return antalet enheter som påverkades, summerat över åtgärderna
     */
    public int run(Home home) {
        int affected = 0;
        for (Action action : actions) {
            affected += action.apply(home);
        }
        return affected;
    }
}
