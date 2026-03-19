package enums;

import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.IOException;

public enum TileType {
    GRASS("assets/tileicons/grass.png"),
    WATER("assets/tileicons/water.jpeg"),
    MARKET("assets/tileicons/market.png"),
    SPAWNPOINT("assets/tileicons/house.png"),
    COAL("assets/tileicons/coal2.png", ResourceType.COAL, MachineType.DRILL),
    IRON("assets/tileicons/iron2.png", ResourceType.IRON, MachineType.DRILL),
    TREE("assets/tileicons/tree.png", ResourceType.LOG, MachineType.WOODCUTTER);

    private BufferedImage image;
    private ResourceType resourceType; // type de ressource donnée par l'exploitation de la case

    TileType(String imagePath, ResourceType resourceType, MachineType machineType) {
        this.image = loadImage(imagePath);
        this.resourceType = resourceType;
    }

    TileType(String imagePath) {
        this(imagePath, null, null);
    }

    private BufferedImage loadImage(String imagePath) {
        try {
            // Charge l'image depuis le dossier "assets"
            return ImageIO.read(getClass().getClassLoader().getResource(imagePath));
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public BufferedImage getImage() {
        return image;
    }

    public ResourceType getResourceType() {
        return resourceType;
    }
}