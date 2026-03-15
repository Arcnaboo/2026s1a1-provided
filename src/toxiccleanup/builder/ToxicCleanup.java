package toxiccleanup.builder;

import toxiccleanup.builder.machines.Teleporter;
import toxiccleanup.builder.player.PlayerManager;
import toxiccleanup.builder.world.WorldLoadException;
import toxiccleanup.engine.EngineState;
import toxiccleanup.engine.game.Game;
import toxiccleanup.engine.game.Position;
import toxiccleanup.engine.game.Positionable;
import toxiccleanup.engine.renderer.Dimensions;
import toxiccleanup.engine.renderer.Renderable;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * {@link ToxicCleanup} is a tile-based game in which the player cleans up toxic waste fields
 * using machines powered by solar panels and transported via teleporters.
 *
 * <p>The game ends when either all toxic fields are cleared (win) or the player's HP reaches
 * zero (lose). Player HP is periodically reduced while any toxic fields remain.
 *
 * @multistage
 */
    private final World world;
    private final Machines machines;
    private final Overlay overlay;
    private final TickTimer damageTimer = new RepeatingTimer(DAMAGE_INTERVAL);

    public ToxicCleanup(toxiccleanup.engine.renderer.Dimensions dimensions, Positionable starterTeleporterPosition) throws IOException, WorldLoadException {
        final int playerX = 5 * dimensions.tileSize() + dimensions.tileSize() / 2;
        final int playerY = 5 * dimensions.tileSize() + dimensions.tileSize() / 2;

        this.playerManager = new PlayerManager(new Position(playerX, playerY));
        this.world = toxiccleanup.builder.world.WorldBuilder.fromFile("resources/wasteland.map", dimensions);
        this.machines = new toxiccleanup.builder.machines.MachinesManager(8);
        this.overlay = new toxiccleanup.builder.ui.GuiManager();

        // Spawn starter teleporter
        Teleporter starter = machines.spawnTeleporter(starterTeleporterPosition);
        if (starter != null) {
            // Find the tile at the starter position and add the teleporter to its stack
            List<Tile> tiles = world.tilesAtPosition(starterTeleporterPosition, dimensions);
            if (!tiles.isEmpty()) {
                tiles.get(0).addToStack(starter);
            }
        }
    }

    @Override
    public void tick(EngineState engine) {
        ToxicCleanupGameState gameState = new ToxicCleanupGameState(world, playerManager, machines);
        
        if (playerManager.isAlive()) {
            playerManager.tick(engine, gameState);
            ((toxiccleanup.builder.world.ToxicWorld) world).tick(engine, gameState);
            overlay.tick(engine, gameState);

            // Damage timer
            if (damageTimer.tick()) {
                playerManager.adjust(1);
            }

            // Win condition check
            boolean anyToxicFields = world.allTiles().stream()
                    .anyMatch(tile -> tile instanceof toxiccleanup.builder.entities.tiles.ToxicField field && field.getToxicity() > 0);
            
            if (!anyToxicFields) {
                // Win! (Would show win overlay in a real game)
            }
        } else {
            // Lose! (Would show lose overlay in a real game)
        }
    }

    @Override
    public List<Renderable> render() {
        final List<Renderable> renderables = new ArrayList<>();
        renderables.addAll(((toxiccleanup.builder.world.ToxicWorld) world).render());
        renderables.addAll(playerManager.render());
        renderables.addAll(overlay.render());
        return renderables;
    }
}
