package game.mars.grounds.seeds;

import game.mars.actions.Plantable;
import game.mars.grounds.BloodroseGround;
import game.mars.items.Seed;

/**
 * A seed item that grows into a BloodroseGround when planted.
 * Part of the plant growth system, used with {@link game.mars.actions.PlantAction}.
 * Characteristics:
 * <li>High stamina cost to plant (75)
 * <li>Grows into dangerous bloodrose terrain
 * <li>Implements {@link Plantable} through ground conversion
 *
 * @see Seed
 * @see BloodroseGround
 *
 * @author Yunfeng Long
 */
public class BloodroseSeed extends Seed {
    /**
     * Constructs a Bloodrose seed with default properties:
     * <li>Name: "Bloodrose Seed"
     * <li>Type: {@link SeedType#BLOODROSE}
     */
    public BloodroseSeed() {
        super("Bloodrose Seed", SeedType.BLOODROSE);
    }

    /**
     * Creates the Bloodrose ground entity to replace the seed when planted.
     *
     * @return A new {@link BloodroseGround} instance
     */
    @Override
    public Plantable getPlant() {
        return new BloodroseGround();
    }
}
