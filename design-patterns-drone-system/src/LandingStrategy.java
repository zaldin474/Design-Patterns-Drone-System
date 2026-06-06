interface LandingStrategy {
    void land();
}

class ParachuteLanding implements LandingStrategy {
    public void land() { System.out.println("Deploying parachute..."); }
}


class SmartDrone extends RescueDrone {
    private LandingStrategy strategy;
    public SmartDrone(FlightController ctrl) { super(ctrl); }

    public void setLandingStrategy(LandingStrategy s) { this.strategy = s; }
    public void initiateEmergency() { strategy.land(); }
}