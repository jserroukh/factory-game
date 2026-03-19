package model;

import enums.ItemType;
import enums.MachineType;
import enums.MachineVariant;
import enums.ResourceType;

public class Item {
    private ItemType itemType;
    private int quantity;
    private MachineVariant machineVariant;

    public Item(ItemType itemType, int quantity, MachineVariant machineVariant) {
        this.itemType = itemType;
        this.quantity = quantity;
        this.machineVariant = machineVariant;
    }

    public Item(ItemType itemType, int quantity) {
        this(itemType, quantity, MachineVariant.DEFAULT);
    }


    public void addQuantity(int amount) {
        quantity += amount;
    }

    public void removeQuantity(int amount) {
        quantity = Math.max(quantity - amount, 0);
    }
    
    public ItemType getType() { return itemType; }
    public int getQuantity() { return quantity; }
    
    // Méthode pour convertir une chaîne de caractères en objet Item
    public void fromString(String resourceStr) {
        String[] parts = resourceStr.split(",");
        if (parts[0].equals("enums.ResourceType")) {
            itemType = ResourceType.getFromName(parts[1]);
        } else {
            itemType = MachineType.getFromName(parts[1]);
        }
        quantity = Integer.parseInt(parts[2]);
        if (parts.length > 3) {
            machineVariant = MachineVariant.getFromName(parts[3]);
        }
    }

    public boolean isVariant() {
        return machineVariant != MachineVariant.DEFAULT;
    }

    public ItemType getItemType() { return itemType; }
    public MachineVariant getMachineVariant() { return machineVariant; }

    public void setQuantity(int quantity) { this.quantity = quantity; }

    // Méthode pour convertir un objet Resource en chaîne de caractères
    @Override
    public String toString() {
        return getType().getClass().getName() + "," + getType().getName() + "," + quantity + "," + machineVariant.getName();
    }
}
