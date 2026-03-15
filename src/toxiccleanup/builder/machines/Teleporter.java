package toxiccleanup.builder.machines;

import toxiccleanup.builder.entities.GameEntity;
import toxiccleanup.builder.entities.PlayerOverHook;
import toxiccleanup.builder.Tickable;
import toxiccleanup.builder.GameState;
import toxiccleanup.builder.SpriteGallery;
import toxiccleanup.engine.EngineState;
import toxiccleanup.engine.game.Positionable;
import toxiccleanup.engine.timing.RepeatingTimer;
import toxiccleanup.engine.timing.TickTimer;

/**
 * A {@link Teleporter} is a machine that allows the player to instantly travel between teleporter
 * locations on the map. When the player stands on a teleporter and presses the use key ('e'),
 * they are moved to a randomly chosen other teleporter's position — provided the shared power
 * system has at least {COST} power units available. Power is NOT consumed on use;
 * it is only required to be present.
 *
 * <p>Costs {COST} power units to build. When powered, cycles through a sprite animation
 * every 12 ticks. If power drops below the requirement, the animation pauses. Rendered using
 * {@link SpriteGallery#teleporter}.
 *
 * @provided
 * @stage3
 */
public class Teleporter extends GameEntity implements Tickable, Powered, PlayerOverHook {
    private final Machines machines;
    private final TickTimer animationTimer = new RepeatingTimer(12);
    private int animationFrame = 0;

    public Teleporter(Positionable position, Machines machines) {
        super(position);
        this.machines = machines;
        setSprite(SpriteGallery.teleporter.getSprite("0"));
    }

    @Override
    public int getPowerRequirement() {
        return 2;
    }

    @Override
    public void tick(EngineState state, GameState game) {
        super.tick(state, game);
        if (machines.hasRequiredPower(getPowerRequirement())) {
            if (animationTimer.tick()) {
                animationFrame = (animationFrame + 1) % 4; 
                setSprite(SpriteGallery.teleporter.getSprite(String.valueOf(animationFrame)));
            }
        }
    }

    @Override
    public void playerOver(EngineState state, GameState game) {
        if (machines.hasRequiredPower(getPowerRequirement()) && state.getKeys().isDown('e')) {
            Positionable nextPos = machines.getNextTeleporterPosition(getPosition());
            game.getPlayer().setPosition(nextPos);
        }
    }
}
