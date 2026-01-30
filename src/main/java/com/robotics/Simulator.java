package com.robotics;

import java.util.ArrayList;
import java.util.List;

public class Simulator {
    private PIDController pid;
    private PlantModel plant;
    private double setpoint;
    private double dt;

    public Simulator(PIDController pid, PlantModel plant, double setpoint, double dt) {
        this.pid = pid; this.plant = plant; this.setpoint = setpoint; this.dt = dt;
    }

    public List<double[]> simulate(double duration) {
        List<double[]> data = new ArrayList<>();
        int steps = (int)(duration / dt);
        for (int i = 0; i < steps; i++) {
            double t = i * dt;
            double measurement = plant.getPosition();
            double control = pid.compute(setpoint, measurement, dt);
            plant.update(control, dt);
            data.add(new double[]{t, measurement, control, setpoint - measurement});
        }
        return data;
    }

    public double computeSettlingTime(List<double[]> data, double tolerance) {
        for (int i = data.size() - 1; i >= 0; i--) {
            if (Math.abs(data.get(i)[3]) > tolerance * setpoint) {
                return (i < data.size() - 1) ? data.get(i + 1)[0] : data.get(i)[0];
            }
        }
        return 0;
    }
}
