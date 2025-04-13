package game;

import edu.monash.fit2099.demo.huntsman.AttackAction;
import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actions.MoveActorAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

import java.util.List;
import java.util.Random;

public class SpiritGoat extends Actor {
    private final WanderBehaviour wanderBehaviour = new WanderBehaviour();

    /**
     * The constructor of the Actor class.
     */
    public SpiritGoat() {
        super("Spirit Goat", 'y', 50);
    }

    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        List<Exit> exits = map.locationOf(this).getExits();
        Random rand = new Random();

        if (!exits.isEmpty()) {
            Exit exit = exits.get(rand.nextInt(exits.size()));
            Location destination = exit.getDestination();

            if (destination.canActorEnter(this)) {
                return new MoveActorAction(destination, exit.getName(), exit.getHotKey());
            }
        }

        return new DoNothingAction();
    }

    @Override
    public ActionList allowableActions(Actor actor, String direction, GameMap map) {
        ActionList actions = new ActionList();
        actions.add(new AttackAction(this, direction));
        return actions;
    }
}
