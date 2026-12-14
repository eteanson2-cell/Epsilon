package epsilon.controller.gameState.game4.entities;

import java.awt.Color;

public enum BlastType{
    BASIC(255,255,0,10),
    LONG(255,255,0,20),
    WAVE(255,0,128,20),
    EXPLOSIVE(255,128,0,20);
    private final int red;
    private final int green;
    private final int blue; 
    private final int range;
    private BlastType(int red, int green, int blue, int range){
        this.red = red;
        this.green = green;
        this.blue = blue;
        this.range = range;
    }
    public Color getColor(){
        return new Color(red, green, blue);
    }
    public int getRange(){
        return range;
    }
}