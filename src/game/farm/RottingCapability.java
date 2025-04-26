package game.farm;

/**
 * Represents an entity's relationship with organic decay processes.
 * Used to manage timed disappearance mechanics and rotting resistance.
 * Capability states:
 * <li>{@link #CAN_ROT} - Entity decays over time
 * <li>{@link #RESISTS_ROT} - Entity resists/prevents decay
 *
 * @see game.mars.actors.BaseCharacter
 * @see game.mars.behaviours.Rotable
 *
 * @author Yunfeng Long
 */
public enum RottingCapability {
    /**
     * Indicates the entity will naturally decay over successive turns.
     * Requires a {@link game.mars.behaviours.Rotable} implementation to manage timing.
     */
    CAN_ROT,

    /**
     * Indicates the entity is immune to normal decay processes.
     * Typically used for permanent or protected entities.
     */
    RESISTS_ROT,
}
