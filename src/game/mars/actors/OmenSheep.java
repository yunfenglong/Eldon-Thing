package game.mars.actors;

import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.farm.RottingCapability;
import game.farm.Status;
import game.mars.behaviours.Rotable;
import game.mars.grounds.InheritreeGround;
import game.mars.behaviours.WanderBehaviour;

public class OmenSheep extends BaseCharacter implements Rotable {
    private int rotTimer = 15;

    public OmenSheep() {
        super("Omen Sheep", 'm', 75);
        this.addCapability(RottingCapability.CAN_ROT);
        this.addCapability(Status.NON_HOSTILE_TO_ENEMY);

        this.addRotable(this);
        this.addBehaviour(1, new WanderBehaviour());
    }

    public void growInheritrees(Location center, GameMap map) {
        new Display().println("Inheritrees sprout around " + this + "!"); // Provide feedback
        for (Exit exit : center.getExits()) {
            Location targetLocation = exit.getDestination();
            // Replace the ground at the target location with an Inheritree
            // This will overwrite existing ground (Soil, Blight, Floor, etc.)
            // It will not overwrite Walls as actors cannot stand there to trigger the action.
            // It will not overwrite existing plants if the player targets the sheep from afar.
            targetLocation.setGround(new InheritreeGround());
        }
    }

    @Override
    public void reduceRotTimer() {
        if (hasCapability(RottingCapability.CAN_ROT)) rotTimer--;
    }

    @Override
    public int getRotTimer() { return rotTimer; }

    @Override
    public void resetRotTimer() { rotTimer = 15; }
}