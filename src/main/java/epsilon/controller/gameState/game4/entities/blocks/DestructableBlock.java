package epsilon.controller.gameState.game4.entities.blocks;

import java.awt.Color;
import java.awt.Graphics2D;

import epsilon.controller.gameState.game4.entities.Player;

public class DestructableBlock implements MapBlock{
    boolean isDestroyed = false;
    @Override
    public int affectPlayer(Player player) {
        if(!isDestroyed){
            player.undoMove();
        }
        return -1;
    }

    @Override
    public void update() {
        
    }

    @Override
    public void draw(Graphics2D g2d, int xOffset, int yOffset, int scale) {
        if(!isDestroyed){
            g2d.setColor(Color.YELLOW);
        }
        else{
            g2d.setColor(new Color(255, 255, 0, 128));
        }
        g2d.drawRect(xOffset, yOffset, scale-1, scale-1);
        g2d.drawLine(xOffset, yOffset, xOffset+scale-1, yOffset+scale-1);
        g2d.drawLine(xOffset+scale-1, yOffset, xOffset, yOffset+scale-1);
    }
    public void destroy(){
        isDestroyed = true;
    }
    public boolean isDestroyed(){
        return isDestroyed;
    }
    
}