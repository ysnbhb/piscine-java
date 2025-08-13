
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Galaxy {

    private List<CelestialObject> celestialObjects;

    public Galaxy() {
        celestialObjects = new ArrayList<>();
    }

    public List<CelestialObject> getCelestialObjects() {
        return celestialObjects;
    }

    public void addCelestialObject(CelestialObject o) {
        celestialObjects.add(o);
    }

    public Map<String, Integer> computeMassRepartition() {
        Map<String, Integer> plan = new HashMap<>();
        for (CelestialObject elem : celestialObjects) {
            plan.put(elem.name, plan.getOrDefault(elem, 0) + elem.getMass());
        }
        return plan;
    }
}
