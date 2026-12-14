package epsilon.controller.gameState.game4.entities;

import java.awt.Color;
import java.awt.Graphics2D;

import epsilon.model.entities.audio.AudioTrack;
import epsilon.model.entities.figures.Image;
import epsilon.model.entities.figures.ParticleSpawn;
import epsilon.model.entities.figures.Point;
import epsilon.model.entities.figures.Rectangle;
import static epsilon.utils.FunctionUtils.displaySFX;

public class Player{
    int HPMax;
    double hitPoints;
    int xIndex;
    int yIndex;
    int prevX;
    int prevY;
    int speed;
    boolean updateMove;
    int invFrames;
    boolean isHurt;
    int blinking;
    Direction direction;
    int blastDamage;
    BlastType currentBlastType;
    //skills
    boolean chargeBlast;
    int chargeMeter;
    boolean coreDefense;
    //visual effects
    ParticleSpawn chargingParticles;
    Image[] spriteSet;
    //sound effects
    AudioTrack shootLaser;
    AudioTrack damageBeep;
    AudioTrack chargeSFX;
    public Player(int xIndex, int yIndex){
        this.xIndex = xIndex;
        this.yIndex = yIndex;
        init();
    }
    public void init(){
        direction = Direction.UP;
        speed = 0;
        HPMax = 100;
        hitPoints = 100;
        invFrames = 0;
        isHurt = false;
        blinking = 0;
        blastDamage = 20;
        updateMove = false;
        currentBlastType = BlastType.BASIC;
        //setup skills
        chargeBlast = false;
        chargeMeter = 0;
        coreDefense = false;
        //visual effects
        Rectangle whiteSquare = new Rectangle(0, 0, 10, 10);
        whiteSquare.setInsideColor(Color.WHITE);
        chargingParticles = new ParticleSpawn(
            new Point(0,359), 0, 0, new Point(xIndex,yIndex), 50, whiteSquare, 5, 5
        );
        spriteSet = new Image[5];
        for (int i = 0; i < 5; i++) {
            spriteSet[i] = new Image(0, 0, "RAMVirusFiles/playerSprite" + i + ".png");
            spriteSet[i].createNewImage();
        }
        //sound effects
        shootLaser = new AudioTrack("RAMVirusFiles/laserShoot.wav");
        shootLaser.readFile();
        damageBeep = new AudioTrack("RAMVirusFiles/damage.wav");
        damageBeep.readFile();
        damageBeep.invertAudio();
        chargeSFX = new AudioTrack("RAMVirusFiles/charge.wav");
        chargeSFX.readFile();
        
        
    }
    public Direction getDirection(){
        return direction;
    }
    public int getXIndex(){
        return xIndex;
    }
    public int getYIndex(){
        return yIndex;
    }
    public int getMAXHP(){
        return HPMax;
    }
    public double getHP(){
        return hitPoints;
    }
    public int getInvFrames(){
        return invFrames;
    }
    public boolean isHurt(){
        return isHurt;
    }
    public void increaseHP(){
        HPMax += 100;
        hitPoints = HPMax;
    }
    public void increaseBlastDamage(){
        blastDamage += 10;
    }
    public void changeHP(double increasePoints){
        if(increasePoints < 0){
            displaySFX(damageBeep);
            damageBeep.setLoop(0, damageBeep.getLength()-1);
            if(coreDefense){
                increasePoints /= 2;
            }
        } 
        
        hitPoints += increasePoints;
        if(hitPoints > HPMax){
            hitPoints = HPMax;
        }
    }
    public void setPosition(int xIndex, int yIndex){
        this.xIndex = xIndex;
        this.yIndex = yIndex;
    }
    public void setSpeed(int speed){
        this.speed = speed;
    }
    public void setDirection(Direction direction){
        this.direction = direction;
    }
    public void setInvFrames(int invFrames){
        this.invFrames = invFrames;
        isHurt = true;
    }
    public void undoMove(){
        xIndex = prevX;
        yIndex = prevY;
    }
    public void setBlastType(BlastType blastType){
        currentBlastType = blastType;
    }
    public Blast[] shootBlast(){
        Blast[] plasmaBlasts = new Blast[3];
        plasmaBlasts[0] = new Blast(currentBlastType, xIndex, yIndex, direction, blastDamage+(int)chargeMeter);
        chargeMeter = 0;
        chargingParticles.clearParticles();
        displaySFX(shootLaser);
        if(chargeSFX.isRunning()){
            chargeSFX.stopTrack();
        }
        return plasmaBlasts;
    }
    public void turnOnChargeBlast(){
        chargeBlast = true;
    }
    public void turnOnDefenseCore(){
        coreDefense = true;
    }
    public void chargeBlast(){
        if (chargeBlast) {
            if(chargeSFX.isRunning() == false){
                displaySFX(chargeSFX);
                chargeSFX.setLoop(100, chargeSFX.getLength()-1);
            }
            chargeMeter++;
            if(chargeMeter > 30){
                chargeMeter = 30;
            }
        }
    }
    public void stopDamageBeep(){
        damageBeep.stopTrack();
    }
    public void update(){
        prevX = xIndex;
        prevY = yIndex;
        if(invFrames > 0){
            invFrames--;
            if(invFrames == 0){
                damageBeep.stopTrack();
                isHurt = false;
            }
        }
        if(updateMove){
            if(speed > 0){
                switch (direction) {
                    case UP -> {
                        yIndex -= speed;
                    }
                    case DOWN -> {
                        yIndex += speed;
                    }
                    case LEFT -> {
                        xIndex -= speed;
                    }
                    case RIGHT -> {
                        xIndex += speed;
                    }
                }
            }
            updateMove = false;
        }
        else{
            updateMove = true;
        }
        if(chargeMeter > 0){
            chargingParticles.update();
        }
    }
    public void draw(Graphics2D g2d, int xOffset, int yOffset, int scale){
        //chargingParticles.move((xIndex-xOffset)*scale, (yIndex-yOffset)*scale);
        chargingParticles.origin = new Point((xIndex-xOffset)*scale + 20, (yIndex-yOffset)*scale + 20);
        chargingParticles.draw(g2d);
        if(isHurt){
            switch (blinking) {
                case 0 -> blinking = 1;
                case 1 -> {
                    g2d.setColor(Color.WHITE);
                    g2d.fillRect((xIndex-xOffset)*scale, (yIndex-yOffset)*scale, scale, scale);
                    blinking = -1;
                }
                case -1 -> {
                    g2d.setColor(Color.CYAN);
                    blinking = 1;
                }
            }
        }
        else{
            blinking = 0;
            Image sprite;
            if(speed > 0){
                sprite = spriteSet[direction.getAngle()/90];
                //System.out.println(direction.getAngle()/90);
            }
            else{
                sprite = spriteSet[4];
            }
            g2d.drawImage(
                sprite.getBufferedImage(false), null, (xIndex-xOffset)*scale, (yIndex-yOffset)*scale
            );
            
        }
    }
}
