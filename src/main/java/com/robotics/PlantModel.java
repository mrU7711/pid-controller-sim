package com.robotics;

public class PlantModel {
    private double mass;
    private double damping;
    private double position = 0;
    private double velocity = 0;

    public PlantModel(double mass, double damping) {
        this.mass = mass; this.damping = damping;
    }

    public double update(double force, double dt) {
        double acceleration = (force - damping * velocity) / mass;
        velocity += acceleration * dt;
        position += velocity * dt;
        return position;
    }

    public double getPosition() { return position; }
    public double getVelocity() { return velocity; }

    public void reset() { position = 0; velocity = 0; }
}
