package epsilon.controller.gameState.game4.entities.blocks;

import java.awt.Graphics2D;

import epsilon.controller.gameState.game4.entities.Player;
import epsilon.model.entities.figures.Image;

public class DamagePickUpBlock extends PickUpBlock{
    Image icon;
    public DamagePickUpBlock(){
        icon = new Image(0, 0, "RAMVirusFiles/damagePickUpIcon.png");
        icon.createNewImage();
    }
    @Override
    protected void giveToPlayer(Player player) {
        player.increaseBlastDamage();
    }

    @Override
    protected void drawIcon(Graphics2D g2d, int xOffset, int yOffset, int scale) {
        g2d.drawImage(icon.getBufferedImage(false), null, xOffset, yOffset);
    }

}