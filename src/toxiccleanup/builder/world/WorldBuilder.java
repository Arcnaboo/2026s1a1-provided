package toxiccleanup.builder.world;

import toxiccleanup.builder.entities.tiles.*;
import toxiccleanup.engine.game.Position;
import toxiccleanup.engine.renderer.Dimensions;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

/**
 * A builder to load the game world from a map file.
 */
public class WorldBuilder {
    /**
     * Loads a {@link World} from the specified map file.
     *
     * @param filename   the path to the map file.
     * @param dimensions the dimensions of the game window/grid.
     * @return a new loaded {@link World} instance.
     * @throws IOException if the file cannot be read.
     * @throws WorldLoadException if the file format is invalid.
     */
    public static World fromFile(String filename, Dimensions dimensions) throws IOException, WorldLoadException {
        ToxicWorld world = new ToxicWorld();
        List<String> lines = Files.readAllLines(Paths.get(filename));

        for (int r = 0; r < lines.size(); r++) {
            String line = lines.get(r);
            for (int c = 0; c < line.length(); c++) {
                char ch = line.charAt(c);
                Position pos = new Position(c * dimensions.tileSize(), r * dimensions.tileSize());
                Tile tile;
                switch (ch) {
                    case 'd' -> tile = new Dirt(pos);
                    case 'g' -> tile = new Grass(pos);
                    case 'c' -> tile = new Chasm(pos);
                    case 'l', 'L' -> tile = new ToxicField(pos); // lowercase 'l' or uppercase 'L' for ToxicField
                    case 'r', 'R' -> {
                        Dirt dirt = new Dirt(pos);
                        dirt.pave();
                        tile = dirt;
                    }
                    case 't', 'T' -> {
                         // Some maps use 't' for teleporter, but tiles are ground. 
                         // For now, treat 't' as Dirt or Grass if it's just a placeholder.
                         // Let's assume 't' is Dirt.
                         tile = new Dirt(pos);
                    }
                    default -> throw new WorldLoadException("Unknown tile character: " + ch, r, c);
                }
                world.place(tile);
            }
        }
        return world;
    }
}
