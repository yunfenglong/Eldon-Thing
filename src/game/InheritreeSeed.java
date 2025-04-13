package game;

public class InheritreeSeed extends Seed {
    public InheritreeSeed() {
        super("Inheritree Seed");
    }

    @Override
    public PlantableGround getPlant() {
        return new InheritreeGround();
    }
}
