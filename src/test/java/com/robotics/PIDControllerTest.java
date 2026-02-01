package com.robotics;

import org.junit.Test;
import static org.junit.Assert.*;

public class PIDControllerTest {
    @Test
    public void testProportional() {
        PIDController pid = new PIDController(1.0, 0, 0);
        double out = pid.compute(10, 0, 0.01);
        assertEquals(10.0, out, 0.01);
    }

    @Test
    public void testZeroError() {
        PIDController pid = new PIDController(1.0, 0.5, 0.1);
        double out = pid.compute(5, 5, 0.01);
        assertEquals(0.0, out, 0.01);
    }

    @Test
    public void testReset() {
        PIDController pid = new PIDController(1.0, 1.0, 0);
        pid.compute(10, 0, 0.01);
        pid.reset();
        double out = pid.compute(10, 0, 0.01);
        assertEquals(10.1, out, 0.1);
    }

    @Test
    public void testOutputLimits() {
        PIDController pid = new PIDController(100, 0, 0);
        pid.setOutputLimits(-5, 5);
        double out = pid.compute(100, 0, 0.01);
        assertEquals(5.0, out, 0.01);
    }
}
