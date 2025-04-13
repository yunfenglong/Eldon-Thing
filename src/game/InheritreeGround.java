package game;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;

public class InheritreeGround extends Ground implements PlantableGround {
    private boolean hasConvertedBlight = false;

    public InheritreeGround() {
        super('t', "Inheritree");
    }

    @Override
    public void onPlanted(Location location) {
        if (!hasConvertedBlight) {
            for (Exit exit:location.getExits()) {
                Location surroundingLocation = exit.getDestination();

                if (surroundingLocation.getGround().hasCapability(GroundCapability.CURSED_GROUND)) {
                    surroundingLocation.setGround(new Soil());
                }
            }

            hasConvertedBlight = true;
        }
    }

    @Override
    public void tickEffect(Location location) {
        location.getExits().forEach(exit->{
            Actor actor = exit.getDestination().getActor();

            if (actor != null) {
                actor.heal(5);
                actor.modifyAttribute(BaseActorAttributes.STAMINA, ActorAttributeOperations.INCREASE, 5);
            }
        });
    }

    @Override
    public void tick(Location location) {
        super.tick(location);
        tickEffect(location);
    }
}
