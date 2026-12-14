package epsilon.controller.gameState.game4.entities.enemies;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import epsilon.controller.gameState.game4.entities.Blast;
import epsilon.model.entities.figures.Image;

public class Virus1 extends VirusEnemy{
    int attackWait;
    int prepAttack;
    int moveWait;
    int movementSpeed;
    int reverseWait;
    int reverseSpeed;
    Image spriteA;
    Image spriteB;
    int animCounter;
    public Virus1(int hitpoints, int initX, int initY, int xSpeed, int ySpeed, int reverseSpeed, int damage){
        super(hitpoints, initX, initY, xSpeed, ySpeed, damage);
        moveWait = 0;
        movementSpeed = 30;
        reverseWait = 0;
        this.reverseSpeed = reverseSpeed;
        spriteA = new Image(0, 0, "RAMVirusFiles/virus1SpriteA.png");
        spriteA.createNewImage();
        spriteB = new Image(0, 0, "RAMVirusFiles/virus1SpriteB.png");
        spriteB.createNewImage();
        animCounter = 0;
    }
    @Override
    public void hitByBlast(Blast hitblast){
        hitpoints -= hitblast.getDamage();
    }
    @Override
    public void update(){
        if(moveWait < movementSpeed){
            moveWait++;
        }
        else{
            xIndex += xSpeed;
            yIndex += ySpeed;
            moveWait = 0;
        }
        if(reverseWait < reverseSpeed){
            reverseWait++;
        }
        else{
            xSpeed = -xSpeed;
            ySpeed = -ySpeed;
            reverseWait = 0;
        }
        animCounter++;
        if(animCounter > 10){
            animCounter = 0;
        }

    }
    @Override
    public void draw(Graphics2D g2d, int xOffset, int yOffset, int scale){
        BufferedImage tempSprite;
        if(animCounter < 5){
            tempSprite = spriteA.getBufferedImage(false);
        }
        else{
            tempSprite = spriteB.getBufferedImage(false);
        }
        g2d.drawImage(tempSprite,null,(xIndex-xOffset)*scale, (yIndex-yOffset)*scale);
    }
}

