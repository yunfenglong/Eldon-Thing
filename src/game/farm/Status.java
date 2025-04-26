package game.farm;

/**
 * Represents significant actor states and affiliations that affect gameplay interactions.
 * Used to control combat permissions, special abilities, and unique entity identification.
 * Key statuses:
 * <li>{@link #HOSTILE_TO_ENEMY} - Enables attacking hostile entities
 * <li>{@link #NON_HOSTILE_TO_ENEMY} - Exempt from enemy attacks
 * <li>{@link #PLAYER} - Marks the player character
 * <li>{@link #OMEN_SHEEP} - Identifies Omen Sheep creatures
 * <li>{@link #SPIRIT_GOAT} - Identifies Spirit Goat creatures
 * <li>{@link #TALISMAN} - Marks the curative talisman item
 *
 * @see game.mars.actors.Player
 * @see game.mars.actions.CureAction
 * @see game.mars.actors.OmenSheep
 * @see game.mars.actors.SpiritGoat
 *
 * @author Adrian Kristanto
 * @author Yunfeng Long
 */
public enum Status {
    /**
     * Allows attacking enemy-aligned entities.
     * Added to: Player character
     */
    HOSTILE_TO_ENEMY,

    /**
     * Prevents being targeted by hostile actions.
     * Added to: Omen Sheep, Spirit Goat
     */
    NON_HOSTILE_TO_ENEMY,

    /**
     * Identifies the player-controlled character.
     * Unique to: Player class
     */
    PLAYER,

    /**
     * Marks mystical Omen Sheep entities.
     * Enables special curing interactions
     */
    OMEN_SHEEP,

    /**
     * Marks spectral Spirit Goat entities.
     * Enables rot timer resets
     */
    SPIRIT_GOAT,

    /**
     * Identifies the curative talisman item.
     * Enables blight/creature curing actions
     */
    TALISMAN
}