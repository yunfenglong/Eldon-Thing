package game;

public class BloodroseSeed extends Seed {
    public BloodroseSeed() {
        super("Bloodrose Seed");
    }

    @Override
    public PlantableGround getPlant() {
        return new BloodroseGround();
    }
}
