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

public class CureAction extends Action {
    private final Location targetLocation;
    private final CureType cureType;
    private final String direction;
    private final int staminaCost = 50;

    public CureAction(Location targetLocation, CureType cureType, String direction) {
        this.targetLocation = targetLocation;
        this.cureType = cureType;
        this.direction = direction;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        return switch (cureType) {
            case GROUND -> executeGroundCure(actor, map);
            case ACTOR -> executeActorCure(actor, map);
        };
    }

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

    @Override
    public String menuDescription(Actor actor) {
        return switch (cureType) {
            case GROUND -> actor + " uses Talisman on Blight to the " + direction +
                    " (cost " + staminaCost + " stamina)";
            case ACTOR -> actor + " uses Talisman on creature to the " + direction;
        };
    }
}
