package game.mars.grounds;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.*;
import game.mars.actions.Plantable;

/**
 * A dangerous plant ground type that damages nearby actors and harms those who plant it.
 * Implements ongoing area damage through {@link Plantable} interface.
 * Properties:
 * <li>Harms planter with 5 HP damage when planted
 * <li>Damages all adjacent actors for 10 HP each turn
 * <li>Blocks actor entry
 *
 * @see Plantable
 * @see game.mars.actions.PlantAction
 * @see game.mars.grounds.seeds.BloodroseSeed
 *
 * @author Yunfeng Long
 */
public class BloodroseGround extends Ground implements Plantable {

    /**
     * Constructs bloodrose ground with default properties.
     * Display character: 'w', Name: "Bloodrose"
     */
    public BloodroseGround() {
        super('w', "Bloodrose");
    }

    /**
     * Handles planting consequences - damages the planting actor.
     *
     * @param location The planting location
     * @return Result description including:
     *        - HP loss feedback
     *        - Unconscious message if planter is KO'd
     */
    @Override
    public String onPlanted(Location location) {
        Actor actor = location.getActor();

        actor.hurt(5);

        if (!actor.isConscious()) return String.format("%s is unconscious and cannot plant. %s%s", actor,
                System.lineSeparator(), actor.unconscious(location.map()));

        return "The Bloodrose saps 5 HP from " + actor + ".";
    }

    /**
     * Applies bloodrose's area damage effect each turn.
     * Damages all actors in adjacent tiles for 10 HP.
     *
     * @param location The bloodrose's current location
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
                // Hurt HP by 10
                targetActor.hurt(10);

                if (!targetActor.isConscious()) targetActor.unconscious(map);
            }
        }
    }

    /**
     * Executes both standard ground tick and bloodrose's special effect.
     *
     * @param location The bloodrose's current location
     */
    @Override
    public void tick(Location location) {
        super.tick(location);
        tickEffect(location);
    }

    /**
     * Prevents actors from entering bloodrose terrain.
     *
     * @param actor The Actor attempting to enter
     * @return Always false - blocks all movement
     */
    @Override
    public boolean canActorEnter(Actor actor) {
        return false;
    }
}
