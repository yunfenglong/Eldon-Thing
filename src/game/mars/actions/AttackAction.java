package game.mars.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.weapons.Weapon;

/**
 * An action that allows an Actor to attack another Actor in a specific direction.
 * This action uses the attacker's intrinsic weapon to execute the attack and
 * automatically handles target knockout scenarios.
 *
 * @see Action
 * @see Weapon
 *
 * @author Yunfeng Long
 */
public class AttackAction extends Action {
    private Actor target;
    private String direction;

    /**
     * Constructs an AttackAction.
     *
     * @param target The Actor to attack
     * @param direction The compass direction of the target relative to the attacker
     */
    public AttackAction(Actor target, String direction) {
        this.target = target;
        this.direction = direction;
    }

    /**
     * Executes the attack using the attacker's intrinsic weapon.
     *
     * @param actor The Actor performing the attack
     * @param map   The GameMap containing the Actors
     *
     * @return A string describing the attack outcome, including potential knockou
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        Weapon weapon = actor.getIntrinsicWeapon();

        if (weapon == null) return actor + " cannot attack.";

        String result = weapon.attack(actor, target, map);

        if (!target.isConscious()) result += System.lineSeparator() + target.unconscious(actor, map);

        return result;
    }

    /**
     * Provides a descriptive message for the attack action in the game menu.
     *
     * @param actor The Actor performing the attack
     * @return A string in the format: "Actor attacks Target at Direction"
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " attacks " + this.target + " at " + this.direction;
    }
}
