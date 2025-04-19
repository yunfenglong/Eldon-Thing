package game;

public class InheritreeSeed extends Seed {
    public InheritreeSeed() {
        super("Inheritree Seed", SeedType.INHERITREE);
    }

    @Override
    public Plantable getPlant() {
        return new InheritreeGround();
    }
}
