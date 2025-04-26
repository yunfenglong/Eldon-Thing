package game.mars.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.farm.Ability;
import game.farm.CureType;
import game.farm.Status;
import game.mars.grounds.Soil;
import game.mars.actors.OmenSheep;
import game.mars.actors.SpiritGoat;

/**
 * An action that allows curing of either blighted ground or specific cursed actors using a Talisman.
 * The action has different behaviors depending on the {@link CureType} specified.
 *
 * <p>Features:
 *   Ground curing converts blighted terrain back to Soil at a stamina cost
 *   Actor curing provides special effects for Spirit Goats and Omen Sheep
 *   Different menu descriptions and execution paths for each cure type
 * </p>
 *
 * @see CureType
 * @see Soil
 * @see SpiritGoat
 * @see OmenSheep
 *
 * @author Yunfeng Long
 */
public class CureAction extends Action {
    private final Location targetLocation;
    private final CureType cureType;
    private final String direction;
    private final int staminaCost = 50;

    /**
     * Constructs a CureAction with specified parameters.
     *
     * @param targetLocation The location to apply the cure
     * @param cureType The type of cure to perform (GROUND or ACTOR)
     * @param direction Compass direction of the target (e.g., "north")
     */
    public CureAction(Location targetLocation, CureType cureType, String direction) {
        this.targetLocation = targetLocation;
        this.cureType = cureType;
        this.direction = direction;
    }

    /**
     * Executes the cure action based on the specified cure type.
     *
     * @param actor The Actor performing the cure
     * @param map The GameMap containing the Actors
     * @return Result description of the cure attempt
     *
     * @throws NullPointerException if required game elements are missing
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        return switch (cureType) {
            case GROUND -> executeGroundCure(actor, map);
            case ACTOR -> executeActorCure(actor, map);
        };
    }

    /**
     * Handles ground curing logic.
     *
     * @param actor The curing Actor
     * @param map The GameMap context
     * @return Result of ground cure attempt
     */
    private String executeGroundCure(Actor actor, GameMap map) {
        // Check if the target ground is actually Blight
        // instanceof is acceptable here for Ground types as they don't use Status for identification
        if (!(targetLocation.getGround().hasCapability(Ability.BLIGHT))) {
            return "There is no blight to cure at " + direction + ".";
        }

        // Check if actor has enough stamina
        if (!actor.hasAttribute(BaseActorAttributes.STAMINA) || actor.getAttribute(BaseActorAttributes.STAMINA) < staminaCost) {
            return actor + " does not have enough stamina to cure the blight (needs " + staminaCost + ").";
        }

        // Deduct stamina
        actor.modifyAttribute(BaseActorAttributes.STAMINA, ActorAttributeOperations.DECREASE, staminaCost);

        // Change Blight to Soil
        targetLocation.setGround(new Soil());

        return actor + " uses the Talisman to cure the blight at " + direction + " (cost " + staminaCost + " stamina).";
    }

    /**
     * Handles actor curing logic for specific cursed creatures.
     *
     * @param actor The curing Actor
     * @param map The GameMap context
     * @return Result of actor cure attempt
     */
    private String executeActorCure(Actor actor, GameMap map) {
        // Get the actor at the target location
        Actor targetActor = map.getActorAt(targetLocation);

        // Check if there is an actor at the location
        if (targetActor == null) return "There is no one to cure at " + direction + ".";

        String result = actor + " uses the Talisman on " + targetActor + " at " + direction + ".";

        // No stamina cost specified for curing actors

        // Check actor type using capabilities and perform action
        if (targetActor.hasCapability(Status.SPIRIT_GOAT)) {
            // Safely cast after confirming type via capability
            ((SpiritGoat) targetActor).resetRotTimer();
            // The resetTimer method prints its own feedback message.
        } else if (targetActor.hasCapability(Status.OMEN_SHEEP)) {
            // Safely cast after confirming type via capability
            ((OmenSheep) targetActor).growInheritrees(targetLocation, map);
            // The growInheritrees method prints its own feedback message.
        } else {
            // If the actor at the location is not a Goat or Sheep
            result = "The Talisman has no effect on " + targetActor + ".";
        }

        return result;
    }

    /**
     * Generates menu description based on cure type.
     *
     * @param actor The Actor performing the action
     * @return Formatted menu entry describing the cure action
     */
    @Override
    public String menuDescription(Actor actor) {
        return switch (cureType) {
            case GROUND -> actor + " uses Talisman on Blight to the " + direction +
                    " (cost " + staminaCost + " stamina)";
            case ACTOR -> actor + " uses Talisman on creature to the " + direction;
        };
    }
}
