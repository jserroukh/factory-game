package enums;

import model.Map;

public enum MachineVariant {
    DEFAULT(""),
    FAST("Rapide"),
    XL("XL"),
    VERSATILE("Polyvalent"),
    FRAGILE("Fragile");

    String name;

    MachineVariant(String name) {
        this.name = name;
    }

    public static MachineVariant getFromName(String name) {
        for (MachineVariant mv : values()) {
            if (mv.getName().equals(name)) {
                return mv;
            }
        }
        return MachineVariant.DEFAULT;
    }

    public static MachineVariant getRandomVariant() {
        return values()[Map.getRandomInt(1, values().length)];
    }

    public String getName() { return name; }

}