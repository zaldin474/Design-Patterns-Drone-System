# Design Patterns: Rescue Drone System

A Java simulation of a rescue drone system demonstrating structural and behavioral **design patterns**.

## Design Patterns Used
- **Decorator Pattern** — `DroneDecorator` adds features (ThermalCamera, RescueDrone) dynamically
- **Strategy Pattern** — `LandingStrategy` (ParachuteLanding) allows swappable landing behaviors
- **Adapter Pattern** — `OxygenAdapter` wraps `LegacyOxygenSensor` to a modern interface
- **Factory Pattern** — `IconFactory` creates map icons

## Features
- Modular drone feature system
- Pluggable flight controllers (QuadcopterController)
- Legacy sensor integration via Adapter

## Concepts Demonstrated
- Decorator, Adapter, Strategy, Factory patterns
- Interface-based design
- Extending behavior without modifying existing code

## How to Run
```
javac src/*.java -d bin/
java -cp bin Main
```
