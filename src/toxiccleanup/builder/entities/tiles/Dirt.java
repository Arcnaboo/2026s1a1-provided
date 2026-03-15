package toxiccleanup.builder.entities.tiles;

import toxiccleanup.builder.SpriteGallery;
import toxiccleanup.engine.game.Positionable;

/**
 * A dirt tile is a ground tile that can be paved (transitioning to paved art)
 * to allow machines to be built on it.
 */
public class Dirt extends Tile {
    private boolean paved = false;

    public Dirt(Positionable position) {
        super(position, SpriteGallery.dirt);
    }

    /**
     * Paves this dirt tile, changing its art to the paved sprite.
     */
    public void pave() {
        this.paved = true;
        setArt(SpriteGallery.paved);
    }

    /**
     * Returns whether this tile is paved.
     *
     * @return true if paved, false otherwise.
     */
    public boolean isPaved() {
        return paved;
    }
}
