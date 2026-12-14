package epsilon.controller.gameState.game4.entities.enemies;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import epsilon.controller.gameState.game4.entities.Blast;
import epsilon.model.entities.figures.Image;
import static epsilon.utils.FunctionUtils.randomNumber;

public class Virus2 extends VirusEnemy{
    int warpCounter;
    int warpTime;
    int[] xJumpCoords;
    int[] yJumpCoords;
    int alphaBlink;
    int currentIndex;
    int animCounter;
    Image spriteA;
    Image spriteB;
    public Virus2(int hitpoints, int initX, int initY, int damage, int warpTime,
                  int[] xJumpCoords, int[] yJumpCoords) {
        super(hitpoints, initX, initY, 0, 0, damage);
        if(xJumpCoords.length != yJumpCoords.length){
            System.exit(1);
        }
        warpCounter = 0;
        this.xJumpCoords = xJumpCoords;
        this.yJumpCoords = yJumpCoords;
        spriteA = new Image(0, 0, "RAMVirusFiles/virus2SpriteA.png");
        spriteA.createNewImage();
        spriteB = new Image(0, 0, "RAMVirusFiles/virus2SpriteB.png");
        spriteB.createNewImage();
        animCounter = 0;
        currentIndex = -1;
        this.warpTime = warpTime;
    }
    public void warpTo(){
        int jumpIndex;
        do { 
            jumpIndex = randomNumber(0,xJumpCoords.length);
        } while (jumpIndex == currentIndex);
        currentIndex = jumpIndex;
        xIndex = xJumpCoords[jumpIndex];
        yIndex = yJumpCoords[jumpIndex];
        warpCounter = 0;
    }

    @Override
    public void hitByBlast(Blast hitblast) {
        hitpoints -= hitblast.getDamage();
        warpCounter = warpTime-2;
    }

    @Override
    public void update() {
        if(warpCounter < warpTime){
            warpCounter++;
        }
        else{
            warpTo();
        }
        animCounter++;
        if(animCounter > 10){
            animCounter = 0;
        }
    }

    @Override
    public void draw(Graphics2D g2d, int xOffset, int yOffset, int scale) {
        if(warpCounter == warpTime-1){
            g2d.setColor(new Color(255,0,0,128));
            g2d.fillRect((xIndex-xOffset)*scale, 0, scale-1, 700);
        }
        else{
            BufferedImage tempSprite;
            if(5 >= animCounter){
                tempSprite = spriteA.getBufferedImage(false);
            }
            else{
                tempSprite = spriteB.getBufferedImage(false);
            }
            g2d.drawImage(tempSprite,null,(xIndex-xOffset)*scale, (yIndex-yOffset)*scale);
        }
    }

}