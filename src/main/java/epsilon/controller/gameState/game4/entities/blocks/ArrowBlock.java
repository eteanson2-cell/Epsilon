package epsilon.controller.gameState.game4.entities.blocks;

import java.awt.Color;
import java.awt.Graphics2D;

import epsilon.controller.gameState.game4.entities.Direction;
import epsilon.controller.gameState.game4.entities.Player;
import epsilon.model.entities.figures.Polygon;

public class ArrowBlock implements MapBlock{
    Direction arrowDir;
    int blinkAlpha;
    int fixer;
    public ArrowBlock(Direction arrowDir){
        this.arrowDir = arrowDir;
        blinkAlpha = 255;
        fixer = -10;
    }
    @Override
    public int affectPlayer(Player player) {
        return -1;
    }

    @Override
    public void update() {
        if(blinkAlpha == 255){
            fixer = -10;
        }
        if(blinkAlpha == 125){
            fixer = 10;
        }
        blinkAlpha += fixer;
    }

    @Override
    public void draw(Graphics2D g2d, int xOffset, int yOffset, int scale) {
        g2d.setColor(Color.GRAY);
        g2d.drawRect(xOffset, yOffset, scale-1, scale-1);
        Polygon arrow = new Polygon(
            new double[]{xOffset+2, xOffset+scale-3, xOffset+2}, 
            new double[]{yOffset+2, yOffset+(scale/2), yOffset+scale-3}
        );
        arrow.setInsideColor(new Color(0,255,0,blinkAlpha));
        arrow.rotateFigure(arrowDir.getAngle());
        arrow.fill(g2d);
        
    }

}