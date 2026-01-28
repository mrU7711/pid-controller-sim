package com.robotics;

public class Tuner {
    public static PIDController zieglerNicholsPI(double ku, double tu) {
        return new PIDController(0.45 * ku, 0.54 * ku / tu, 0);
    }

    public static PIDController zieglerNicholsPID(double ku, double tu) {
        return new PIDController(0.6 * ku, 1.2 * ku / tu, 0.075 * ku * tu);
    }
}
