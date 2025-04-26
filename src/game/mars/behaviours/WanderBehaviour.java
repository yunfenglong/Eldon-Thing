package game.mars.behaviours;

import edu.monash.fit2099.engine.actions.*;
import edu.monash.fit2099.engine.actors.*;
import edu.monash.fit2099.engine.positions.*;

import java.util.List;
import java.util.Random;

/**
 * A behavior implementation that enables random movement between adjacent locations.
 * Actors using this behavior will wander aimlessly to randomly selected accessible locations.
 * Movement process:
 * <li>Get all exits from current location
 * <li>Select a random exit
 * <li>Check if actor can enter destination
 * <li>Return movement action or do nothing
 *
 * @see Behaviour
 * @see MoveActorAction
 *
 * @author Yunfeng Long
 */
public class WanderBehaviour implements Behaviour {
    /** Random number generator for exit selection */
    private final Random rand = new Random();

    /**
     * Generates a random movement action to an adjacent location.
     *
     * @param actor The Actor performing the action
     * @param map The GameMap containing the Actor
     * @return MoveActorAction to a random valid location, or DoNothingAction if no valid moves
     */
    @Override
    public Action getAction(Actor actor, GameMap map) {
        List<Exit> exits = map.locationOf(actor).getExits();

        if (!exits.isEmpty()) {
            Exit exit = exits.get(rand.nextInt(exits.size()));
            Location destination = exit.getDestination();

            if (destination.canActorEnter(actor)) {
                return new MoveActorAction(destination, exit.getName(), exit.getHotKey());
            }
        }

        return new DoNothingAction();
    }
}
