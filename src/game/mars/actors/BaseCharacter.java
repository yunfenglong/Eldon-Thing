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

/**
 * An abstract base class for characters with timed decay and behavioral patterns.
 * Provides core functionality for rot management and behavior prioritization.
 *
 * Key features:
 * <li>Automatic decay over time using {@link Rotable} system
 * <li>Priority-based behavior system
 * <li>Hostile interaction capabilities
 * <li>Abstract foundation for character types
 *
 * @see Rotable
 * @see Behaviour
 *
 * @author Yunfeng Long
 */
public abstract class BaseCharacter extends Actor {
    /** Component managing character decay/rot timing */
    private Rotable rotable;

    /** Priority-mapped behaviors for AI decision making */
    private final Map<Integer, Behaviour> behaviours = new HashMap<>();

    /**
     * The constructor of the Actor class.
     *
     * @param name the name of the Actor
     * @param displayChar the character that will represent the Actor in the display
     * @param hitPoints the Actor's starting hit points
     */
    public BaseCharacter(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
    }

    /**
     * Attaches a rot management component to the character.
     *
     * @param rotable The rot timer implementation to use
     */
    public void addRotable(Rotable rotable) {
        this.rotable = rotable;
    }

    /**
     * Registers a behavior with priority-based execution ordering.
     *
     * @param priority Execution priority (higher = earlier consideration)
     * @param behaviour Behavior implementation to add
     */
    public void addBehaviour(int priority, Behaviour behaviour) {
        behaviours.put(priority, behaviour);
    }

    /**
     * Executes character's turn logic:
     * <li>Checks if character was removed from map
     * <li>Updates rot timer
     * <li>Removes character if fully rotted
     * <li>Executes highest priority valid behavior
     *
     * @param actions List of possible Actions
     * @param lastAction Previous Action executed
     * @param map Current GameMap
     * @param display UI display controller
     *
     * @return Action to perform this turn
     */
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

    /**
     * Generates list of allowable actions for other actors.
     * Adds {@link AttackAction} if interacting actor is hostile.
     *
     * @param actor Other Actor interacting with this character
     * @param direction Direction of interaction
     * @param map Current GameMap
     * @return List of permitted actions
     */
    @Override
    public ActionList allowableActions(Actor actor, String direction, GameMap map) {
        ActionList actions = new ActionList();
        if (actor.hasCapability(Status.HOSTILE_TO_ENEMY)) {actions.add(new AttackAction(this, direction));}
        return actions;
    }
}
