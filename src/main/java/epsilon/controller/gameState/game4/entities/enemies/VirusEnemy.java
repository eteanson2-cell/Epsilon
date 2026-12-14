package epsilon.controller.gameState.game4.entities.enemies;

import java.awt.Graphics2D;

import epsilon.controller.gameState.game4.entities.Blast;

public abstract class VirusEnemy{
    int hitpoints;
    int xIndex;
    int yIndex;
    int xSpeed;
    int ySpeed;
    int damage;
    OnDeath onDeath;
    public VirusEnemy(int hitpoints, int initX, int initY, int xSpeed, int ySpeed, int damage){
        this.hitpoints = hitpoints;
        xIndex = initX;
        yIndex = initY;
        this.xSpeed = xSpeed;
        this.ySpeed = ySpeed;
        this.damage = damage;
    }
    public int getHitPoints(){
        return hitpoints;
    }
    public int getXIndex(){
        return xIndex;
    }
    public int getYIndex(){
        return yIndex;
    }
    public int getDamage(){
        return damage;
    }
    public void setOnDeath(OnDeath onDeath){
        this.onDeath = onDeath;
    }
    public void exectureDeathEvent(){
        if(onDeath != null){
            onDeath.deathEvent();
        }
    }
    public abstract void hitByBlast(Blast hitblast);
    public abstract void update();
    public abstract void draw(Graphics2D g2d, int xOffset, int yOffset, int scale);
}