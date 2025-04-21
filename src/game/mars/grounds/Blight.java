package game.mars.grounds;

import edu.monash.fit2099.engine.positions.Ground;
import game.farm.Ability;

/**
 * A class representing a blight covering the ground of the valley.
 * @author Adrian Kristanto
 */
public class Blight extends Ground {
    public Blight() {
        super('x', "Blight");
        this.addCapability(Ability.BLIGHT);
    }
}
