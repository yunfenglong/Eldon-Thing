package game.mars.grounds;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.farm.Ability;
import game.mars.actions.Plantable;

/**
 * A beneficial plant ground type that heals nearby actors and purifies blight.
 * Implements supportive area effects through {@link Plantable} interface.
 * Properties:
 * <li>Converts adjacent blight to soil when planted
 * <li>Heals adjacent actors for 5 HP each turn
 * <li>Restores 5 stamina to adjacent actors each turn
 * <li>Blocks actor entry
 *
 * @see Plantable
 * @see game.mars.actions.PlantAction
 * @see game.mars.grounds.seeds.InheritreeSeed
 */
public class InheritreeGround extends Ground implements Plantable {

    /**
     * Constructs inheritree ground with default properties.
     * Display character: 't', Name: "Inheritree"
     */
    public InheritreeGround() {
        super('t', "Inheritree");
    }

    /**
     * Handles planting effects - purifies adjacent blighted ground.
     *
     * @param location The planting location
     * @return Description of purification results or empty string
     */
    @Override
    public String onPlanted(Location location) {
        int convertedCount = 0;
        for (Exit exit : location.getExits()) {
            Location targetLocation = exit.getDestination();
            // Check if the ground at the target location is Blight
            if (targetLocation.getGround().hasCapability(Ability.BLIGHT)) {
                // Convert Blight to Soil
                targetLocation.setGround(new Soil());
                convertedCount++;
            }
        }

        return convertedCount > 0 ? "The Inheritree purifies nearby blight!" : "";
    }

    /**
     * Applies inheritree's supportive effect each turn.
     * Heals and restores stamina to all actors in adjacent tiles.
     *
     * @param location The inheritree's current location
     */
    @Override
    public void tickEffect(Location location) {
        GameMap map = location.map();
        // Iterate through the 8 surrounding tiles
        for (Exit exit : location.getExits()) {
            Location targetLocation = exit.getDestination();
            // Check if an actor is present at the target location
            if (map.isAnActorAt(targetLocation)) {
                Actor targetActor = map.getActorAt(targetLocation);
                // Heal HP by 5
                targetActor.heal(5);
                // Restore Stamina by 5 (if the actor has stamina)
                if (targetActor.hasAttribute(BaseActorAttributes.STAMINA)) {
                    targetActor.modifyAttribute(BaseActorAttributes.STAMINA,
                            ActorAttributeOperations.INCREASE, 5);
                }
            }
        }
    }

    /**
     * Executes both standard ground tick and inheritree's healing effect.
     *
     * @param location The inheritree's current location
     */
    @Override
    public void tick(Location location) {
        super.tick(location);
        tickEffect(location);
    }

    /**
     * Prevents actors from entering inheritree terrain.
     *
     * @param actor The Actor attempting to enter
     * @return Always false - blocks all movement
     */
    @Override
    public boolean canActorEnter(Actor actor) {
        return false;
    }
}
