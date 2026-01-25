# PID Controller Simulator

A Java simulation of PID (Proportional-Integral-Derivative) controllers for robotic system control with multiple plant models and performance analysis.

## Project Structure

```
pid-controller-sim/
├── src/main/java/com/robotics/
│   ├── Main.java
│   ├── PIDController.java
│   ├── PlantModel.java
│   ├── Simulator.java
│   ├── Tuner.java
│   └── DataLogger.java
├── src/test/java/com/robotics/
│   ├── PIDControllerTest.java
│   └── SimulatorTest.java
├── config/pid_config.txt
├── pom.xml
└── README.md
```

## Building

```bash
mvn compile
mvn test
```

## License

MIT License
