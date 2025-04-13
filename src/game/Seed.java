package game;

import edu.monash.fit2099.engine.items.Item;

public abstract class Seed extends Item {

    /***
     * Constructor.
     *
     * @param name the name of this Item
     */
    public Seed(String name) {
        super(name, '*', true);
    }

    public abstract PlantableGround getPlant(); // Returns the plant that this seed can grow into
}
