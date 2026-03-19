package view;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JPanel;
import javax.swing.Timer;

public class TimerPanel extends JPanel { // timer au dessus de la tête du personnage, pour les actions non instantanées
    private int progress = 0; // de 0 à 100
    private boolean active = false;
    private final Timer timer;
    private int x;
    private int y;

    public TimerPanel(GamePanel gamePanel, int x, int y) {
        gamePanel.add(this);
        this.x = x;
        this.y = y;
        timer = new Timer(5, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (progress < 70) {
                    progress++;
                } else {
                    active = false;
                    progress = 0;
                    timer.stop();
                    gamePanel.getInventory().addResource(gamePanel.getClickedTile().getType().getResourceType()); // Ajoute la ressource cliquée auparavant à l'inventaire
                    gamePanel.getInventoryPanel().update(); // Mettre à jour l'affichage de l'inventaire
                }
            }
        });
    }

    public void start() {
        active = true;
        progress = 0;
        timer.start();
    }

    public int getProgress() { return progress; }
    public int getX() { return x; }
    public int getY() { return y; }

}
