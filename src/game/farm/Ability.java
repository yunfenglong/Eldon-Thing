package game.farm;

/**
 * Represents fundamental capabilities that govern entity interactions in the game world.
 * Used to control combat, planting mechanics, and environmental states.
 * Key abilities:
 * <li>{@link #CAN_BE_ATTACK} - Marks attackable entities
 * <li>{@link #PLANTABLE} - Identifies fertile ground for planting
 * <li>{@link #BLIGHT} - Marks corrupted terrain needing purification
 *
 * @see game.mars.actions.AttackAction
 * @see game.mars.actions.PlantAction
 * @see game.mars.actions.CureAction
 *
 * @author Adrian Kristanto
 * @author Yunfeng Long
 */
public enum Ability {
    /**
     * Allows entities to be targeted by attack actions.
     * Typically applied to combat-enabled actors and destructible objects.
     */
    CAN_BE_ATTACK,

    /**
     * Marks ground as suitable for planting seeds.
     * Required for {@link game.mars.actions.PlantAction} execution.
     */
    PLANTABLE,

    /**
     * Identifies blighted terrain that can be cured.
     * Converted to normal ground via {@link game.mars.actions.CureAction}.
     */
    BLIGHT
}