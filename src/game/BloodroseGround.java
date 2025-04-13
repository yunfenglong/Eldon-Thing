package game;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;

public class BloodroseGround extends Ground implements Plantable {
    private boolean hasSappedHealth = false;

    public BloodroseGround() {
        super('w', "Bloodrose");
    }

    @Override
    public void onPlanted(Location location) {
        Actor actor = location.getActor();

        if (actor != null && actor.hasCapability(GroundCapability.PLAYER) &&
            !hasSappedHealth) {

            actor.heal(5);
            hasSappedHealth = true;
        }
    }

    @Override
    public void tickEffect(Location location) {
        location.getExits().forEach(exit -> {
            Actor actor = exit.getDestination().getActor();

            if (actor != null) actor.hurt(10);
        });
    }

    @Override
    public void tick(Location location) {
        super.tick(location);
        tickEffect(location);
    }
}
