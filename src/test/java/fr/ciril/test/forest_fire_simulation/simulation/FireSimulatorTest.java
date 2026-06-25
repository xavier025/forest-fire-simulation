package fr.ciril.test.forest_fire_simulation.simulation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Set;

import org.junit.jupiter.api.Test;

import fr.ciril.test.forest_fire_simulation.model.Position;
import fr.ciril.test.forest_fire_simulation.model.SimulationConfig;
import fr.ciril.test.forest_fire_simulation.model.SimulationResult;

public class FireSimulatorTest {

	private final FireSimulator fireSimulator = new FireSimulator(new SpreadCalculator());

	@Test
	void shouldStopAfterInitialFireWhenProbabilityIsZero() {

		SimulationConfig config = new SimulationConfig(5, 5, 0.0, Set.of(new Position(2, 2)), 100);

		SimulationResult result = fireSimulator.simulate(config);

		assertEquals(2, result.steps().size());

		assertEquals(1, result.steps().get(0).getBurningCellCount());

		assertEquals(0, result.steps().getLast().getBurningCellCount());
	}

}
