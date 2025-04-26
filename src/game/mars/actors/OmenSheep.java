package game.mars.actors;

import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.farm.RottingCapability;
import game.farm.Status;
import game.mars.behaviours.Rotable;
import game.mars.grounds.InheritreeGround;
import game.mars.behaviours.WanderBehaviour;

/**
 * A mystical sheep character that spreads inheritrees and decays over time.
 * Implements rotting behavior and special environmental interaction when cured.
 *
 * <p>Features:
 *   <li>15-turn lifespan before rotting away (resettable via cure)
 *   <li>Wanders randomly using {@link WanderBehaviour}
 *   <li>Spawns inheritrees in all adjacent tiles when cured
 *   <li>Non-hostile to enemies by default
 * </p>
 *
 * @see BaseCharacter
 * @see Rotable
 * @see InheritreeGround
 *
 * @author Yunfeng Long
 */
public class OmenSheep extends BaseCharacter implements Rotable {
    /** Tracks remaining turns before disappearing */
    private int rotTimer = 15;

    /**
     * Constructs an OmenSheep with default properties:
     * <li>75 hit points
     * <li'Non-hostile status
     * <li>Wandering behavior
     * <li>Rotting capability
     */
    public OmenSheep() {
        super("Omen Sheep", 'm', 75);
        this.addCapability(RottingCapability.CAN_ROT);
        this.addCapability(Status.NON_HOSTILE_TO_ENEMY);

        this.addRotable(this);
        this.addBehaviour(1, new WanderBehaviour());
    }

    /**
     * Spawns inheritrees in all adjacent tiles around the sheep's location.
     * Called when cured by a {@link game.mars.actions.CureAction}.
     *
     * @param center The sheep's current location
     * @param map    The GameMap containing the sheep
     */
    public void growInheritrees(Location center, GameMap map) {
        new Display().println("Inheritrees sprout around " + this + "!"); // Provide feedback
        for (Exit exit : center.getExits()) {
            Location targetLocation = exit.getDestination();
            // Replace the ground at the target location with an Inheritree
            targetLocation.setGround(new InheritreeGround());
        }
    }

    @Override
    public void reduceRotTimer() {
        if (hasCapability(RottingCapability.CAN_ROT)) rotTimer--;
    }

    @Override
    public int getRotTimer() { return rotTimer; }

    /**
     * Resets lifespan to full 15 turns.
     * Typically called when cured by a player action.
     */
    @Override
    public void resetRotTimer() { rotTimer = 15; }
}