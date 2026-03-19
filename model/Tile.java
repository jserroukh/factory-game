package model;

import enums.TileType;
import model.machine.Machine;

public class Tile {
    
    private TileType tileType;
    Machine machine; // machine éventuellement posée sur la case

    public Tile() {
        tileType = TileType.GRASS; // tuile d'herbe par défaut
    }

    public TileType getType() { return tileType; }
    public void setType(TileType tileType) { this.tileType = tileType; }

    public void fromString(String tileStr) {
        this.tileType = TileType.valueOf(tileStr);
    }

    public boolean hasMachine() {
        return machine != null;
    }

    public Machine getMachine() { return machine; }
    public void setMachine(Machine machine) { this.machine = machine; }

    // Méthode pour convertir un objet Tile en chaîne de caractères
    @Override
    public String toString() {
        return tileType.name();
    }
}
