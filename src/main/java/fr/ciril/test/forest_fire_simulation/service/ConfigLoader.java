package fr.ciril.test.forest_fire_simulation.service;

import java.io.IOException;
import java.io.InputStream;

import org.springframework.stereotype.Service;

import fr.ciril.test.forest_fire_simulation.model.SimulationConfig;
import tools.jackson.databind.ObjectMapper;

@Service
public class ConfigLoader {

    private final ObjectMapper objectMapper;

    public ConfigLoader(ObjectMapper objectMapper) {
    	this.objectMapper = objectMapper;
    }

    public SimulationConfig load() throws IOException {

    	try (InputStream inputStream = getClass().getClassLoader().getResourceAsStream("simulation-config.json")) {

    		if (inputStream == null) {
    			throw new IllegalStateException("simulation-config.json introuvable");
    		}

    		return objectMapper.readValue(inputStream, SimulationConfig.class);
    	}

    }
}
