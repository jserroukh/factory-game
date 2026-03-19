package view;

import java.awt.Color;
import java.awt.FlowLayout;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

import controller.GameController;
import enums.ItemType;
import enums.MachineType;
import model.GameState;
import model.Inventory;
import model.Item;

public class ShopPanel extends JScrollPane {

    private GameState gameState;
    private GamePanel gamePanel;
    private GameController gameController;
    
    public ShopPanel(GameState gameState, GamePanel gamePanel) {
        this.gameState = gameState;
        this.gamePanel = gamePanel;
        gamePanel.add(this);

        // JScrollPane
        setBounds(793, 10, 300, 500); // Position et taille de l'inventaire
        setVisible(false);
        setBackground(new Color(0, 0, 0, 0));
        setBorder(null);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(new Color(0, 0, 0, 200));
        setViewportView(mainPanel);
                
        for (Item r : gameState.getShop().getItems()) {
            ItemType item = r.getItemType();

            JPanel panel = new JPanel();
            panel.setLayout(new FlowLayout());
            if (r.isVariant()) {
                panel.setBackground(Color.ORANGE);
            }
            mainPanel.add(panel);
            mainPanel.add(Box.createVerticalStrut(10));

            String itemName = item.getName();
            if (r.isVariant()) {
                itemName += " " + r.getMachineVariant().getName();
            }
            JLabel label = new JLabel(itemName);
            label.setForeground(Color.WHITE);
            label.setBackground(item.getColor());
            label.setOpaque(true);
            label.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // Combine borders
            panel.add(label);

            JLabel costLabel = new JLabel(String.valueOf(item.getCost()));
            costLabel.setForeground(Color.WHITE);
            costLabel.setBackground(item.getColor());
            costLabel.setOpaque(true);
            costLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // Combine borders
            panel.add(costLabel);

            JButton button = new JButton("Buy");
            button.setFocusable(false);
            button.addActionListener(e -> gameController.handleShopBuyButton(e, r));
            panel.add(button);
        }
    }

    public void toggle() {
        if (isVisible()) {
            close();
        } else {
            open();
        }
    }

    public void open() {
        if (closeToShop()) {
            setVisible(true);
        } else {
            setVisible(false);
        }
    }

    public void close() {
        setVisible(false);
    }

    public boolean closeToShop() {
        return Math.sqrt(
            Math.pow(gamePanel.getPlayer().getX() - gamePanel.getMap().getCOLS() / 2 * gamePanel.getTILE_SIZE(), 2) +
            Math.pow(gamePanel.getPlayer().getY(), 2)
        ) < 150;
    }

    public void setGameController(GameController gameController) { this.gameController = gameController; }

}
