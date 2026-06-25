package fr.ciril.test.forest_fire_simulation.simulation;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

import org.springframework.stereotype.Component;

import fr.ciril.test.forest_fire_simulation.model.CellState;
import fr.ciril.test.forest_fire_simulation.model.ForestGrid;
import fr.ciril.test.forest_fire_simulation.model.Position;

@Component
public class SpreadCalculator {
	
	private final Random random = new Random();

	public ForestGrid nextStep(ForestGrid currentGrid, double p) {
		
		int h = currentGrid.getHeight();
		int w = currentGrid.getWidth();
		
		CellState[][] nextGrid = new CellState[h][w];

        // initialisation : copie intégrale
        for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {
                nextGrid[y][x] = currentGrid.getCellState(x, y);
            }
        }

        Set<Position> nextBurning = new HashSet<>();

        // tratiement des cellules en feu actuelles uniquement
        for (Position fire : currentGrid.getBurningCells()) {

            int x = fire.x();
            int y = fire.y();

            // la cellule en feu devient cendre
            nextGrid[y][x] = CellState.ASH;

            // propagation
            spread(currentGrid, nextGrid, x + 1, y, p, nextBurning);
            spread(currentGrid, nextGrid, x - 1, y, p, nextBurning);
            spread(currentGrid, nextGrid, x, y + 1, p, nextBurning);
            spread(currentGrid, nextGrid, x, y - 1, p, nextBurning);
        }

        return new ForestGrid(nextGrid, nextBurning);
		
		

	}
	
	private void spread(ForestGrid currentGrid, CellState[][] next, int x, int y, double p, Set<Position> burningCells) {
		if (x < 0 || y < 0 || x >= currentGrid.getWidth() || y >= currentGrid.getHeight()) {
			return;
		}
		
		if (currentGrid.getCellState(x, y) != CellState.FOREST) {
			return;
		}
		
		if (next[y][x] == CellState.BURNING) {
		    return;
		}
		
		if (random.nextDouble() < p) {
			next[y][x] = CellState.BURNING;
			burningCells.add(new Position(x,y));
		}
		

	}


}
