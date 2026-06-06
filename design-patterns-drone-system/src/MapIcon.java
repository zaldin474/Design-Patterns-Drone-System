import java.util.HashMap;
import java.util.Map;

// Shared Flyweight Object
class MapIcon {
    private final String type = "RESCUE_POINT";
    private final String iconUrl = "icon.png"; // Shared image

    public void draw(double lat, double lon) {
        System.out.println("Drawing icon at " + lat + ", " + lon);
    }
}

// Factory
class IconFactory {
    private static final Map<String, MapIcon> icons = new HashMap<>();
    public static MapIcon getIcon() {
        if (!icons.containsKey("standard")) {
            icons.put("standard", new MapIcon());
        }
        return icons.get("standard");
    }
}