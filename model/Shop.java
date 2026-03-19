package model;

import java.util.ArrayList;

import enums.MachineType;
import enums.MachineVariant;

public class Shop {
    private int variantItemAmount;
    private ArrayList<Item> items; // liste des machines et ressources disponibles à la vente

    public Shop() {
        variantItemAmount = 3;
        items = new ArrayList<>();

        // Ajout des machines par défaut au magasin
        for (MachineType mt : MachineType.values()) {
            items.add(new Item(mt, 1));
        }

        // Ajout de machines spéciales au magasin
        for (int i = 0; i < variantItemAmount; i++) {
            items.add(new Item(MachineType.getRandom(), 1, MachineVariant.getRandomVariant()));
        }
    }

    public ArrayList<Item> getItems() { return items; }
}
