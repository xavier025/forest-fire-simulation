package fr.ciril.test.forest_fire_simulation.service;

import java.io.IOException;

import org.springframework.stereotype.Service;

import fr.ciril.test.forest_fire_simulation.model.SimulationConfig;
import fr.ciril.test.forest_fire_simulation.model.SimulationResult;
import fr.ciril.test.forest_fire_simulation.simulation.FireSimulator;

@Service
public class SimulationService {

    private final ConfigLoader configLoader;
    private final FireSimulator fireSimulator;
    
    public SimulationService(ConfigLoader configLoader, FireSimulator fireSimulator) {
        this.configLoader = configLoader;
        this.fireSimulator = fireSimulator;
    }

    public SimulationResult runSimulation() throws IOException {

        SimulationConfig config = configLoader.load();

        return fireSimulator.simulate(config);
    }
}
