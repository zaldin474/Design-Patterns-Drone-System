
interface DroneFeature {
    void execute();
}


class BasicDroneAction implements DroneFeature {
    public void execute() { 
        System.out.println("Base drone systems active."); 
    }
}


abstract class DroneDecorator implements DroneFeature {
    protected DroneFeature decoratedDrone;  // wrappee
    
    public DroneDecorator(DroneFeature drone) { 
        this.decoratedDrone = drone;  // wrappee = drone
    }
    
    public void execute() {
        decoratedDrone.execute();  // delegate to the wrapped object first
    }
}

class ThermalCamera extends DroneDecorator {
    private int cameraNumber;
    
    public ThermalCamera(DroneFeature drone, int number) { 
        super(drone);
        this.cameraNumber = number;
    }
    
    @Override
    public void execute() {
        decoratedDrone.execute();                           // call the one inside || can also use super.execute();
        System.out.println("+ Thermal Camera #" + cameraNumber + ": Scanning thermal signatures...");
    }
}