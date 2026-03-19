package controller;
import model.GameEngine;
import view.GamePanel;


public class GameLoop implements Runnable {
    Thread gamethread;
    GamePanel gamePanel;
    GameEngine gameEngine;
    private boolean running;

    public GameLoop(GamePanel gamePanel, GameEngine gameEngine) {
        this.gamePanel = gamePanel;
        this.gameEngine = gameEngine;
        running = false;//l'etat du jeux
    }

    public void start(){
        running = true;
        gamethread = new Thread(this);
        gamethread.start();
    }

    @Override
    public void run() {
        while (running) {
            gameEngine.update();
            gamePanel.repaint(); // Redessine le panneau de jeu ,(JComponent) qui appel paintComponent
                try {
                    Thread.sleep(16); // Pause pour limiter la vitesse de la boucle (environ 60 FPS)
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
        }
    }

    public void stop() {
        running = false;
        try {
            gamethread.join(); // Attendre que le thread se termine
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    // public static void main(String[] args) {
    //     GamePanel gamePanel = new GamePanel();
    //     GameLoop gameLoop = new GameLoop(gamePanel); 
    //     gameLoop.start(); 
    // }


}
