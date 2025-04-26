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

/**
 * An action that allows an Actor to plant seeds in plantable ground locations.
 * Handles stamina costs, seed type-specific logic, and converts seeds into planted entities.
 *
 * <p>Planting process:
 * <ol>
 *   <li>Verifies ground is plantable using {@link Ability#PLANTABLE}
 *   <li>Checks and deducts stamina based on seed type
 *   <li>Converts seed into a {@link Plantable} ground entity
 *   <li>Triggers initial planting effects
 * </ol>
 *
 * @see Seed
 * @see SeedType
 * @see Plantable
 *
 * @author Yunfeng Long
 */
public class PlantAction extends Action {
    /** The seed to be planted */
    private final Seed seed;

    /**
     * Constructs a PlantAction with the specified seed.
     *
     * @param seed The seed item to plant, must be in the actor's inventory
     */
    public PlantAction(Seed seed) {
        this.seed = seed;
    }

    /**
     * Executes the planting process with the following steps:
     * <li>Validates planting location has {@link Ability#PLANTABLE}
     * <li>Checks actor has sufficient stamina (25 for INHERITREE, 75 for BLOODROSE)
     * <li>Deducts stamina cost
     * <li>Removes seed from inventory
     * <li>Initializes plant effects via {@link Plantable#onPlanted(Location)}
     * <li>Converts seed to ground entity
     *
     * @param actor The Actor performing the planting
     * @param map The GameMap containing the Actor
     * @return String describing planting outcome, including:
     *              - Success message with plant effects
     *              - Error messages for invalid ground or insufficient stamina
     */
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

    /**
     * Generates menu description of the planting action.
     *
     * @param actor The Actor performing the action
     * @return Formatted string in the pattern: "Actor plants the Seed"
     */
    @Override
    public String menuDescription(Actor actor) {
        return String.format("%s plants the %s", actor, seed);
    }
}
