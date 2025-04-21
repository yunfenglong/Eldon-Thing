package game.mars.grounds;

import edu.monash.fit2099.engine.positions.Ground;
import game.farm.Ability;

/**
 * A class representing the soil in the valley
 * @author Adrian Kristanto
 */
public class Soil extends Ground {
    public Soil() {
        super('.', "Soil");
        this.addCapability(Ability.PLANTABLE);
    }
}
