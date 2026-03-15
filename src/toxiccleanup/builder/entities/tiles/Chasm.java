package toxiccleanup.builder.entities.tiles;

import toxiccleanup.builder.GameState;
import toxiccleanup.builder.SpriteGallery;
import toxiccleanup.engine.EngineState;
import toxiccleanup.engine.game.Positionable;

/**
 * A chasm tile is a dangerous ground tile that deals damage to the player
 * when they stand on it.
 */
public class Chasm extends Tile {
    public Chasm(Positionable position) {
        super(position, SpriteGallery.chasm);
    }

    @Override
    public void playerOver(EngineState state, GameState game) {
        super.playerOver(state, game);
        // Deal 1 damage to the player if they stand on the chasm
        game.getPlayer().adjust(1);
    }
}
