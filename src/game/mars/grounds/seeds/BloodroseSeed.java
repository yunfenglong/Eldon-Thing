package game.mars.grounds.seeds;

import game.mars.actions.Plantable;
import game.mars.grounds.BloodroseGround;
import game.mars.items.Seed;

public class BloodroseSeed extends Seed {
    public BloodroseSeed() {
        super("Bloodrose Seed", SeedType.BLOODROSE);
    }

    @Override
    public Plantable getPlant() {
        return new BloodroseGround();
    }
}
