package epsilon.controller.gameState.game4.entities;

import java.awt.Color;
import java.awt.Graphics2D;

public class Blast{
    int xIndex;
    int yIndex;
    int damage;
    Direction direction;
    int maxDistance;
    int currentDistance;
    BlastType blastType;
    public Blast(BlastType blastType, int xStart, int yStart, Direction direction, int damage){
        xIndex = xStart;
        yIndex = yStart;
        this.maxDistance = blastType.getRange();
        this.direction = direction;
        this.damage = damage;
        this.blastType = blastType;
        init();
    }
    public void init(){
        currentDistance = 0;
    }
    public BlastType getBlastType(){
        return blastType;
    }
    public int getXIndex(){
        return xIndex;
    }
    public int getYIndex(){
        return yIndex;
    }
    public int getCurrentDistance(){
        return currentDistance;
    }
    public int getMaxDistance(){
        return maxDistance;
    }
    public int getDamage(){
        return damage;
    }
    public Direction getDirection(){
        return direction;
    }
    public boolean isActive(){
        return currentDistance < maxDistance;
    }
    public boolean isWeak(){
        return blastType == BlastType.BASIC || blastType == BlastType.LONG;
    }
    public void update(){
        if(currentDistance <= maxDistance){
            switch (direction) {
                case UP -> {
                    yIndex--;
                }
                case DOWN -> {
                    yIndex++;
                }
                case LEFT -> {
                    xIndex--;
                }
                case RIGHT -> {
                    xIndex++;
                }
            }
            currentDistance++;
            
        }
        
    }
    public void draw(Graphics2D g2d, int xOffset, int yOffset, int scale){
        int alpha = 255;
        if(currentDistance == maxDistance-1){
            alpha = 170;
        }
        else if(currentDistance == maxDistance){
            alpha = 85;
        }
        Color blastColor = blastType.getColor();
        g2d.setColor(new Color(blastColor.getRed(), blastColor.getGreen(), blastColor.getBlue(), alpha)); 
        g2d.fillOval(((xIndex-xOffset)*scale), ((yIndex-yOffset)*scale), scale, scale);
    }
}