package enums;

import java.awt.Color;

public interface ItemType { // assure que les énumérations enfants possèdent un nom, un coût et une couleur
    
    String getName();
    int getCost();
    Color getColor();

}
