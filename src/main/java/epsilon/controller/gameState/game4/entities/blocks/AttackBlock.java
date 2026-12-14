package epsilon.controller.gameState.game4.entities.blocks;

import java.awt.Color;
import java.awt.Graphics2D;

import epsilon.controller.gameState.game4.entities.Player;

public class AttackBlock implements MapBlock{
    int warningCounter;
    int startWarning;
    int attackCounter;
    int startAttack;
    int attackCease;
    int blinkAlpha;
    int fixer;
    boolean isOn;
    public AttackBlock(int startWarning, int startAttack){
        warningCounter = 0;
        attackCounter = 0;
        this.startWarning = startWarning;
        this.startAttack = startAttack;
        attackCease = 0;
        blinkAlpha = 0;
        fixer = 20;
        isOn = true;
    }
    public boolean isAttacking(){
        return attackCease > 0;
    }
    @Override
    public int affectPlayer(Player player) {
        if(attackCease > 0 && player.isHurt() == false){
            player.changeHP(-50);
            player.setInvFrames(30);
        }
        return -1;
    }

    @Override
    public void update() {
        if(isOn == false){
            return;
        }
        if(warningCounter < startWarning){
            warningCounter++;
        }
        else{
            if(attackCounter < startAttack){
                attackCounter++;
                if(blinkAlpha == 0){
                    fixer = 15;
                }
                else if (blinkAlpha == 240){
                    fixer = -fixer;
                }
                blinkAlpha += fixer;
            }
            else{
                if(attackCease < 60){
                    attackCease++;
                }
                else{
                    attackCease = 0;
                    warningCounter = 0;
                    attackCounter = 0;
                    blinkAlpha = 0;
                }
            }
        }
    }
    public void turnOff(){
        isOn = false;
        attackCease = 0;
        warningCounter = 0;
        attackCounter = 0;
        blinkAlpha = 0;
    }

    @Override
    public void draw(Graphics2D g2d, int xOffset, int yOffset, int scale) {
        if(isOn){
            if(attackCease > 0){
                g2d.setColor(Color.RED);
                g2d.fillRect(xOffset, yOffset, scale-1, scale-1);
                g2d.setColor(Color.PINK);
                g2d.fillRect(xOffset+2, yOffset+2, scale-5, scale-5);
                g2d.setColor(Color.WHITE);
                g2d.fillRect(xOffset+4, yOffset+4, scale-9, scale-9);
            }
            else if(attackCounter > 0){
                g2d.setColor(new Color(255, 0, 0, blinkAlpha));
                g2d.fillRect(xOffset, yOffset, scale-1, scale-1);
            }
            g2d.setColor(Color.RED);
            g2d.drawRect(xOffset, yOffset, scale-1, scale-1);
        }
    }

}