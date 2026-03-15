package toxiccleanup.builder;

import toxiccleanup.builder.machines.Machines;
import toxiccleanup.builder.player.Player;
import toxiccleanup.builder.world.World;

/**
 * Concrete implementation of the GameState interface.
 */
public class ToxicCleanupGameState implements GameState {
    private final World world;
    private final Player player;
    private final Machines machines;

    public ToxicCleanupGameState(World world, Player player, Machines machines) {
        this.world = world;
        this.player = player;
        this.machines = machines;
    }

    @Override
    public World getWorld() {
        return world;
    }

    @Override
    public Player getPlayer() {
        return player;
    }

    @Override
    public Machines getMachines() {
        return machines;
    }
}
