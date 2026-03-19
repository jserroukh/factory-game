package model;

import enums.ItemType;
import enums.MachineVariant;

import java.util.ArrayList;

public class Inventory {
    private ArrayList<Item> resources;
    private int funds;
    private Item selectedMachine;

    public Inventory() {
        resources = new ArrayList<>();
        funds = 0;
    }

    public void addResource(ItemType itemType, int quantity, MachineVariant machineVariant) {
        for (Item r : resources) {
            if (r.getType().getName().equals(itemType.getName()) && r.getMachineVariant() == machineVariant) {
                r.addQuantity(quantity);
                return;
            }
        }
        // Si la ressource n'existe pas, l'ajouter
        resources.add(new Item(itemType, quantity, machineVariant));
    }

    public void addResource(ItemType itemType, int quantity) {
        addResource(itemType, quantity, MachineVariant.DEFAULT);
    }

    public void addResource(ItemType itemType) {
        addResource(itemType, 1);
    }

    public void addResource(Item item) {
        addResource(item.getItemType(), item.getQuantity(), item.getMachineVariant());
    }

    public void removeResource(ItemType itemType, int quantity, MachineVariant machineVariant) {
        for (Item r : resources) {
            if (r.getType().getName().equals(itemType.getName()) && r.getMachineVariant() == machineVariant) {
                r.removeQuantity(quantity);
                if (r.getQuantity() == 0) { // retire la ressource de la liste s'il n'en reste plus
                    resources.remove(r);
                }
                return;
            }
        }
    }

    public void removeResource(Item item, int quantity) {
        removeResource(item.getItemType(), quantity, item.getMachineVariant());
    }

    public void addFunds(int n) {
        funds += n;
    }

    public boolean isMachineSelected() {
        return selectedMachine != null;
    }

    public Item getResource(ItemType resourceType) {
        for (Item r : resources) {
            if (r.getType().equals(resourceType)) {
                return r;
            }
        }
        return null;
    }

    public ArrayList<Item> getResources() { return resources; }
    public int getFunds() { return funds; }
    public Item getSelectedMachine() { return selectedMachine; }

    public void setSeletedMachine(Item selectedMachine) { this.selectedMachine = selectedMachine; }

    @Override
    public String toString() {
        String result = "";
        for (Item r : resources) {
            result += r.getType().getName() + " : " + r.getQuantity() + "\n";
        }
        return result;
    }

}