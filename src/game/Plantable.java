package game;

import edu.monash.fit2099.engine.positions.Location;

public interface Plantable {
    String onPlanted(Location location);
    void tickEffect(Location location);
}
