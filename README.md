# RoboCup Home Simulation with GAIA

A multi-agent system simulation for RoboCup Home competition, implemented using the GAIA methodology, JADE framework, and JavaFX for the user interface.

## Overview

This project simulates a home environment where multiple intelligent agents collaborate to perform tasks. The system uses the GAIA (General Architecture for Intelligent Agents) methodology to design and organize the agents, their roles, and interactions.

## Features

- **Multi-Agent Architecture**: Implements various agents including Controller, Robot, Environment, and UI agents
- **GAIA Methodology**: Follows GAIA principles for agent organization and interaction protocols
- **Real-time Simulation**: JavaFX-based graphical interface for monitoring and interacting with the simulation
- **Task Coordination**: Centralized control with distributed execution
- **Modular Design**: Clean separation of concerns with roles and protocols

## Architecture

### Agents
- **ControllerAgent**: Central coordinator that manages task assignment and system oversight
- **RobotAgent**: Executes physical tasks in the home environment
- **EnvironmentAgent**: Monitors and reports on the state of the home environment
- **UIAgent**: Handles user interface interactions and displays

### Roles
- **ControllerRole**: Defines the responsibilities of the controller agent
- **RobotRole**: Specifies robot agent capabilities and behaviors
- **EnvironmentRole**: Manages environment monitoring tasks

### Interaction Protocols
- **TaskAssignment**: Protocol for assigning tasks from controller to robots
- **EnvironmentUpdate**: Protocol for updating environment state
- **StatusReport**: Protocol for agents to report their status to the controller

## Technologies Used

- **JADE (Java Agent DEvelopment Framework)**: For implementing the multi-agent system
- **JavaFX**: For the graphical user interface
- **Maven**: For project build and dependency management
- **GAIA Methodology**: For agent system design and organization

## Prerequisites

- Java 8 or higher
- Maven 3.x

## Installation

1. Clone the repository:
   ```bash
   git clone https://github.com/helqadiri03/RoboCupHome.git
   cd RoboCupHome
   ```

2. Build the project:
   ```bash
   mvn clean compile
   ```

## Usage

Run the application:
```bash
mvn exec:java -Dexec.mainClass="robocuphome.gaia.MainContainerGAIA"
```

Or package and run:
```bash
mvn package
java -jar target/robocuphome-simulation-1.0-SNAPSHOT.jar
```

The JavaFX application will start, displaying the home environment simulation with agent interactions.

## Project Structure

```
src/main/java/robocuphome/gaia/
├── MainContainerGAIA.java          # Main application entry point
├── agents/
│   ├── ControllerAgent.java
│   ├── EnvironmentAgent.java
│   └── RobotAgent.java
├── architecture/
│   └── OrganizationalStructure.java
├── interactions/
│   └── InteractionProtocols.java
├── roles/
│   ├── ControllerRole.java
│   ├── EnvironmentRole.java
│   └── RobotRole.java
└── ui/
    ├── AgentInteractionPanel.java
    ├── HomeEnvironmentPanel.java
    └── UIAgent.java
```

## Configuration

- JADE platform configuration is defined in `APDescription.txt`
- MTP (Message Transport Protocol) settings in `MTPs-RoboCupHome-GAIA-Main.txt`

## Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## License

This project is licensed under the MIT License - see the LICENSE file for details.

-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

![image](https://github.com/user-attachments/assets/aa722309-c59c-4975-8a01-bfbdd25af3e1)

