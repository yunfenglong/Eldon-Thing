package game.mars.grounds;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.farm.Ability;
import game.mars.actions.Plantable;

public class InheritreeGround extends Ground implements Plantable {

    public InheritreeGround() {
        super('t', "Inheritree");
    }

    @Override
    public String onPlanted(Location location) {
        int convertedCount = 0;
        for (Exit exit : location.getExits()) {
            Location targetLocation = exit.getDestination();
            // Check if the ground at the target location is Blight
            if (targetLocation.getGround().hasCapability(Ability.BLIGHT)) {
                // Convert Blight to Soil
                targetLocation.setGround(new Soil());
                convertedCount++;
            }
        }

        return convertedCount > 0 ? "The Inheritree purifies nearby blight!" : "";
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
                // Heal HP by 5
                targetActor.heal(5);
                // Restore Stamina by 5 (if the actor has stamina)
                if (targetActor.hasAttribute(BaseActorAttributes.STAMINA)) {
                    targetActor.modifyAttribute(BaseActorAttributes.STAMINA,
                            ActorAttributeOperations.INCREASE, 5);
                }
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
