package game;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actions.MoveActorAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Location;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class SpiritGoat extends Actor implements Rotting {
    private int rotTimer = 10;
    private final Random random = new Random();
    private final Map<Integer, Behaviour> behaviours = new HashMap<>();

    public SpiritGoat() {
        super("Spirit Goat", 'y', 50);
        this.addCapability(RottingCapability.CAN_ROT);
        this.addCapability(Status.NON_HOSTILE_TO_ENEMY);

        this.behaviours.put(1, new WanderBehaviour());
    }

    @Override
    public void reduceRotTimer() {
        if (hasCapability(RottingCapability.CAN_ROT)) rotTimer--;
    }

    @Override
    public int getRotTimer() { return rotTimer; }

    @Override
    public void resetRotTimer() { rotTimer = 10; }

    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        // Check if actor was removed by another action
        if (!map.contains(this)) {
            return new DoNothingAction();
        }

        reduceRotTimer();

        if (getRotTimer() <= 0) {
            map.removeActor(this);
            return new DoNothingAction();
        }

        for (Behaviour behaviour : behaviours.values()) {
            Action action = behaviour.getAction(this, map);

            if (action != null) return action;
        }

//        // Only proceed if still on map
//        Location currentLocation = map.locationOf(this);
//        if (currentLocation == null) {
//            return new DoNothingAction();
//        }
//
//        List<Exit> exits = currentLocation.getExits();
//        if (!exits.isEmpty()) {
//            Exit exit = exits.get(random.nextInt(exits.size()));
//            Location destination = exit.getDestination();
//            if (destination.canActorEnter(this)) {
//                return new MoveActorAction(destination, exit.getName(), exit.getHotKey());
//            }
//        }
        return new DoNothingAction();
    }

    @Override
    public ActionList allowableActions(Actor actor, String direction, GameMap map) {
        ActionList actions = new ActionList();
        if (actor.hasCapability(Status.HOSTILE_TO_ENEMY)) {actions.add(new AttackAction(this, direction));}
        return actions;
    }
}