package toxiccleanup.builder.machines;

import toxiccleanup.engine.game.Positionable;
import java.util.ArrayList;
import java.util.List;

/**
 * Manages the shared power system and machine spawning.
 */
public class MachinesManager implements Machines {
    private static final int MAX_POWER = 14;
    private int power;

    private final List<Positionable> teleporters = new ArrayList<>();

    public MachinesManager(int initialPower) {
        this.power = Math.min(initialPower, MAX_POWER);
    }

    @Override
    public void adjust(int amount) {
        power += amount;
        power = Math.clamp(power, 0, MAX_POWER);
    }

    @Override
    public void setPower(int value) {
        power = Math.clamp(value, 0, MAX_POWER);
    }

    @Override
    public int getPower() {
        return power;
    }

    @Override
    public int getMaxPower() {
        return MAX_POWER;
    }

    @Override
    public boolean hasRequiredPower(int powerRequirement) {
        return power >= powerRequirement;
    }

    @Override
    public SolarPanel spawnSolarPanel(Positionable position) {
        if (hasRequiredPower(3)) {
            adjust(-3);
            return new SolarPanel(position, this);
        }
        return null;
    }

    @Override
    public Teleporter spawnTeleporter(Positionable position) {
        if (hasRequiredPower(2)) {
            adjust(-2);
            teleporters.add(position);
            return new Teleporter(position, this);
        }
        return null;
    }

    @Override
    public Pump spawnPump(Positionable position, Adjustable adjustable) {
        if (hasRequiredPower(5)) {
            adjust(-5);
            return new Pump(position, adjustable, this);
        }
        return null;
    }

    @Override
    public Positionable getNextTeleporterPosition(Positionable excludedPosition) {
        if (teleporters.size() <= 1) {
            return excludedPosition;
        }
        List<Positionable> others = teleporters.stream()
                .filter(p -> !p.equals(excludedPosition))
                .toList();
        return others.get((int) (Math.random() * others.size()));
    }
}
