package view;

import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import enums.MachineVariant;
import model.Inventory;
import model.Item;
import model.machine.Machine;

public class MachinePanel extends JPanel {

    private Inventory inventory;
    private JLabel outputLabel;
    private GamePanel gamePanel;
    private Machine machine;

    public MachinePanel(GamePanel gamePanel, Inventory inventory) {
        this.gamePanel = gamePanel;
        gamePanel.add(this);
        this.inventory = inventory;
        setLayout(new GridLayout(5, 3, 8, 8));
        setBackground(new Color(0, 0, 0, 200)); // Fond semi-transparent
        setBounds(793, 10, 300, 500); // Position et taille de l'inventaire
        setVisible(false);
    }

    public void toggle() {
        setVisible(!isVisible());
        update();
    }

    public void close() {
        setVisible(false);
    }

    public void update() {
        if (!isVisible()) {
            return;
        }
        removeAll();
        
        if (machine.getInputResources() != null) {
            JPanel panel = new JPanel();
            panel.setLayout(new FlowLayout());
            add(panel);
            for (Item r : machine.getInputResources()) {
                JLabel label = new JLabel(r.getType().getName() + " : " + r.getQuantity());
                label.setForeground(Color.WHITE);
                label.setBackground(r.getType().getColor());
                label.setOpaque(true);
                label.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // Combine borders
                panel.add(label);

                JButton button = new JButton("Add");
                button.setFocusable(false);
                button.addActionListener(e ->  {
                    if (inventory.getResource(r.getType()) != null) {
                        r.addQuantity(1);
                        inventory.removeResource(r, 1);
                    }
                    gamePanel.getInventoryPanel().update();
                    update();
                });
                panel.add(button);  
            }
        }

        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout());
        if (machine.getMachineVariant() != MachineVariant.DEFAULT) {
            panel.setBackground(Color.ORANGE);
        }
        add(panel);

        JLabel label = new JLabel(machine.getOutputResource().getType().getName());
        label.setForeground(Color.WHITE);
        label.setBackground(machine.getOutputResource().getType().getColor());
        label.setOpaque(true);
        label.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // Combine borders
        panel.add(label);

        outputLabel = new JLabel(String.valueOf(machine.getOutputResource().getQuantity()));
        outputLabel.setForeground(Color.WHITE);
        outputLabel.setBackground(machine.getOutputResource().getType().getColor());
        outputLabel.setOpaque(true);
        outputLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // Combine borders
        panel.add(outputLabel);

        
        JButton button = new JButton("Take all");
        button.setFocusable(false);
        button.addActionListener(e ->  {
            if (machine.getOutputResource().getQuantity() > 0) {
                inventory.addResource(machine.getOutputResourceType(), machine.getOutputResource().getQuantity());
            }
            machine.getOutputResource().removeQuantity(machine.getOutputResource().getQuantity());
            gamePanel.getInventoryPanel().update();
            update();
        });
        panel.add(button);  

        revalidate();
    }

    public Machine getMachine() { return machine; }
    public void setMachine(Machine machine) { this.machine = machine; }

}
