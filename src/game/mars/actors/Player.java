package game.mars.actors;

import edu.monash.fit2099.engine.actions.*;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttribute;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.*;
import edu.monash.fit2099.engine.displays.Menu;
import edu.monash.fit2099.engine.positions.Location;
import game.FancyMessage;
import game.farm.*;
import game.mars.actions.CureAction;

/**
 * The main player character with stamina management, combat capabilities, and special interactions.
 * Handles core gameplay loop including action selection and death state.
 *
 * <p>Key features:
 *   <li>200 base stamina that depletes with actions
 *   <li>Talisman item usage for curing blight/creatures
 *   <li>Combat with bare fists and hostile enemies
 *   <li>Adjacent tile scanning for interaction targets
 *   <li>Graphical death message display
 * </p>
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

    /**
     * Handles player's turn sequence:
     * <li>Displays current status
     * <li>Scans adjacent tiles for Talisman-usable targets
     * <li>Generates interaction menu
     *
     * @param actions Available actions from other entities
     * @param lastAction Previous action executed
     * @param map  Current game map
     * @param display UI display controller
     *
     * @return Selected action to execute
     */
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
                if (destination.getGround().hasCapability(Ability.BLIGHT)) {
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

    /**
     * Generates status string showing current health and stamina.
     *
     * @return Formatted string: "Name HP: X/Y | Stamina: A/B"
     */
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

    /**
     * Handles player death with dramatic message display.
     *
     * @param actor Actor causing the death (may be null)
     * @param map GameMap containing the player
     *
     * @return Death result message
     */
    @Override
    public String unconscious(Actor actor, GameMap map) {
        new Display().println(FancyMessage.YOU_DIED); // Print YOU DIED message
        return super.unconscious(actor, map);
    }

    /**
     * Handles environmental death with dramatic message display.
     *
     * @param map GameMap containing the player
     * @return Death result message
     */
    @Override
    public String unconscious(GameMap map) {
        new Display().println(FancyMessage.YOU_DIED); // Print YOU DIED message
        return super.unconscious(map);
    }
}