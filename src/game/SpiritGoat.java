package game;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.displays.Display;

import java.util.HashMap;
import java.util.Map;

public class SpiritGoat extends BaseCharacter implements Rotable {
    private int rotTimer = 10;

    public SpiritGoat() {
        super("Spirit Goat", 'y', 50);
        this.addCapability(RottingCapability.CAN_ROT);
        this.addCapability(Status.NON_HOSTILE_TO_ENEMY);

        this.addRotable(this);
        this.addBehaviour(1, new WanderBehaviour());
    }

    @Override
    public void reduceRotTimer() {
        if (hasCapability(RottingCapability.CAN_ROT)) rotTimer--;
    }

    @Override
    public int getRotTimer() { return rotTimer; }

    @Override
    public void resetRotTimer() { rotTimer = 10; }
}