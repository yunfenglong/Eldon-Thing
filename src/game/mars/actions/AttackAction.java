package game.mars.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.weapons.Weapon;

public class AttackAction extends Action {
    private Actor target;
    private String direction;

    public AttackAction(Actor target, String direction) {
        this.target = target;
        this.direction = direction;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        Weapon weapon = actor.getIntrinsicWeapon();

        if (weapon == null) return actor + " cannot attack.";

        String result = weapon.attack(actor, target, map);

        if (!target.isConscious()) result += System.lineSeparator() + target.unconscious(actor, map);

        return result;
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " attacks " + this.target + " at " + this.direction;
    }
}
