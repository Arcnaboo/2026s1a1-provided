package toxiccleanup.builder.ui;

import toxiccleanup.builder.GameState;
import toxiccleanup.builder.SpriteGallery;
import toxiccleanup.engine.EngineState;
import toxiccleanup.engine.renderer.Renderable;
import toxiccleanup.engine.ui.Icon;
import toxiccleanup.engine.ui.Text;

import java.util.ArrayList;
import java.util.List;

/**
 * Concrete implementation of the HUD overlay.
 */
public class GuiManager implements Overlay {
    private int hp;
    private int power;

    @Override
    public void tick(EngineState state, GameState game) {
        this.hp = game.getPlayer().getHp();
        this.power = game.getMachines().getPower();
    }

    @Override
    public List<Renderable> render() {
        List<Renderable> renderables = new ArrayList<>();
        
        // Render HP Hearts
        for (int i = 0; i < hp; i++) {
            renderables.add(new Icon(SpriteGallery.heart.getSprite("default"), 10 + i * 20, 10));
        }

        // Render Power Bar
        for (int i = 0; i < power; i++) {
            renderables.add(new Icon(SpriteGallery.power.getSprite("default"), 10 + i * 20, 40));
        }

        return renderables;
    }
}
