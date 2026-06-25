package fr.ciril.test.forest_fire_simulation.model;

import java.util.HashSet;
import java.util.Set;

public class ForestGrid {

	private final CellState[][] cellGrid;
	private final Set<Position> burningCells;
	
	public ForestGrid(int width, int height) {
		this.cellGrid = new CellState[height][width];
		this.burningCells = new HashSet<>();
		
		for (int y=0; y<height; y++) {
			for (int x=0; x<width; x++) {
				cellGrid[y][x] = CellState.FOREST;
			}
		}
	}

	public ForestGrid(CellState[][] grid, Set<Position> burningCells) {
		this.cellGrid = grid;
		this.burningCells = new HashSet<>(burningCells);
	}

	public static ForestGrid initFromConfig(SimulationConfig config) {
		ForestGrid grid = new ForestGrid(config.width(), config.height());
		
		for (Position p : config.initialFires()) {
			if (p.x() < 0 || p.y() < 0 || 
					p.x() >= config.width() || p.y() >= config.height()) {
				throw new IllegalArgumentException("invalid fire position : " + p);
			}
			grid.setCellState(p.x(), p.y(), CellState.BURNING);
			grid.burningCells.add(p);
		}
		return grid;
		
	}
	
	public int getWidth() {
		return cellGrid[0].length;
	}
	
	public int getHeight() {
		return cellGrid.length;
	}
	
	public Set<Position> getBurningCells() {
		return burningCells;
	}

	public CellState getCellState(int x, int y) {
		return cellGrid[y][x];
	}
	
	public void setCellState(int x, int y, CellState state) {
		cellGrid[y][x] = state;
	}
	
	public int getBurningCellCount() {
	    return burningCells.size();
	}
	
	public CellState[][] getCellGrid() {
	    return cellGrid;
	}

}
