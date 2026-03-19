package model.machine;

import javax.swing.Timer;

import enums.MachineType;
import enums.MachineVariant;

public class Drill extends Machine {

    public Drill(MachineVariant machineVariant) {
        super(MachineType.DRILL, 10, 1000, machineVariant);

        timer = new Timer(productionTime, e -> {
            outputResource.addQuantity(1);
            if (outputResource.getQuantity() > storageLimit) {
                outputResource.setQuantity(storageLimit);
            }
            gamePanel.getMachinePanel().update();
            timer.restart();
        });
        timer.start();
    }
    
}
