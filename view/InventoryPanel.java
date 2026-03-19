package view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

import controller.GameController;
import enums.MachineType;
import model.GameState;
import model.Item;

public class InventoryPanel extends JScrollPane {

    private GameState gameState;
    private GameController gameController;
    private JPanel mainPanel;
    private ArrayList<JButton> sellButtons;
    
    public InventoryPanel(GameState gameState) {
        this.gameState = gameState;

        // JScrollPane
        setBounds(10, 50, 300, 460); // Position et taille de l'inventaire
        setVisible(false);
        setBackground(new Color(0, 0, 0, 0));
        setBorder(null);
        
        mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(new Color(0, 0, 0, 200));
        setViewportView(mainPanel);

        sellButtons = new ArrayList<>();
    }
    
    public void update() { // met à jour l'affichage de l'inventaire
        mainPanel.removeAll();
        for (Item r : gameState.getInventory().getResources()) {
            JPanel panel = new JPanel();
            panel.setLayout(new FlowLayout());
            panel.setMaximumSize(new Dimension(1000, 60));
            if (r.isVariant()) {
                panel.setBackground(Color.ORANGE);
            }
            mainPanel.add(panel);
            mainPanel.add(Box.createVerticalStrut(10));

            String itemName = r.getItemType().getName();
            if (r.isVariant()) {
                itemName += " " + r.getMachineVariant().getName();
            }
            itemName += " " + r.getQuantity();
            JLabel label = new JLabel(itemName);
            label.setForeground(Color.WHITE);
            label.setBackground(r.getType().getColor());
            label.setOpaque(true);
            label.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // Combine borders
            panel.add(label);

            JLabel costLabel = new JLabel(String.valueOf(r.getType().getCost()));
            costLabel.setForeground(Color.WHITE);
            costLabel.setBackground(r.getType().getColor());
            costLabel.setOpaque(true);
            costLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // Combine borders
            panel.add(costLabel);

            JButton button = new JButton("Sell");
            button.setFocusable(false);
            button.addActionListener(e -> gameController.handleInventorySellButton(e, r));
            panel.add(button);

            if (r.getType() instanceof MachineType) { // seules les machines peuvent être placées
                String buttonText = "Place";
                if (gameState.getInventory().isMachineSelected() && gameState.getInventory().getSelectedMachine().equals(r.getType())) {
                    buttonText = "Cancel";
                }
                JButton placeButton = new JButton(buttonText);
                placeButton.setFocusable(false);
                placeButton.addActionListener(e -> gameController.handleInventoryPlaceButton(e, r));
                panel.add(placeButton);
            }

            revalidate();
        }
    }
    
    public void toggle() { // affiche/masque le panneau d'inventaire
        setVisible(!isVisible());
        if (isVisible()) {
            update();
        }
    }

    public void open() {
        setVisible(true);
        update();
    }

    public void close() {
        setVisible(false);
    }

    public ArrayList<JButton> getSellButtons() { return sellButtons; }

    public void setGameController(GameController gameController) { this.gameController = gameController; }

}
