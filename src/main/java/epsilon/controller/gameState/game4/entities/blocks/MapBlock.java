package epsilon.controller.gameState.game4.entities.blocks;

import java.awt.Graphics2D;

import epsilon.controller.gameState.game4.entities.Player;

public interface MapBlock{
    int affectPlayer(Player player);
    void update();
    void draw(Graphics2D g2d, int xOffset, int yOffset, int scale);
}