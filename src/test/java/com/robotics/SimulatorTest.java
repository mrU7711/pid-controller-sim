package com.robotics;

import org.junit.Test;
import static org.junit.Assert.*;
import java.util.List;

public class SimulatorTest {
    @Test
    public void testSimulationProducesData() {
        PIDController pid = new PIDController(1.0, 0.1, 0.05);
        PlantModel plant = new PlantModel(1.0, 0.5);
        Simulator sim = new Simulator(pid, plant, 10.0, 0.01);
        List<double[]> data = sim.simulate(1.0);
        assertEquals(100, data.size());
    }

    @Test
    public void testConvergence() {
        PIDController pid = new PIDController(5.0, 1.0, 0.5);
        PlantModel plant = new PlantModel(1.0, 1.0);
        Simulator sim = new Simulator(pid, plant, 10.0, 0.01);
        List<double[]> data = sim.simulate(20.0);
        double finalPos = data.get(data.size() - 1)[1];
        assertTrue(Math.abs(finalPos - 10.0) < 1.0);
    }
}
