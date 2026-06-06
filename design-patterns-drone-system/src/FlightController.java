// Implementation
interface FlightController {
    void move(double x, double y, double z);
}

class QuadcopterController implements FlightController {
    public void move(double x, double y, double z) {
        System.out.println("Quadcopter: Adjusting 4 motors to move to " + x + ", " + y);
    }
}

// Abstraction
abstract class Drone {
    protected FlightController controller;
    public Drone(FlightController controller) { this.controller = controller; }
    abstract void flyTo(double x, double y);
}

class RescueDrone extends Drone {
    public RescueDrone(FlightController controller) { super(controller); }
    @Override
    void flyTo(double x, double y) { controller.move(x, y, 50.0); }
}