package epsilon.controller.gameState.game4.entities.blocks;

import java.awt.Color;
import java.awt.Graphics2D;

import epsilon.controller.gameState.game4.entities.Player;

public class RechargeBlock implements MapBlock{
    int blinkWhite;
    int fixer;
    public RechargeBlock(){
        blinkWhite = 180;
        fixer = -15;
    }
    @Override
    public int affectPlayer(Player player) {
        if(player.getHP() < player.getMAXHP()){
            player.changeHP(player.getHP());
        }
        return -1;
    }

    @Override
    public void update() {
        if(blinkWhite == 180){
            fixer = -15;
        }
        if(blinkWhite == 0){
            fixer = 15;
        }
        blinkWhite += fixer;
    }

    @Override
    public void draw(Graphics2D g2d, int xOffset, int yOffset, int scale) {
        g2d.setColor(new Color(blinkWhite, 255, blinkWhite));
        g2d.fillOval(xOffset, yOffset, scale-1, scale-1);
    }
    
}