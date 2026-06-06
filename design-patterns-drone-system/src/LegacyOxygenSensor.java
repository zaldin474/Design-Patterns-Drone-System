// Legacy Sensor
class LegacyOxygenSensor {
    float getVoltage() { return 0.85f; }
}

// Modern Interface
interface SensorData {
    String getJson();
}

class OxygenAdapter implements SensorData {
    private LegacyOxygenSensor sensor;
    public OxygenAdapter(LegacyOxygenSensor s) { this.sensor = s; }

    public String getJson() {
        float ppm = sensor.getVoltage() * 1000;
        return "{ \"oxygen_ppm\": " + ppm + " }";
    }
}