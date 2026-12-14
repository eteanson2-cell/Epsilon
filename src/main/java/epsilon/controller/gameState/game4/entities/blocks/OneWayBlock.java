package epsilon.controller.gameState.game4.entities.blocks;

import java.awt.Color;
import java.awt.Graphics2D;

import epsilon.controller.gameState.game4.entities.Direction;
import epsilon.controller.gameState.game4.entities.Player;

public class OneWayBlock implements MapBlock{
    Direction blockDir;
    public OneWayBlock(Direction dir){
        blockDir = dir;
    }
    public Direction getDirection(){
        return blockDir;
    }
    @Override
    public int affectPlayer(Player player) {
        if(Direction.areOposite(player.getDirection(), blockDir)){
            player.undoMove();
        }
        return -1;
    }

    @Override
    public void update() {

    }

    @Override
    public void draw(Graphics2D g2d, int xOffset, int yOffset, int scale) {
        g2d.setColor(Color.GRAY);
        g2d.drawRect(xOffset, yOffset, scale-1, scale-1);
        g2d.setColor(Color.GREEN);
        switch (blockDir) {
            case UP -> {
                g2d.drawLine(xOffset, yOffset, xOffset+scale-1, yOffset);
            }
            case DOWN -> {
                g2d.drawLine(xOffset, yOffset+scale-1, xOffset+scale-1, yOffset+scale-1);
            }
            case LEFT -> {
                g2d.drawLine(xOffset, yOffset, xOffset, yOffset+scale-1);
            }
            case RIGHT -> {
                g2d.drawLine(xOffset+scale-1, yOffset, xOffset+scale-1, yOffset+scale-1);
            }
        }
    }

}