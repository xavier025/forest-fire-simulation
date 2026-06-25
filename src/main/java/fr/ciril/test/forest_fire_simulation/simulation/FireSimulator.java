package fr.ciril.test.forest_fire_simulation.simulation;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import fr.ciril.test.forest_fire_simulation.model.ForestGrid;
import fr.ciril.test.forest_fire_simulation.model.SimulationConfig;
import fr.ciril.test.forest_fire_simulation.model.SimulationResult;

@Service
public class FireSimulator {
	
    private final SpreadCalculator spreadCalculator;

    public FireSimulator(SpreadCalculator spreadCalculator) {
        this.spreadCalculator = spreadCalculator;
    }
	
	public SimulationResult simulate(SimulationConfig config) {

		ForestGrid currentGrid = ForestGrid.initFromConfig(config);
		List<ForestGrid> steps = new ArrayList<>();
		steps.add(currentGrid);
		int step = 0;
		
		while (!currentGrid.getBurningCells().isEmpty() && step < config.maxSteps()) {
			ForestGrid nextGrid = spreadCalculator.nextStep(currentGrid, config.spreadProbability());
			steps.add(nextGrid);
			currentGrid = nextGrid;
			step++;
		}
	
		return new SimulationResult(steps, config.width(), config.height(), config.spreadProbability());
	}

}
