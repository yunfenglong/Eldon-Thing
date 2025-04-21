package game.mars.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actions.MoveActorAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

import java.util.List;
import java.util.Random;

public class WanderBehaviour implements Behaviour {
    private final Random rand = new Random();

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
