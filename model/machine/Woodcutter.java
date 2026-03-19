package model.machine;

import javax.swing.Timer;

import enums.MachineType;
import enums.MachineVariant;

public class Woodcutter extends Machine {

    public Woodcutter(MachineVariant machineVariant) {
        super(MachineType.WOODCUTTER, 20, 1500, machineVariant);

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
