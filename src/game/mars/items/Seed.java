package game.mars.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.farm.Ability;
import game.mars.actions.Plantable;
import game.mars.grounds.seeds.SeedType;
import game.mars.actions.PlantAction;

public abstract class Seed extends Item {
    private SeedType seedType;
    /***
     * Constructor.
     *
     * @param name the name of this Item
     */
    public Seed(String name, SeedType seedType) {
        super(name, '*', true);
        this.seedType = seedType;
    }

    public abstract Plantable getPlant(); // Returns the plant that this seed can grow into

    public SeedType getSeedType() {return seedType;}

    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actions = new ActionList();

        if (!owner.hasAttribute(BaseActorAttributes.STAMINA)) return actions;

        if(map.locationOf(owner).getGround().hasCapability(Ability.PLANTABLE)) {
            actions.add(new PlantAction(this));
        }

        return actions;
    }
}
