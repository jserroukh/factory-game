package model.machine;

import java.util.ArrayList;

import javax.swing.Timer;

import enums.MachineType;
import enums.MachineVariant;
import enums.ResourceType;
import model.Item;

public class Sawmill extends Machine {

    private boolean active;

    public Sawmill(MachineVariant machineVariant) {
        super(MachineType.SAWMILL, 20, 3000, machineVariant);
        inputResourceTypes = new ArrayList<>();
        inputResourceTypes.add(ResourceType.LOG);
        inputResources = new ArrayList<>();
        inputResources.add(new Item(ResourceType.LOG, 0));
        outputResourceType = ResourceType.PLANK;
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
