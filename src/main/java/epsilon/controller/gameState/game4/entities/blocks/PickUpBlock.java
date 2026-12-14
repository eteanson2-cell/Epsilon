package epsilon.controller.gameState.game4.entities.blocks;

import java.awt.Color;
import java.awt.Graphics2D;

import epsilon.controller.gameState.game4.entities.Player;
import epsilon.model.entities.audio.AudioTrack;
import static epsilon.utils.FunctionUtils.displaySFX;

public abstract class PickUpBlock implements MapBlock{
    boolean isPicked;
    int blinkWhite;
    int fixer;
    public PickUpBlock(){
        isPicked = false;
        blinkWhite = 0;
        fixer = 15;
    }
    @Override
    public int affectPlayer(Player player){
        if(isPicked == false){
            giveToPlayer(player);
            AudioTrack sfx = new AudioTrack("RAMVirusFiles/pickUpObtained.wav");
            sfx.readFile();
            displaySFX(sfx);
            isPicked = true;
        }
        return -1;
    }
    @Override
    public void update(){
        if(isPicked == false){
            if(blinkWhite == 180){
                fixer = -15;
            }
            if(blinkWhite == 0){
                fixer = 15;
            }
            blinkWhite += fixer;
        }
        else{
            blinkWhite = 0;
        }
    }
    @Override
    public void draw(Graphics2D g2d, int xOffset, int yOffset, int scale) {
        g2d.setColor(new Color(blinkWhite, blinkWhite, 200));
        g2d.drawRect(xOffset, yOffset, scale-1, scale-1);
        if(isPicked == false){
            drawIcon(g2d, xOffset, yOffset, scale);
        }
    }
    protected abstract void giveToPlayer(Player player);
    protected abstract void drawIcon(Graphics2D g2d, int xOffset, int yOffset, int scale);
}