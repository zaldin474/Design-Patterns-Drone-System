import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("=== Emergency Rescue Drone System Interface ===");

        while (running) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1: Test Strategy (Landing Protocols)");
            System.out.println("2: Test Decorator (Equip Mission Tools)");
            System.out.println("3: Test Adapter (Legacy Sensor Data)");
            System.out.println("4: Test Flyweight (Map Memory Optimization)");
            System.out.println("5: End Mission (Exit)");
            System.out.print("Select an option: ");

            int mainChoice = scanner.nextInt();

            switch (mainChoice) {
                case 1:
                    // Testing Strategy Pattern
                    System.out.println("\n[System] Choose Emergency Strategy:");
                    System.out.println("1: Parachute Landing");
                    System.out.println("2: Return To Home");
                    System.out.print("Choice: ");
                    int sChoice = scanner.nextInt();

                    SmartDrone drone = new SmartDrone(new QuadcopterController());
                    if (sChoice == 1) drone.setLandingStrategy(new ParachuteLanding());
                    else drone.setLandingStrategy(new ReturnToHome());

                    drone.initiateEmergency();
                    break;

                case 2:
                    // Start with the base component
                    DroneFeature mission = new BasicDroneAction();
                    int cameraCount = 0;
                    String addMore = "yes";

                    System.out.println("\n[Mission] Equip Thermal Cameras");

                    while (addMore.equalsIgnoreCase("yes")) {
                        cameraCount++;
                        // Each wrap goes around the previous object, just like:
                        // beverage = new Mocha(beverage); beverage = new Whip(beverage);
                        mission = new ThermalCamera(mission, cameraCount);
                        mission = new ThermalCamera(mission, cameraCount);
                        mission = new ThermalCamera(mission, cameraCount);

                        System.out.println("Camera #" + cameraCount + " added. Add another? (yes/no): ");
                        addMore = scanner.next();
                    }

                    System.out.println("\n[Mission] Executing with " + cameraCount + " thermal camera(s):");
                    mission.execute();
                    break;

                case 3:
                    // Testing Adapter Pattern
                    System.out.println("\n[Sensor] Converting Legacy Data...");
                    SensorData adapter = new OxygenAdapter(new LegacyOxygenSensor());
                    System.out.println("Output: " + adapter.getJson());
                    break;

                case 4:
                    // Testing Flyweight Pattern
                    System.out.print("\n[Map] Number of points to mark: ");
                    int count = scanner.nextInt();
                    MapIcon sharedIcon = IconFactory.getIcon();
                    for (int i = 0; i < count; i++) {
                        sharedIcon.draw(39.0 + (i * 0.1), 32.0 + (i * 0.1));
                    }
                    System.out.println("Flyweight Memory Hash: " + System.identityHashCode(sharedIcon));
                    break;

                case 5:
                    // Mission End Option
                    System.out.println("\n[System] Ending Mission... All drones returning to base.");
                    running = false; // Breaks the loop
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }

        System.out.println("=== Program Terminated ===");
        scanner.close();
    }
}