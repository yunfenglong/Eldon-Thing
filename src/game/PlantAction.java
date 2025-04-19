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

        // Double-check if the ground is Soil (although allowableActions should prevent this)
        if (!(location.getGround().hasCapability(Status.PLANTABLE))) return actor + " cannot plant on " +
                location.getGround() + ".";

        actor.removeItemFromInventory(seed);

        Plantable plant = seed.getPlant();

        String returnString = plant.onPlanted(location);

        if (!actor.isConscious()) return actor + " plants a " +
                seed.getSeedType().toString().substring(8) + "." +
                returnString + System.lineSeparator() + actor.unconscious(map);

        location.setGround((Ground) plant);

        return String.format("%s planted. %s", seed, returnString);
    }

    @Override
    public String menuDescription(Actor actor) {
        return String.format("%s: plants the %s", actor, seed);
    }
}
