package game;

public class BloodroseSeed extends Seed {
    public BloodroseSeed() {
        super("Bloodrose Seed", SeedType.BLOODROSE);
    }

    @Override
    public Plantable getPlant() {
        return new BloodroseGround();
    }
}
