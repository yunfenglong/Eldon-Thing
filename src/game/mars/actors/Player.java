package game.mars.actors;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttribute;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.displays.Menu;
import edu.monash.fit2099.engine.positions.Location;
import game.*;
import game.farm.Ability;
import game.farm.BareFist;
import game.farm.CureType;
import game.farm.Status;
import game.mars.actions.CureAction;

/**
 * Class representing the Player.
 *
 * @author Adrian Kristanto
 * @author Yunfeng Long
 */
public class Player extends Actor {
    /**
     * Constructor for Player
     *
     * @param name        Name to call the player in the UI
     * @param displayChar Character to represent the player in the UI
     * @param hitPoints   Player's starting number of hitpoints
     */
    public Player(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);

        this.addAttribute(BaseActorAttributes.STAMINA, new BaseActorAttribute(200));

        this.addCapability(Status.PLAYER);
        this.addCapability(Status.HOSTILE_TO_ENEMY);
        this.setIntrinsicWeapon(new BareFist());
    }

    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        display.println(this.toString());

        if (lastAction.getNextAction() != null) return lastAction.getNextAction();

        // Check if player has Talisman and add relevant actions
        boolean hasTalisman = false;
        for (Item item : this.getItemInventory()) {
            if (item.hasCapability(Status.TALISMAN)) {
                hasTalisman = true;
                break;
            }
        }

        if (hasTalisman) {
            Location here = map.locationOf(this);
            // Check adjacent tiles for Talisman targets
            for (Exit exit : here.getExits()) {
                Location destination = exit.getDestination();
                // Target: Blight
                if (destination.getGround().hasCapability(Ability.BLIGHT)) { // instanceof OK for Ground
                    // Add CureAction for GROUND, passing the location
                    actions.add(new CureAction(destination, CureType.GROUND, exit.getName()));
                }

                // Target: NPCs
                if (map.isAnActorAt(destination)) {
                    Actor targetActor = map.getActorAt(destination);
                    // Check actor type using capabilities
                    if (targetActor.hasCapability(Status.SPIRIT_GOAT) || targetActor.hasCapability(Status.OMEN_SHEEP)) {
                        // Add CureAction for ACTOR, passing the location
                        actions.add(new CureAction(destination, CureType.ACTOR, exit.getName()));
                    }
                }
            }
        }

        // return/print the console menu
        Menu menu = new Menu(actions);
        return menu.showMenu(this, display);
    }

    @Override
    public String toString() {
        String fString = String.format("%s HP: %d/%d",
                this.name,
                this.getAttribute(BaseActorAttributes.HEALTH),
                this.getAttributeMaximum(BaseActorAttributes.HEALTH));

        if (this.hasAttribute(BaseActorAttributes.STAMINA)) {
            fString += String.format(" | Stamina: %d/%d",
                    this.getAttribute(BaseActorAttributes.STAMINA),
                    this.getAttributeMaximum(BaseActorAttributes.STAMINA));
        }

        return fString;
    }

    @Override
    public String unconscious(Actor actor, GameMap map) {
        new Display().println(FancyMessage.YOU_DIED); // Print YOU DIED message
        return super.unconscious(actor, map); // Call original logic (removes actor, returns message)
    }

    @Override
    public String unconscious(GameMap map) {
        new Display().println(FancyMessage.YOU_DIED); // Print YOU DIED message
        return super.unconscious(map); // Call original logic (removes actor, returns message)
    }
}