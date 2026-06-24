package fr.ciril.test.forest_fire_simulation.model;

import java.util.Set;

public record SimulationConfig(
        int width,
        int height,
        double spreadProbability,
        Set<Position> initialFires,
        int maxSteps
) {
	public SimulationConfig {
		
		initialFires = Set.copyOf(initialFires);
		
        if (width <= 0)
            throw new IllegalArgumentException("width doit être > 0");

        if (height <= 0)
            throw new IllegalArgumentException("height doit être > 0");

        if (spreadProbability < 0
                || spreadProbability > 1) {
            throw new IllegalArgumentException(
                    "La probabilité doit être comprise entre 0 et 1");
        }
    }
}
