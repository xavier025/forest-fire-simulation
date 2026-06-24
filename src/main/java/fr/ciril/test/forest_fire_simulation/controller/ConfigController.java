package fr.ciril.test.forest_fire_simulation.controller;

import java.io.IOException;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import fr.ciril.test.forest_fire_simulation.model.SimulationConfig;
import fr.ciril.test.forest_fire_simulation.service.ConfigLoader;

@RestController
@RequestMapping("/api/config")
public class ConfigController {

    private final ConfigLoader configLoader;

    public ConfigController(ConfigLoader configLoader) {
        this.configLoader = configLoader;
    }

    @GetMapping
    public SimulationConfig getConfig() throws IOException {
        return configLoader.load();
    }
}
