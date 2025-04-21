package game.mars.actors;

import game.mars.behaviours.Rotable;
import game.farm.RottingCapability;
import game.farm.Status;
import game.mars.behaviours.WanderBehaviour;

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