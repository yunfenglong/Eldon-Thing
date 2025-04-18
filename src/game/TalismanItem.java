package game;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

public class TalismanItem extends Item implements Curable {
    /***
     * Constructor.
     */
    public TalismanItem() {
        super("Talisman", 'o', true);
    }

    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actions = new ActionList();
        Location location = map.locationOf(owner);

        // cure ground
        location.getExits().forEach(exit -> {
            if (exit.getDestination().containsAnActor()) {
                Actor target = exit.getDestination().getActor();
                if (target.hasCapability(RottingCapability.CAN_ROT)) {
                    actions.add(new CureAction(this, exit.getDestination(), CureType.ACTOR));
                }
            }
        });

        return actions;
    }

    @Override
    public void cure(Location location) {
        if (location.getGround().hasCapability(Status.BLIGHT)) {
            location.setGround(new Soil());
        }
    }
}
