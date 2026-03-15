package toxiccleanup.builder.entities.tiles;

import toxiccleanup.builder.entities.GameEntity;
import toxiccleanup.builder.entities.PlayerOverHook;
import toxiccleanup.builder.ui.RenderableGroup;
import toxiccleanup.engine.art.sprites.SpriteGroup;
import toxiccleanup.engine.game.HasTick;
import toxiccleanup.engine.renderer.Renderable;

/**
 * The abstract base class for all ground tiles in the game world. Each tile occupies one cell
 * in the grid and is responsible for:
 *
 * <ul>
 *   <li>Displaying itself using a {@link SpriteGroup} set at construction (or changed later
 *       via {@link #setArt}).</li>
 *   <li>Maintaining a stack of {@link GameEntity}s that sit on top of it (e.g. a
 *       {@link toxiccleanup.builder.machines.SolarPanel} placed on a paved {@link Dirt} tile).</li>
 *   <li>Ticking itself and all stacked entities each frame, and removing any that are marked
 *       for removal.</li>
 *   <li>Implementing {@link PlayerOverHook#playerOver} to react when the player stands on this
 *       cell, and forwarding the event to any stacked entities that also implement the hook.</li>
 *   <li>Collecting all {@link Renderable}s for itself and its stack via {@link #render()}.</li>
 * </ul>
 *
 * <p>Concrete tile types ({@link Dirt}, {@link Grass}, {@link Chasm}, {@link ToxicField})
 * extend this class and implement their specific mechanics.
 *
 * <p><span style="color:#9B59B6;">Provided:</span> Starter code only; this class initially has no extends/implements, fields, or method bodies.
 *
 * <p><span style="color:#2E75B2;">Stage 1:</span> Extends {@link GameEntity} and implements
 * {@link PlayerOverHook}, {@link RenderableGroup}, and {@link HasTick}. Adds fields and methods
 * for managing tile art, stacked entities, ticking, rendering, and player-over interactions.
 *
 * @provided
 * @stage1
 */
import toxiccleanup.engine.art.sprites.Sprite;
import java.util.ArrayList;
import java.util.List;
import toxiccleanup.builder.GameState;
import toxiccleanup.engine.EngineState;
import toxiccleanup.builder.Tickable;

public abstract class Tile extends GameEntity implements PlayerOverHook, RenderableGroup, HasTick {
    private SpriteGroup art;
    private final List<GameEntity> stack = new ArrayList<>();

    /**
     * Constructs a tile at the given position with the specified art.
     *
     * @param position the position of the tile.
     * @param art      the sprite group for the tile.
     */
    public Tile(toxiccleanup.engine.game.Positionable position, SpriteGroup art) {
        super(position);
        this.art = art;
        setSprite(art.getSprite("default"));
    }

    /**
     * Sets the art group for this tile and updates its current sprite.
     *
     * @param art the new sprite group.
     */
    public void setArt(SpriteGroup art) {
        this.art = art;
        setSprite(art.getSprite("default"));
    }

    /**
     * Adds an entity to the stack on top of this tile.
     *
     * @param entity the entity to add.
     */
    public void addToStack(GameEntity entity) {
        stack.add(entity);
    }

    /**
     * Returns the stack of entities on this tile.
     *
     * @return the list of stacked entities.
     */
    public List<GameEntity> getStack() {
        return stack;
    }

    @Override
    public void tick(EngineState state, GameState game) {
        super.tick(state, game);
        stack.removeIf(entity -> {
            entity.tick(state, game);
            return entity.isDeleted(); // Assuming Entity has a way to check if it's removed
        });
    }

    @Override
    public List<Renderable> render() {
        List<Renderable> renderables = new ArrayList<>();
        renderables.add(this);
        renderables.addAll(stack);
        return renderables;
    }

    @Override
    public void playerOver(EngineState state, GameState game) {
        for (GameEntity entity : stack) {
            if (entity instanceof PlayerOverHook hook) {
                hook.playerOver(state, game);
            }
        }
    }
}
