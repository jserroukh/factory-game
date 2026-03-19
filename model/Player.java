package model;

import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;

public class Player {
    private GameState gameState;
    private int x;
    private int y;
    private int speed;
    private BufferedImage spriteSheet; // La sprite sheet complète
    private BufferedImage currentFrame; // La frame actuelle à afficher
    private int spriteWidth = 16; // Largeur d'une frame
    private int spriteHeight = 24; // Hauteur d'une frame
    private int currentDirection = 0; // Direction actuelle (0 = bas, 1 = gauche, 2 = droite, 3 = haut)
    private int currentFrameIndex = 0; // Index de la frame actuelle dans l'animation
    private int frameCount = 4; // Nombre total de frames par direction
    private long lastUpdateTime; // Temps du dernier changement de frame
    private int animationSpeed = 200; // Vitesse de l'animation (en millisecondes)

    public Player(GameState gameState) {
        this.gameState = gameState;
        this.x = 688;
        this.y = 688;
        this.speed = 1;

        // Charger la sprite sheet
        try {
            spriteSheet = ImageIO.read(getClass().getResource("/assets/tileIcons/guy.png")); // Remplacez par le chemin de votre sprite sheet
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("Erreur lors du chargement de la sprite sheet du joueur");
        }

        // Initialiser la frame actuelle
        updateFrame();
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getSpeed() {
        return speed;
    }

    public void move(int deltaX, int deltaY) {
        this.x += deltaX * speed;
        this.y += deltaY * speed;

        // Mettre à jour la direction en fonction du mouvement
        if (deltaX < 0) {
            currentDirection = 2; // Droite
        } else if (deltaX > 0) {
            currentDirection = 1; // Gauche
        } else if (deltaY > 0) {
            currentDirection = 0; // Bas
        } else if (deltaY < 0) {
            currentDirection = 3; // Haut
        }

        // Collision avec les bords de la carte
        x = Math.max(x, 0);
        x = Math.min(x, gameState.getTileSize() * (gameState.getMap().getCOLS() - 1));
        y = Math.max(y, 0);
        y = Math.min(y, gameState.getTileSize() * (gameState.getMap().getROWS() - 1));

        // Mettre à jour l'animation
        updateAnimation();
    }

    public boolean isCloseTo(int x, int y) {
        return Math.sqrt(
            Math.pow(gameState.getGameWidth() / 2 - x, 2) +
            Math.pow(gameState.getGameHeight() / 2 - y, 2)
        ) < 150;
    }

    // Méthode pour récupérer l'image du joueur
    public BufferedImage getPlayerImage() {
        return currentFrame;
    }

    private void updateAnimation() {
        long currentTime = System.currentTimeMillis();
        if (currentTime - lastUpdateTime > animationSpeed) {
            currentFrameIndex = (currentFrameIndex + 1) % frameCount; // Passer à la frame suivante
            updateFrame(); // Mettre à jour la frame actuelle
            lastUpdateTime = currentTime;
        }
    }

    private void updateFrame() {
        // Calculer la position de la frame dans la sprite sheet
        int frameX = currentFrameIndex * spriteWidth;
        int frameY = currentDirection * spriteHeight;

        // Extraire la frame de la sprite sheet
        if (spriteSheet != null && frameX + spriteWidth <= spriteSheet.getWidth() && frameY + spriteHeight <= spriteSheet.getHeight()) {
            currentFrame = spriteSheet.getSubimage(frameX, frameY, spriteWidth, spriteHeight);
        }
    }
}