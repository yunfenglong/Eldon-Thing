package game;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;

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

    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actions = new ActionList();
        if(map.locationOf(owner).getGround().hasCapability(GroundCapability.CURSED_GROUND)) {
            actions.add(new PlantAction(this));
        }

        return actions;
    }
}
