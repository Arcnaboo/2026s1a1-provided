package toxiccleanup.builder.entities.tiles;

import toxiccleanup.builder.SpriteGallery;
import toxiccleanup.engine.game.Positionable;

/**
 * A grass tile is a purely decorative ground tile.
 */
public class Grass extends Tile {
    public Grass(Positionable position) {
        super(position, SpriteGallery.grass);
    }
}
