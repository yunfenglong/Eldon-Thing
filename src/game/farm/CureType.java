package game.farm;

/**
 * Represents the different targets for curative actions using the Talisman.
 * Determines which curing logic to execute in {@link game.mars.actions.CureAction}.
 * Valid cure types:
 * <li>{@link #GROUND} - For cleansing blighted terrain
 * <li>{@link #ACTOR} - For interacting with special cursed creatures
 *
 * @see game.mars.actions.CureAction
 *
 * @author Yunfeng Long
 */
public enum CureType {
    /**
     * Cures blighted ground tiles, converting them back to fertile soil.
     * Requires stamina and can only target tiles with {@link Ability#BLIGHT}.
     */
    GROUND,

    /**
     * Cures specific cursed actors like Spirit Goats or Omen Sheep.
     * Triggers unique effects depending on the actor type.
     */
    ACTOR,
}
