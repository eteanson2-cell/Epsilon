package epsilon.controller.gameState.game4.areas;

import epsilon.controller.gameState.game4.entities.Direction;
import epsilon.controller.gameState.game4.entities.blocks.ArrowBlock;
import epsilon.controller.gameState.game4.entities.blocks.DestructableBlock;
import epsilon.controller.gameState.game4.entities.blocks.HurtBlock;
import epsilon.controller.gameState.game4.entities.blocks.MapBlock;
import epsilon.controller.gameState.game4.entities.blocks.ObstacleBlock;
import epsilon.controller.gameState.game4.entities.blocks.OneWayBlock;
import epsilon.controller.gameState.game4.entities.blocks.RechargeBlock;
import epsilon.controller.gameState.game4.entities.enemies.Virus1;

public class TutorialArea extends MapArea{

    public TutorialArea() {
        super(18, 46);
        xStartPoint = 5;
        yStartPoint = 3;
    }

    @Override
    public void init() {
        for (int x = 0; x < 100; x++) {
            setBlock(new ObstacleBlock(), 0, x);
            setBlock(new ObstacleBlock(), 99, x);
        }
        for (int y = 1; y < 99; y++) {
            setBlock(new ObstacleBlock(), y, 0);
            setBlock(new ObstacleBlock(), y, 99);
        }
        for (int x = 1; x < 20; x++) {
            setBlock(new ObstacleBlock(), 6, x);
        }
        setBlock(new ArrowBlock(Direction.RIGHT), 3, 6);
        setBlock(new ArrowBlock(Direction.LEFT), 3, 4);
        setBlock(new ArrowBlock(Direction.UP), 2, 5);
        setBlock(new ArrowBlock(Direction.DOWN), 4, 5);
        for (int x = 20; x < 25; x++) {
            setBlock(new ArrowBlock(Direction.DOWN), 6, x);
        }
        for (int y = 1; y < 10; y++) {
            setBlock(new ObstacleBlock(), y, 25);
        }
        for (int x = 25; x > 0; x--) {
            MapBlock block;
            if(x > 3){
                block = new ObstacleBlock();
            }
            else{
                block = new ArrowBlock(Direction.DOWN);
            }
            setBlock(block, 10, x);
        }
        for (int y = 11; y < 16; y++) {
            setBlock(new ArrowBlock(Direction.RIGHT), y, 4);
        }
        setBlock(new HurtBlock(), 13, 4);
        for (int y = 11; y < 16; y++) {
            setBlock(new ArrowBlock(Direction.RIGHT), y, 8);
        }
        setBlock(new HurtBlock(), 11, 8);
        setBlock(new HurtBlock(), 12, 8);
        for (int y = 11; y < 16; y++) {
            setBlock(new ArrowBlock(Direction.RIGHT), y, 12);
        }
        for (int y = 13; y <= 15; y++) {
            setBlock(new HurtBlock(), y, 12);
        }
        for (int x = 1; x < 17; x++) {
            setBlock(new ObstacleBlock(), 16, x);
        }
        setBlock(new ObstacleBlock(), 15, 16);
        setBlock(new ObstacleBlock(), 14, 16);
        setBlock(new ObstacleBlock(), 14, 17);
        setBlock(new ObstacleBlock(), 14, 18);
        setBlock(new ObstacleBlock(), 12, 18);
        setBlock(new ObstacleBlock(), 11, 18);
        for (int x = 19; x < 25; x++) {
            setBlock(new HurtBlock(), 12, x);
            setBlock(new DestructableBlock(), 13, x);
            setBlock(new HurtBlock(), 14, x);
        }
        for (int y = 11; y < 15; y++) {
            setBlock(new OneWayBlock(Direction.RIGHT), y, 25);
        }
        
        setEnemy(new Virus1(20, 29, 10, 1, 0, 3, 5));
        setEnemy(new Virus1(20, 27, 6, -1, 0, 3, 5));
        for (int y = 6; y < 16; y++) {
            setBlock(new ObstacleBlock(), y, 31);
        }
        for (int x = 25; x < 31; x++) {
            setBlock(new ObstacleBlock(), 15, x);
        }
        setBlock(new RechargeBlock(), 3, 33);
        setBlock(new ArrowBlock(Direction.LEFT), 3, 34);
        setBlock(new ArrowBlock(Direction.RIGHT), 3, 32);
        setBlock(new ArrowBlock(Direction.DOWN), 2, 33);
        setBlock(new ArrowBlock(Direction.UP), 4, 33);
        for (int x = 32; x <= 40; x++) {
            setBlock(new ObstacleBlock(), 6, x);
            if(x > 35){
                int fixer = 1;
                if(x%2 == 1){
                    fixer = -1;
                }
                setEnemy(new Virus1(3, x, 3+fixer, 0, fixer, 3, 5));
            }
        }
        setBlock(new ObstacleBlock(), 6, 41);
        for (int y = 1; y < 6; y++) {
            setBlock(new ArrowBlock(Direction.RIGHT), y, 41);
            if(y > 1 && y < 5){
                setBlock(new ArrowBlock(Direction.RIGHT), y, 42);
                if(y%2 == 0){
                    setBlock(new ObstacleBlock(), y, 43);
                }
            }
            else{
                setBlock(new ObstacleBlock(), y, 42);
            }
        }
        setBlock(new ObstacleBlock(), 3, 44);
        setBlock(getAreaEntrance(1, 5, 3), 3, 43);
    }
}