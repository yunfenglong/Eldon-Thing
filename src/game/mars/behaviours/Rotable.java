package game.mars.behaviours;

/**
 * An interface for entities that decay over time and can have their lifespan managed.
 * Provides core methods for implementing timed disappearance mechanics.
 * Typical implementations:
 *   <li>Ghostly creatures that fade after certain turns
 *   <li>Temporary environmental effects
 *   <li>Cursed items with limited duration
 *
 * @see game.mars.actors.OmenSheep
 * @see game.mars.actors.SpiritGoat
 *
 * @author Yunfeng Long
 */
public interface Rotable {
    /**
     * Decrements remaining lifespan by 1 turn when rotting is enabled.
     */
    void reduceRotTimer();

    /**
     * Gets the current remaining lifespan in turns.
     * @return Current remaining turns before disappearance
     */
    int getRotTimer();

    /**
     * Restores the entity's lifespan to its maximum duration.
     * Typically used when the entity is interacted with or cured.
     */
    void resetRotTimer();
}
