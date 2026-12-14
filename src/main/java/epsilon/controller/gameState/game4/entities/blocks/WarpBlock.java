package epsilon.controller.gameState.game4.entities.blocks;

import java.awt.Color;
import java.awt.Graphics2D;

public abstract class WarpBlock implements MapBlock{
    int frame = 1;
    int timer = 0;
    @Override
    public void update() {
        if(timer == 4){
            if(frame == -1){
                frame = 1;
            }
            else{
                frame = -1;
            }
            timer = 0;
        }
        else{
            timer++;
        }
    }
    @Override
    public void draw(Graphics2D g2d, int xOffset, int yOffset, int scale) {
        int blue = 127;
        int fixer = 64*frame;
        int fixer2 = 1;
        for (int i = 0; i < 14; i+=2) {
            if(fixer2 == 1){
                fixer2 = -1;
            }
            else{
                fixer2 = 1;
            }
            g2d.setColor(new Color(0,0,blue+(fixer*fixer2)));
            g2d.fillRect(xOffset+i, yOffset+i, scale-1-(i*2), scale-1-(i*2));
        }
    }
}