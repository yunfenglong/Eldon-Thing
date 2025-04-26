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

/**
 * An abstract base class for seed items that can be planted in the game world.
 * Provides core functionality for plant growth mechanics and interaction with plantable terrain.
 * Key characteristics:
 * <li>Display character: '*' (configurable in subclasses)
 * <li>Portable by default
 * <li>Enables {@link PlantAction} on plantable ground
 * <li>Requires stamina to plant
 *
 * @see PlantAction
 * @see SeedType
 * @see game.mars.grounds.seeds.InheritreeSeed
 * @see game.mars.grounds.seeds.BloodroseSeed
 *
 * @author Yunfeng Long
 */
public abstract class Seed extends Item {
    /** Type categorization of the seed */
    private SeedType seedType;

    /**
     * Constructs a seed with basic properties.
     *
     * @param name     Display name of the seed
     * @param seedType Categorization of seed behavior
     */
    public Seed(String name, SeedType seedType) {
        super(name, '*', true);
        this.seedType = seedType;
    }

    /**
     * Creates the plant entity this seed grows into.
     *
     * @return A {@link Plantable} ground implementation
     */
    public abstract Plantable getPlant(); // Returns the plant that this seed can grow into

    /**
     * Gets the seed's type classification.
     *
     * @return The {@link SeedType} of this seed
     */
    public SeedType getSeedType() {return seedType;}

    /**
     * Generates allowable actions when carrying the seed.
     * Adds {@link PlantAction} if:
     * <li>Actor has stamina attribute
     * <li>Current ground is {@link Ability#PLANTABLE}
     *
     * @param owner Actor carrying the seed
     * @param map   Current game map
     * @return      List of valid actions (may be empty)
     */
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
