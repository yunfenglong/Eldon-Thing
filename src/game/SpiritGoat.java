package game;

import edu.monash.fit2099.demo.huntsman.AttackAction;
import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;

public class SpiritGoat extends Actor implements Rotting {
    private final WanderBehaviour wanderBehaviour = new WanderBehaviour();
    private int rotTimer = 10;

    /**
     * The constructor of the Actor class.
     */
    public SpiritGoat() {
        super("Spirit Goat", 'y', 50);
        this.addCapability(RottingCapability.CAN_ROT);
    }

    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        reduceRotTimer();
        if (getRotTimer() <= 0) map.removeActor(this);

        return wanderBehaviour.getAction(this, map);
    }

    @Override
    public ActionList allowableActions(Actor actor, String direction, GameMap map) {
        ActionList actions = new ActionList();
        actions.add(new AttackAction(this, direction));
        return actions;
    }

    @Override
    public void reduceRotTimer() {
        if (hasCapability(RottingCapability.CAN_ROT)) rotTimer--;
    }

    @Override
    public int getRotTimer() {
        return rotTimer;
    }

    @Override
    public void resetRotTimer() {
        rotTimer = 10;
    }
}
