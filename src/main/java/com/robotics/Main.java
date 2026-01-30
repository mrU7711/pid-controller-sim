package com.robotics;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        PIDController pid = new PIDController(2.0, 0.5, 0.1);
        PlantModel plant = new PlantModel(1.0, 0.5);
        double setpoint = 100.0;
        Simulator sim = new Simulator(pid, plant, setpoint, 0.01);

        System.out.println("PID Controller Simulation");
        System.out.printf("Kp=%.1f Ki=%.1f Kd=%.1f%n", pid.getKp(), pid.getKi(), pid.getKd());
        System.out.printf("Setpoint: %.1f%n", setpoint);

        List<double[]> data = sim.simulate(10.0);
        DataLogger.printSummary(data, setpoint);

        double settlingTime = sim.computeSettlingTime(data, 0.02);
        System.out.printf("Settling time (2%%): %.2f s%n", settlingTime);
    }
}
