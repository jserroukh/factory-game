package view;

import javax.swing.JButton;
import javax.swing.JPanel;

import controller.GameController;
import controller.InputController;
import model.GameState;
import util.SaveData;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StartMenuPanel extends JPanel {
    private GameState gameState;
    private JButton newgameButton;
    private JButton continueButton;
    private JButton settingsButton;
    private JButton quitButton;
    private JButton fullscreenButton;
    private InputController inputController;
    private GameController gameController;

    public StartMenuPanel(GameState gameState) {
        this.gameState = gameState;
        setBackground(gameState.getStartMenuBgColor());
        setBounds(200, 200, gameState.getGameWidth() - 400, gameState.getGameHeight() - 400);

        initializeButtons();
    }

    public void setGameController(GameController gameController) {
        this.gameController = gameController;
        this.inputController = gameController.getInputController();
    }

    private void initializeButtons() {
        continueButton = new JButton("Continuer la partie");
        continueButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                gameController.startGame();
                SaveData.loadGame(gameState); // charger les données sauvegardées
                // if (loadedData != null) {
                //     gameState.setGameData(loadedData); // Mettre à jour l'état du jeu avec les données chargées
                //     System.out.println("Partie chargée avec succès !");
                // } else {
                //     System.out.println("Aucune partie sauvegardée trouvée.");
                // }
            }
        });
        add(continueButton);

        newgameButton = new JButton("Nouvelle partie");
        newgameButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("Nouvelle partie cliqué");
                if (gameController != null) {
                    gameController.startGame(); // Démarrer une nouvelle partie
                }
            }
        });
        add(newgameButton);

        settingsButton = new JButton("Réglages");
        settingsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("Réglages cliqué");
            }
        });
        add(settingsButton);

        fullscreenButton = new JButton("Plein écran");
        fullscreenButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("Plein écran cliqué");
                if (inputController != null) {
                    inputController.toggleFullscreen(); // Basculer en mode plein écran
                }
            }
        });
        add(fullscreenButton);

        quitButton = new JButton("Quitter");
        quitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("Quitter cliqué");
                System.exit(0); // Ferme l'application
            }
        });
        add(quitButton);
    }

    public JButton getNewgameButton() {
        return newgameButton;
    }

    public JButton getContinueButton() {
        return continueButton;
    }

    public JButton getSettingsButton() {
        return settingsButton;
    }

    public JButton getQuitButton() {
        return quitButton;
    }
}