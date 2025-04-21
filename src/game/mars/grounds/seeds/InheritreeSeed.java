package game.mars.grounds.seeds;

import game.mars.actions.Plantable;
import game.mars.grounds.InheritreeGround;
import game.mars.items.Seed;

public class InheritreeSeed extends Seed {
    public InheritreeSeed() {
        super("Inheritree Seed", SeedType.INHERITREE);
    }

    @Override
    public Plantable getPlant() {
        return new InheritreeGround();
    }
}
