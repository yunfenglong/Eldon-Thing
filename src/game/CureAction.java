package game;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

public class CureAction extends Action {
    private final TalismanItem talismanItem;
    private final Location targetLocation;
    private final CureType cureType;

    public CureAction(TalismanItem talismanItem, Location targetLocation, CureType cureType) {
        this.talismanItem = talismanItem;
        this.targetLocation = targetLocation;
        this.cureType = cureType;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        if (actor.getAttribute(BaseActorAttributes.STAMINA) < 50) return "Not enough stamina to cure!";

        actor.modifyAttribute(BaseActorAttributes.STAMINA, ActorAttributeOperations.DECREASE, 50);

        switch (cureType) {
            case GROUND:
                talismanItem.cure(targetLocation);

                return "Cured blighted ground!";

                case ACTOR:
                    Actor target = targetLocation.getActor();

                    if (target != null && target.hasCapability(RottingCapability.CAN_ROT)) {
                        Rotting rottingActor = (Rotting) target;
                        rottingActor.resetRotTimer();

                        if (target.hasCapability(Status.OMEN_SHEEP)) {
                            targetLocation.getExits().forEach(exit -> {
                                exit.getDestination().setGround(new InheritreeGround());
                            });
                        }
                    }

                    return "Cured" + target;
        }

        return "";
    }

    @Override
    public String menuDescription(Actor actor) {
        return String.format("Cure %s by %s", cureType.name(), actor);
    }
}
