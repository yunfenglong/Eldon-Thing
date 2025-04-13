package game;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;

public class PlantAction extends Action {
    private final Seed seed;

    public PlantAction(Seed seed) {
        this.seed = seed;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        Location location = map.locationOf(actor);
        Plantable plant = seed.getPlant();

        location.setGround((Ground) plant);
        plant.onPlanted(location);

        actor.removeItemFromInventory(seed);

        return String.format("%s planted %s", actor, seed);
    }

    @Override
    public String menuDescription(Actor actor) {
        return "Plant " + seed;
    }
}
