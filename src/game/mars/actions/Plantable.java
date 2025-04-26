package game.mars.actions;

import edu.monash.fit2099.engine.positions.Location;

/**
 * Represents entities that can be planted in the game world and require ongoing management.
 * Implementing classes define both initial planting behavior and periodic effects that occur
 * while the planted entity remains in the game.
 *
 * <p>Common usage examples:
 *   Crops that grow through multiple stages
 *   Special plants with environmental effects
 *   Trap plants that activate under certain conditions
 * </p>
 *
 * @author Yunfeng Long
 */
public interface Plantable {
    /**
     * Handles the initial planting logic when the entity is placed in the game world.
     *
     * @param location The planting location in the game map
     *
     * @return A string description of the planting results, "Planted corn seeds in fertile soil"
     */
    String onPlanted(Location location);

    /**
     * Executes periodic effects while the planted entity remains in the game.
     * Called during each game tick to manage growth, environmental impact,
     * or other time-dependent behaviors.
     *
     * @param location The current location of the planted entity
     */
    void tickEffect(Location location);
}
