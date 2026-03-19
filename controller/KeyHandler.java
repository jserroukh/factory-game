package controller;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyHandler implements KeyListener {
    private InputController inputController;
    private boolean upPressed, downPressed, leftPressed, rightPressed;

    public KeyHandler(InputController inputController) {
        this.inputController = inputController;
    }
    
    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT: //gauche
            case KeyEvent.VK_Q:
                leftPressed = true;
                break;
            case KeyEvent.VK_RIGHT: //droite
            case KeyEvent.VK_D:
                rightPressed = true; 
                break;
            case KeyEvent.VK_UP: //haut
            case KeyEvent.VK_Z:
                upPressed = true; 
                break;
            case KeyEvent.VK_DOWN: //bas
            case KeyEvent.VK_S:
                downPressed = true;
                break;
            case KeyEvent.VK_E: // Inventaire
                inputController.togglePanels();
                break;
            case KeyEvent.VK_F:
                inputController.toggleFullscreen();
                break;
            case KeyEvent.VK_M:
                inputController.cheat();
        }   
    }

    @Override
    public void keyTyped(KeyEvent e) {} // ça me les a mis en auto mais je pense que cest pas utile pour nous

    @Override
    public void keyReleased(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT:
            case KeyEvent.VK_Q:
                leftPressed = false;
                break;
            case KeyEvent.VK_RIGHT:
            case KeyEvent.VK_D:
                rightPressed = false;
                break;
            case KeyEvent.VK_UP:
            case KeyEvent.VK_Z:
                upPressed = false;
                break;
            case KeyEvent.VK_DOWN:
            case KeyEvent.VK_S:
                downPressed = false;
                break;
        }
    }

    public boolean isUpPressed() {
        return upPressed;
    }

    public boolean isDownPressed() {
        return downPressed;
    }

    public boolean isLeftPressed() {
        return leftPressed;
    }

    public boolean isRightPressed() {
        return rightPressed;
    }
    
}
