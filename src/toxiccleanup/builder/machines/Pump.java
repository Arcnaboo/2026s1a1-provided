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
 * A {@link Pump} is a machine that removes toxicity from a {toxiccleanup.builder.entities.tiles.ToxicField}
 * over time. Every 100 game ticks it calls {@link Adjustable#adjust(int)} on
 * its target with {@code 1}, reducing the field's toxicity by 1. The pump only operates when
 * the shared power system has at least 2 power units available - if power drops below 2, both
 * the animation and the pumping pause until power is restored.
 *
 * <p>The pump stops and is removed from the field once the field's toxicity reaches 0 (i.e.
 * when the field is fully cleaned up).
 *
 * <p>Costs {COST} power units to build. The pump cycles through a sprite animation every
 * 4 ticks while powered. Rendered using {@link SpriteGallery#pump}.
 *
 * @provided
 * @stage3
 */
public class Pump extends GameEntity implements Tickable, Powered {
    private final Adjustable target;
    private final Machines machines;
    private final TickTimer pumpTimer = new RepeatingTimer(100);
    private final TickTimer animationTimer = new RepeatingTimer(4);
    private int animationFrame = 0;

    public Pump(Positionable position, Adjustable target, Machines machines) {
        super(position);
        this.target = target;
        this.machines = machines;
        setSprite(SpriteGallery.pump.getSprite("0"));
    }

    @Override
    public int getPowerRequirement() {
        return 2;
    }

    @Override
    public void tick(EngineState state, GameState game) {
        super.tick(state, game);
        if (machines.hasRequiredPower(getPowerRequirement())) {
            // Animation
            if (animationTimer.tick()) {
                animationFrame = (animationFrame + 1) % 4;
                setSprite(SpriteGallery.pump.getSprite(String.valueOf(animationFrame)));
            }

            // Pumping
            if (pumpTimer.tick()) {
                target.adjust(1);
                if (target instanceof toxiccleanup.builder.entities.tiles.ToxicField field) {
                    if (field.getToxicity() <= 0) {
                        this.delete(); 
                    }
                }
            }
        }
    }
}
