package epsilon.controller.gameState.game4.entities.blocks;

import java.awt.Color;
import java.awt.Graphics2D;

import epsilon.controller.gameState.game4.entities.Player;

public class HurtBlock implements MapBlock{

    @Override
    public int affectPlayer(Player player) {
        player.undoMove();
        if(player.isHurt() == false){
            player.changeHP(-10);
            player.setInvFrames(180);
        }
        
        return -1;
    }

    @Override
    public void update() {

    }

    @Override
    public void draw(Graphics2D g2d, int xOffset, int yOffset, int scale) {
        g2d.setColor(new Color(255,0,255));
        g2d.drawRect(xOffset, yOffset, scale-1, scale-1);
    }

}