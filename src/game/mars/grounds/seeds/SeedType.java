package game.mars.grounds.seeds;

/**
 * Represents different types of plant seeds in the game world.
 * Used to categorize seeds and determine their planting behavior/stamina costs.
 * Seed types:
 * <li>{@link #DEFAULT} - Generic seed type (base implementation)
 * <li>{@link #INHERITREE} - Special seed for beneficial inheritree plants (25 stamina cost)
 * <li>{@link #BLOODROSE} - Special seed for dangerous bloodrose plants (75 stamina cost)
 *
 * @see InheritreeSeed
 * @see BloodroseSeed
 *
 * @author Yunfeng Long
 */
public enum SeedType {
    /**
     * Default seed type with no special properties
     */
    DEFAULT,

    /**
     * Seed type for mystical inheritree plants that provide environmental benefits
     * @see game.mars.grounds.InheritreeGround
     */
    INHERITREE,

    /**
     * Seed type for dangerous bloodrose plants with offensive capabilities
     * @see game.mars.grounds.BloodroseGround
     */
    BLOODROSE,
}
