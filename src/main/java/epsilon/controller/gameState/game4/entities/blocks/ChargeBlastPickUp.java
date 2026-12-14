package epsilon.controller.gameState.game4.entities.blocks;

import java.awt.Graphics2D;

import epsilon.controller.gameState.game4.entities.Player;

public class ChargeBlastPickUp extends PickUpBlock{

    @Override
    protected void giveToPlayer(Player player) {
        player.turnOnChargeBlast();
    }

    @Override
    protected void drawIcon(Graphics2D g2d, int xOffset, int yOffset, int scale) {
        
    }

}