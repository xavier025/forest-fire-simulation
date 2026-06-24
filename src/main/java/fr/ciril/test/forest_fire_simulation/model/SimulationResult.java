package fr.ciril.test.forest_fire_simulation.model;

import java.util.List;

public record SimulationResult(List<ForestGrid> steps) {
	
	public SimulationResult {
	    steps = List.copyOf(steps);
	}
	
}
