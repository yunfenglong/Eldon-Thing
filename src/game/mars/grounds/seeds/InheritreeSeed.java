package game.mars.grounds.seeds;

import game.mars.actions.Plantable;
import game.mars.grounds.InheritreeGround;
import game.mars.items.Seed;

/**
 * A seed item that grows into an InheritreeGround when planted.
 * Part of the plant growth system, used with {@link game.mars.actions.PlantAction}.
 * Characteristics:
 * <li>Moderate stamina cost to plant (25)
 * <li>Grows into beneficial inheritree terrain
 * <li>Implements {@link Plantable} through ground conversion
 *
 * @see Seed
 * @see InheritreeGround
 *
 * @author Yunfeng Long
 */
public class InheritreeSeed extends Seed {
    /**
     * Constructs an Inheritree seed with default properties:
     * <ul>
     *   <li>Name: "Inheritree Seed"
     *   <li>Type: {@link SeedType#INHERITREE}
     * </ul>
     */
    public InheritreeSeed() {
        super("Inheritree Seed", SeedType.INHERITREE);
    }

    /**
     * Creates the Inheritree ground entity to replace the seed when planted.
     *
     * @return A new {@link InheritreeGround} instance
     */
    @Override
    public Plantable getPlant() {
        return new InheritreeGround();
    }
}
