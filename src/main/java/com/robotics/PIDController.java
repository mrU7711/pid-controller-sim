package com.robotics;

public class PIDController {
    private double kp, ki, kd;
    private double integral = 0;
    private double prevError = 0;
    private double outputMin = Double.NEGATIVE_INFINITY;
    private double outputMax = Double.POSITIVE_INFINITY;

    public PIDController(double kp, double ki, double kd) {
        this.kp = kp; this.ki = ki; this.kd = kd;
    }

    public void setOutputLimits(double min, double max) {
        this.outputMin = min; this.outputMax = max;
    }

    public double compute(double setpoint, double measurement, double dt) {
        double error = setpoint - measurement;
        integral += error * dt;
        double derivative = (dt > 0) ? (error - prevError) / dt : 0;
        double output = kp * error + ki * integral + kd * derivative;
        prevError = error;
        return Math.max(outputMin, Math.min(outputMax, output));
    }

    public void reset() {
        integral = 0; prevError = 0;
    }

    public double getKp() { return kp; }
    public double getKi() { return ki; }
    public double getKd() { return kd; }
}
