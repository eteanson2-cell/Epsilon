package epsilon.controller.gameState.game4.areas;

import epsilon.controller.gameState.game4.entities.Direction;
import epsilon.controller.gameState.game4.entities.blocks.ArrowBlock;
import epsilon.controller.gameState.game4.entities.blocks.AttackBlock;
import epsilon.controller.gameState.game4.entities.blocks.DestructableBlock;
import epsilon.controller.gameState.game4.entities.blocks.EnergyPickUpBlock;
import epsilon.controller.gameState.game4.entities.blocks.ObstacleBlock;
import epsilon.controller.gameState.game4.entities.blocks.OneWayBlock;
import epsilon.controller.gameState.game4.entities.blocks.RechargeBlock;

public class MainArea extends MapArea{

    public MainArea() {
        super(100, 100);
        xStartPoint = 3;
        yStartPoint = 3;
    }

    @Override
    public void init() {
        setBlock(new ObstacleBlock(), 3, 0);
        setBlock(new ObstacleBlock(), 2, 1);
        setBlock(new ArrowBlock(Direction.RIGHT), 3, 1);
        setBlock(new ObstacleBlock(), 4, 1);
        setBlock(new ObstacleBlock(), 1, 2);
        for (int y = 2; y < 5; y++) {
            setBlock(new OneWayBlock(Direction.RIGHT), y, 2);
        }
        setBlock(new ObstacleBlock(), 5, 2);
        for (int x = 3; x < 20; x++) {
            setBlock(new ObstacleBlock(), 0, x);
        }
        setBlock(new RechargeBlock(), 1, 6);
        for (int y = 1; y <= 24; y++) {
            setBlock(new ObstacleBlock(), y, 7);
            if(y > 5){
                setBlock(new ObstacleBlock(), y, 2);
            }
        }
        for (int x = 3; x < 7; x++) {
            int[] y = {10,15,16,21,22,23,24};
            for (int i = 0; i < y.length; i++) {
                if(y[i] == 24){
                    setBlock(new DestructableBlock(), y[i], x);
                }
                else{
                    setBlock(new AttackBlock(120, 120), y[i], x);
                }
            }
        }
        for (int y = 25; y < 100; y++) {
            setBlock(new ObstacleBlock(), y, 2);
            setBlock(new ObstacleBlock(), y, 99);
        }
        for (int x = 3; x < 99; x++) {
            for (int y = 30; y < 99; y++) {
                setBlock(new AttackBlock(90, 90), y, x);
            }
        }
        createVerticalArrowLine(7, 25, 29, Direction.RIGHT);

        setBlock(new ArrowBlock(Direction.DOWN), 0, 10);
        setBlock(new ObstacleBlock(), 1, 8);
        createHorizontalLine(1, 9, 11, new OneWayBlock(Direction.DOWN));
        createVerticalLine(12, 2, 5, new ObstacleBlock());
        createVerticalLine(8, 2, 5, new ObstacleBlock());
        createHorizontalLine(5, 9, 11, new OneWayBlock(Direction.DOWN));

        //area1 pickup
        setBlock(new EnergyPickUpBlock(), 3, 10);

        setBlock(new ObstacleBlock(), 1, 12);
        createVerticalArrowLine(16, 1, 2, Direction.UP);
        createHorizontalLine(1, 13, 15, new ObstacleBlock());
        createVerticalLine(17, 1, 3, new ObstacleBlock());
        createHorizontalLine(3, 14, 16, new ObstacleBlock());
        setBlock(getAreaEntrance(2, 10, 2), 0, 16);


        setBlock(getAreaEntrance(3, 10, 2), 0, 18);

        //limitación para entregable
        createVerticalLine(20, 0, 99, new ObstacleBlock());
    }
    
}