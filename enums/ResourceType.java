package enums;

import java.awt.Color;

public enum ResourceType implements ItemType {
    COAL("Charbon", 1, Color.GRAY),
    IRON("Fer", 2, Color.PINK),
    STEEL("Acier", 5, new Color(200,200,200)),
    LOG("Bûche", 1, new Color(125, 42, 42)),
    PLANK("Planche", 2, new Color(192, 149, 105)),
    TOOL("Outil", 10, new Color(67, 54, 244));
    
    final String name;
    final int cost;
    final Color color;
    
    ResourceType(String name, int cost, Color color) {
        this.name = name;
        this.cost = cost;
        this.color = color;
    }

    public static ResourceType getFromName(String name) {
        for (ResourceType rt : values()) {
            if (rt.getName().equals(name)) {
                return rt;
            }
        }
        return ResourceType.COAL;
    }

    @Override public String getName() { return name; }
    @Override public int getCost() { return cost; }
    @Override public Color getColor() { return color; }

}
