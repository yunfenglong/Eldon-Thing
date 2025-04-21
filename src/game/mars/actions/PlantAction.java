package game.mars.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import game.farm.Ability;
import game.mars.items.Seed;
import game.mars.grounds.seeds.SeedType;

public class PlantAction extends Action {
    private final Seed seed;

    public PlantAction(Seed seed) {
        this.seed = seed;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        Location location = map.locationOf(actor);

        // Double-check if the ground is Soil (although allowableActions should prevent this)
        if (!(location.getGround().hasCapability(Ability.PLANTABLE))) return String.format(
                "%s cannot plant on %s.", actor, location.getGround());

        int inheritreeStaminaCost = 25;
        int bloodroseStaminaCost = 75;
        int staminaCost = seed.getSeedType() == SeedType.INHERITREE ? inheritreeStaminaCost : bloodroseStaminaCost;
        String plantName = seed.getSeedType().toString();

        // Check for stamina attribute and sufficient amount
        if (!actor.hasAttribute(BaseActorAttributes.STAMINA) ||
                actor.getAttribute(BaseActorAttributes.STAMINA) < staminaCost) {
            return actor + " does not have enough stamina to plant the " +
                    plantName + " (needs " + staminaCost + ").";
        }

        // Deduct stamina
        actor.modifyAttribute(BaseActorAttributes.STAMINA, ActorAttributeOperations.DECREASE, staminaCost);

        actor.removeItemFromInventory(seed);

        Plantable plant = seed.getPlant();

        String returnString = plant.onPlanted(location);

        location.setGround((Ground) plant);

        return String.format("%s planted. %s", seed, returnString);
    }

    @Override
    public String menuDescription(Actor actor) {
        return String.format("%s plants the %s", actor, seed);
    }
}
