package com.robotics;

import java.util.List;

public class DataLogger {
    public static void printSummary(List<double[]> data, double setpoint) {
        double maxOvershoot = 0;
        double steadyState = data.get(data.size() - 1)[1];
        for (double[] d : data) {
            double overshoot = (d[1] - setpoint) / setpoint * 100;
            if (overshoot > maxOvershoot) maxOvershoot = overshoot;
        }
        System.out.printf("Steady state: %.2f%n", steadyState);
        System.out.printf("Steady state error: %.4f%n", Math.abs(setpoint - steadyState));
        System.out.printf("Max overshoot: %.2f%%%n", maxOvershoot);
    }
}
