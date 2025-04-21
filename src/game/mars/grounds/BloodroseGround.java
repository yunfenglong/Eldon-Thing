package game.mars.grounds;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.mars.actions.Plantable;

public class BloodroseGround extends Ground implements Plantable {

    public BloodroseGround() {
        super('w', "Bloodrose");
    }

    @Override
    public String onPlanted(Location location) {
        Actor actor = location.getActor();

        actor.hurt(5);

        if (!actor.isConscious()) return String.format("%s is unconscious and cannot plant. %s%s", actor,
                System.lineSeparator(), actor.unconscious(location.map()));

        return "The Bloodrose saps 5 HP from " + actor + ".";
    }

    @Override
    public void tickEffect(Location location) {
        GameMap map = location.map();
        // Iterate through the 8 surrounding tiles
        for (Exit exit : location.getExits()) {
            Location targetLocation = exit.getDestination();
            // Check if an actor is present at the target location
            if (map.isAnActorAt(targetLocation)) {
                Actor targetActor = map.getActorAt(targetLocation);
                // Hurt HP by 10
                targetActor.hurt(10);

                if (!targetActor.isConscious()) targetActor.unconscious(map);
            }
        }
    }

    @Override
    public void tick(Location location) {
        super.tick(location);
        tickEffect(location);
    }

    @Override
    public boolean canActorEnter(Actor actor) {
        return false;
    }
}
