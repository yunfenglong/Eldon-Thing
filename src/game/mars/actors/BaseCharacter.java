package game.mars.actors;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import game.mars.actions.AttackAction;
import game.mars.behaviours.Rotable;
import game.farm.Status;

import java.util.HashMap;
import java.util.Map;

public abstract class BaseCharacter extends Actor {
    private Rotable rotable;
    private final Map<Integer, Behaviour> behaviours = new HashMap<>();
    /**
     * The constructor of the Actor class.
     *
     * @param name        the name of the Actor
     * @param displayChar the character that will represent the Actor in the display
     * @param hitPoints   the Actor's starting hit points
     */
    public BaseCharacter(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
    }

    public void addRotable(Rotable rotable) {
        this.rotable = rotable;
    }

    public void addBehaviour(int priority, Behaviour behaviour) {
        behaviours.put(priority, behaviour);
    }

    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        // Check if actor was removed by another action
        if (!map.contains(this)) return new DoNothingAction();

        rotable.reduceRotTimer();

        if (rotable.getRotTimer() <= 0) {
            // Print disappearance message and remove from map
            display.println(this + " fades away...");
            map.removeActor(this);
            return new DoNothingAction();
        }

        for (Behaviour behaviour : behaviours.values()) {
            Action action = behaviour.getAction(this, map);

            if (action != null) return action;
        }

        return new DoNothingAction();
    }

    @Override
    public ActionList allowableActions(Actor actor, String direction, GameMap map) {
        ActionList actions = new ActionList();
        if (actor.hasCapability(Status.HOSTILE_TO_ENEMY)) {actions.add(new AttackAction(this, direction));}
        return actions;
    }
}
