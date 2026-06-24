package fr.ciril.test.forest_fire_simulation.controller;

import java.io.IOException;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import fr.ciril.test.forest_fire_simulation.model.SimulationResult;
import fr.ciril.test.forest_fire_simulation.service.SimulationService;

@RestController
@RequestMapping("/api/simulation")
public class SimulationController {

    private final SimulationService simulationService;

    public SimulationController(SimulationService simulationService) {
        this.simulationService = simulationService;
    }

    @GetMapping("/run")
    public SimulationResult runSimulation() {

    	try {
    	    return simulationService.runSimulation();
    	} catch (IOException e) {
    	    throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Unable to load simulation configuration", e);
    	}
    }
}
