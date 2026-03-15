package toxiccleanup.builder.world;

import toxiccleanup.builder.entities.tiles.Tile;
import toxiccleanup.engine.game.Positionable;
import toxiccleanup.engine.renderer.Dimensions;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Concrete implementation of the game world.
 */
public class ToxicWorld implements World {
    private final List<Tile> tiles = new ArrayList<>();

    @Override
    public List<Tile> tilesAtPosition(Positionable position, Dimensions dimensions) {
        int tileX = dimensions.pixelToTile(position.getX());
        int tileY = dimensions.pixelToTile(position.getY());

        return tiles.stream()
                .filter(tile -> dimensions.pixelToTile(tile.getX()) == tileX && 
                                dimensions.pixelToTile(tile.getY()) == tileY)
                .collect(Collectors.toList());
    }

    @Override
    public List<Tile> allTiles() {
        return new ArrayList<>(tiles);
    }

    @Override
    public void place(Tile tile) {
        tiles.add(tile);
    }

    /**
     * Returns all renderables in the world (tiles and their stacked entities).
     *
     * @return a list of all renderables in the world.
     */
    public List<toxiccleanup.engine.renderer.Renderable> render() {
        List<toxiccleanup.engine.renderer.Renderable> renderables = new ArrayList<>();
        for (Tile tile : tiles) {
            renderables.addAll(tile.render());
        }
        return renderables;
    }

    /**
     * Ticks all tiles in the world.
     *
     * @param state the engine state.
     * @param game  the game state.
     */
    public void tick(toxiccleanup.engine.EngineState state, toxiccleanup.builder.GameState game) {
        for (Tile tile : tiles) {
            tile.tick(state, game);
        }
    }
}
