package enums;

import java.awt.Color;

import model.Map;
import model.Tile;
import model.machine.Drill;
import model.machine.Factory;
import model.machine.Furnace;
import model.machine.Sawmill;
import model.machine.Woodcutter;

public enum MachineType implements ItemType {
    DRILL("Foreuse", 4, new Color(80, 80, 80), Drill.class),
    FURNACE("Fourneau", 6, new Color(244,67,54), Furnace.class),
    WOODCUTTER("Bûcheron 2000", 8, new Color(192, 105, 105), Woodcutter.class),
    SAWMILL("Scierie", 10, new Color(110, 72, 121), Sawmill.class),
    FACTORY("Usine", 20, new Color(162,54,244), Factory.class);

    final String name;
    final int cost;
    final Color color;
    final Class<?> machineClass;
    TileType[] tileTypes; // types de tuile où cette machine est plaçable
    MachineVariant variant;
    
    MachineType(String name, int cost, Color color, Class<?> machineClass) {
        this.name = name;
        this.cost = cost;
        this.color = color;
        this.machineClass = machineClass;
        variant = MachineVariant.DEFAULT;
    }

    public static void initializeTileTypes() { // si jamais on met ceci dans le constructeur, certains TileType comme le COAL et l'IRON n'ont pas le temps d'être initialisés, et l'on se retrouve avec [null,null] dans le tableau pour la DRILL. Il faut donc le faire plus tard.
        DRILL.tileTypes = new TileType[] {TileType.COAL, TileType.IRON};
        FURNACE.tileTypes = new TileType[] {TileType.GRASS};
        WOODCUTTER.tileTypes = new TileType[] {TileType.TREE};
        SAWMILL.tileTypes = new TileType[] {TileType.GRASS};
        FACTORY.tileTypes = new TileType[] {TileType.GRASS};
    }

    public boolean placableOnTile(Tile tile) {
        for (TileType t : tileTypes) {
            if (t.equals(tile.getType())) {
                return true;
            }
        }
        return false;
    }

    public Object createInstance(MachineVariant machineVariant) {
        try {
            return machineClass.getDeclaredConstructor(MachineVariant.class).newInstance(machineVariant);
        } catch (Exception e) {
            throw new RuntimeException("Failed to create instance for " + name, e);
        }
    }

    public boolean hasVariant() {
        return variant != MachineVariant.DEFAULT;
    }

    public void setRandomVariant() {
        variant = MachineVariant.getRandomVariant();
    }

    public static MachineType getRandom() {
        return values()[Map.getRandomInt(values().length)];
    }

    public static MachineType getFromName(String name) {
        for (MachineType mt : values()) {
            if (mt.getName().equals(name)) {
                return mt;
            }
        }
        return MachineType.DRILL;
    }

    @Override public String getName() { return name; }
    @Override public int getCost() { return cost; }
    @Override public Color getColor() { return color; }
    public TileType[] getTileTypes() { return tileTypes; }
    public MachineVariant getVariant() { return variant; }
 
}
