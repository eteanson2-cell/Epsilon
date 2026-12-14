package epsilon.controller.gameState.game4.entities.enemies;

import java.awt.Color;
import java.awt.Graphics2D;

import epsilon.controller.gameState.game4.entities.Blast;
import epsilon.controller.gameState.game4.entities.Direction;
import epsilon.controller.gameState.game4.entities.Player;

public class Virus3 extends VirusEnemy{
    Direction laserDirection;
    public Virus3(int hitpoints, int initX, int initY, int damage, Direction laserDirection) {
        super(hitpoints, initX, initY, 0, 0, damage);
        this.laserDirection = laserDirection;
    }

    @Override
    public void hitByBlast(Blast hitblast) {
        hitpoints -= hitblast.getDamage()/2;
    }

    @Override
    public void update() {
        
    }

    public void hitPlayer(Player player){
        switch (laserDirection) {
            case UP -> {
                if(player.getXIndex() == xIndex && player.getYIndex() < yIndex){
                    hurtPlayer(player);
                }
            }
            case DOWN -> {
                if(player.getXIndex() == xIndex && player.getYIndex() > yIndex){
                    hurtPlayer(player);
                }
            }
            case LEFT -> {
                if(player.getYIndex() == yIndex && player.getXIndex() < xIndex){
                    hurtPlayer(player);
                }
            }
            case RIGHT -> {
                if(player.getYIndex() == yIndex && player.getXIndex() > xIndex){
                    hurtPlayer(player);
                }
            }
        }
    }
    private void hurtPlayer(Player player){
        player.changeHP(-damage);
        player.setInvFrames(120);
    }

    @Override
    public void draw(Graphics2D g2d, int xOffset, int yOffset, int scale) {
        g2d.setColor(Color.RED);
        g2d.fillRect((xIndex-xOffset)*scale, (yIndex-yOffset)*scale, scale-1, scale-1);
        g2d.setColor(Color.WHITE);
        switch (laserDirection) {
            case DOWN -> {
                g2d.fillRect((xIndex-xOffset)*scale, (yIndex+1-yOffset)*scale, scale-1, Integer.MAX_VALUE);
            }
            case UP -> {
                g2d.fillRect((xIndex-xOffset)*scale, 0, scale-1, (yIndex-yOffset)*scale);
            }
            case LEFT -> {
                g2d.fillRect(0, (yIndex-yOffset)*scale, (xIndex-xOffset)*scale, scale-1);
            }
            case RIGHT -> {
                g2d.fillRect((xIndex+1-xOffset)*scale, (yIndex-yOffset)*scale, Integer.MAX_VALUE, scale-1);
            }
        }
    }

}