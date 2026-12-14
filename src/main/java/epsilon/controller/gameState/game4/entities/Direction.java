package epsilon.controller.gameState.game4.entities;

import static epsilon.utils.FunctionUtils.degreeCosine;
import static epsilon.utils.FunctionUtils.degreeSine;

public enum Direction{
    UP (270), 
    DOWN (90), 
    LEFT (180), 
    RIGHT (0);
    private final int angle;
    private Direction(int angle){
        this.angle = angle;
    }
    public int getAngle(){
        return angle;
    }
    public int getXVector(){
        return (int)degreeCosine(angle);
    }
    public int getYVector(){
        return (int)degreeSine(angle);
    }
    public static boolean areOposite(Direction dir1, Direction dir2){
        return (dir1 == UP && dir2 == DOWN) || (dir1 == DOWN && dir2 == UP) ||
            (dir1 == RIGHT && dir2 == LEFT) || (dir1 == LEFT && dir2 == RIGHT);
    }
}