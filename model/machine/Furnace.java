package model.machine;

import java.util.ArrayList;

import javax.swing.Timer;

import enums.MachineType;
import enums.MachineVariant;
import enums.ResourceType;
import model.Item;

public class Furnace extends Machine {

    private boolean active;
    
    public Furnace(MachineVariant machineVariant) {
        super(MachineType.FURNACE, 20, 3000, machineVariant);
        inputResourceTypes = new ArrayList<>();
        inputResourceTypes.add(ResourceType.COAL);
        inputResourceTypes.add(ResourceType.IRON);
        inputResources = new ArrayList<>();
        inputResources.add(new Item(ResourceType.COAL, 0));
        inputResources.add(new Item(ResourceType.IRON, 0));
        outputResourceType = ResourceType.STEEL;
    }

    @Override
    public void startProduction() {
        if (active) {
            return;
        }
        for (Item r : inputResources) {
            if (r.getQuantity() == 0) {
                return;
            }
        }
        if (outputResource.getQuantity() == storageLimit) {
            return;
        }
        active = true;
        timer = new Timer(productionTime, e -> {
            outputResource.addQuantity(1);
            for (Item r : inputResources) {
                r.removeQuantity(1);
            }
            gamePanel.getMachinePanel().update();
            timer.stop();
            active = false;

        });
        timer.start();
    }

}
