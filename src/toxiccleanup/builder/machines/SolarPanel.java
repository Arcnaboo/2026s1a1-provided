package toxiccleanup.builder.machines;

import toxiccleanup.builder.entities.GameEntity;
import toxiccleanup.builder.Tickable;
import toxiccleanup.builder.GameState;
import toxiccleanup.builder.SpriteGallery;
import toxiccleanup.engine.EngineState;
import toxiccleanup.engine.game.Positionable;
import toxiccleanup.engine.timing.RepeatingTimer;
import toxiccleanup.engine.timing.TickTimer;

/**
 * A {@link SolarPanel} is a machine that passively generates power for the game's shared power
 * system. Once placed on a paved {toxiccleanup.builder.entities.tiles.Dirt} tile, it increments the
 * power in the {MachinesManager} by 1 every 120 game ticks (approximately every 2 seconds
 * at 60 ticks per second). Power is capped at the machine manager's maximum (14 by default).
 *
 * <p>Costs {COST} power units to build. Rendered using {@link SpriteGallery#solarPanel}.
 *
 * @provided
 * @stage3
 */
public class SolarPanel extends GameEntity implements Tickable {
    private final Machines machines;
    private final TickTimer timer = new RepeatingTimer(120);

    public SolarPanel(Positionable position, Machines machines) {
        super(position);
        this.machines = machines;
        setSprite(SpriteGallery.solarPanel.getSprite("default"));
    }

    @Override
    public void tick(EngineState state, GameState game) {
        super.tick(state, game);
        if (timer.tick()) {
            machines.adjust(1);
        }
    }
}
