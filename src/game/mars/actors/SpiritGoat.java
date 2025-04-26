package game.mars.actors;

import game.mars.behaviours.Rotable;
import game.farm.RottingCapability;
import game.farm.Status;
import game.mars.behaviours.WanderBehaviour;

/**
 * A spectral goat character that decays over time but can be temporarily stabilized.
 * Wanders aimlessly while gradually fading from existence unless cured by player intervention.
 *
 * <p>Key features:
 *   <li>10-turn base lifespan (resettable via cure)
 *   <li>Non-hostile to enemies by default
 *   <li>Autonomous wandering behavior
 *   <li>Rot management through {@link Rotable} interface
 * </p>
 *
 * @see BaseCharacter
 * @see Rotable
 *
 * @author Yunfeng Long
 */
public class SpiritGoat extends BaseCharacter implements Rotable {
    /** Tracks remaining turns before disappearance */
    private int rotTimer = 10;

    /**
     * Constructs a SpiritGoat with default properties:
     * <li>50 hit points
     * <li>Non-hostile status
     * <li>Wandering behavior
     * <li>Rotting capability
     */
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

    /**
     * Resets lifespan to full 10 turns.
     * Typically called when cured by a player's {@link game.mars.actions.CureAction}.
     */
    @Override
    public void resetRotTimer() { rotTimer = 10; }
}