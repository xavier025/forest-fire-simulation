package fr.ciril.test.forest_fire_simulation.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Set;

import org.junit.jupiter.api.Test;

public class ForestGridTest {

	@Test
	void shouldInitializeBurningCellsFromConfig() {

		SimulationConfig config = new SimulationConfig(5, 5, 0.5, Set.of(new Position(1, 2)), 10);

		ForestGrid grid = ForestGrid.initFromConfig(config);

		assertEquals(CellState.BURNING, grid.getCellState(1, 2));

		assertEquals(1, grid.getBurningCellCount());
	}

	@Test
	void shouldRejectInvalidFirePosition() {

		SimulationConfig config = new SimulationConfig(5, 5, 0.5, Set.of(new Position(99, 99)), 10);

		assertThrows(IllegalArgumentException.class, () -> ForestGrid.initFromConfig(config));
	}

}
