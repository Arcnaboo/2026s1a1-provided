package toxiccleanup.builder.entities.tiles;

import toxiccleanup.builder.SpriteGallery;
import toxiccleanup.builder.machines.Adjustable;
import toxiccleanup.engine.game.Positionable;

/**
 * A toxic field tile is a polluted ground tile that must be cleaned up using
 * a Pump machine. Its toxicity level is tracked and can be adjusted.
 */
public class ToxicField extends Tile implements Adjustable {
    private int toxicity = 5; // Default toxicity level

    public ToxicField(Positionable position) {
        super(position, SpriteGallery.toxicField);
    }

    @Override
    public void adjust(int amount) {
        toxicity -= amount;
        if (toxicity < 0) {
            toxicity = 0;
        }
    }

    /**
     * Returns the current toxicity level of this field.
     *
     * @return the toxicity level.
     */
    public int getToxicity() {
        return toxicity;
    }
}
