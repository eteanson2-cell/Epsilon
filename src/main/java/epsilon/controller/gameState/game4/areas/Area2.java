package epsilon.controller.gameState.game4.areas;

import epsilon.controller.gameState.game4.entities.Direction;
import epsilon.controller.gameState.game4.entities.blocks.ArrowBlock;
import epsilon.controller.gameState.game4.entities.blocks.ObstacleBlock;
import epsilon.controller.gameState.game4.entities.blocks.OneWayBlock;
import epsilon.controller.gameState.game4.entities.blocks.RechargeBlock;
import epsilon.controller.gameState.game4.entities.blocks.WaveBlastBlock;
import epsilon.controller.gameState.game4.entities.enemies.Virus3;

public class Area2 extends MapArea{

    public Area2() {
        super(100, 100);
        xStartPoint = 4;
        yStartPoint = 5;
    }

    @Override
    public void init() {
        setBlock(new ArrowBlock(Direction.UP), 7, 4);
        createHorizontalLine(6, 3, 5, new OneWayBlock(Direction.UP));
        setBlock(new ObstacleBlock(), 8, 4);
        setBlock(new ObstacleBlock(), 7, 3);
        setBlock(new ObstacleBlock(), 7, 5);
        setBlock(new RechargeBlock(), 2, 3);
        createVerticalLine(2, 1, 6, new ObstacleBlock());
        createHorizontalLine(1, 3, 15, new ObstacleBlock());
        createHorizontalLine(6, 6, 15, new ObstacleBlock());
        createHorizontalLine(5, 15,34, new ObstacleBlock());
        createHorizontalLine(3, 15,36, new ObstacleBlock());
        createHorizontalLine(2, 36, 60, new ObstacleBlock());

        setBlock(new WaveBlastBlock(), 4, 38);

        createVerticalLine(36, 4, 12, new ObstacleBlock());
        createVerticalLine(34, 6, 14, new ObstacleBlock());
        createHorizontalLine(12, 37, 50, new ObstacleBlock());
        createHorizontalLine(14, 35, 52, new ObstacleBlock());
        createVerticalLine(50, 5, 11, new ObstacleBlock());
        createVerticalLine(52, 5, 13, new ObstacleBlock());
        setBlock(new ObstacleBlock(), 2, 15);
        setEnemy(new Virus3(50, 10, 4, 50, Direction.RIGHT));
        setEnemy(new Virus3(20, 40, 8, 100, Direction.UP));
        setBlock(new ObstacleBlock(), 9, 39);
        setBlock(new ObstacleBlock(), 9, 40);
        setBlock(new ObstacleBlock(), 9, 41);
        setBlock(new ObstacleBlock(), 8, 39);
        setBlock(new ObstacleBlock(), 8, 41);
        setBlock(new ObstacleBlock(), 7, 39);
        setBlock(new ObstacleBlock(), 7, 40);
        setBlock(new ObstacleBlock(), 7, 41);
        setBlock(new OneWayBlock(Direction.LEFT), 10, 40);
        setBlock(new OneWayBlock(Direction.LEFT), 11, 40);

        for (int x = 53; x <= 60; x++) {
            setEnemy(new Virus3(100, x, 5, 50, Direction.UP));
            setBlock(new ObstacleBlock(), 4, x);
        }
        setBlock(new ObstacleBlock(), 4, 52);

        setBlock(new ObstacleBlock(), 4, 61);
        setBlock(getAreaEntrance(1, 4, 5), 3, 61);
        setBlock(new ObstacleBlock(), 2, 61);
        setBlock(new ObstacleBlock(), 4, 62);
        setBlock(new ObstacleBlock(), 3, 62);
        setBlock(new ObstacleBlock(), 2, 62);
    }

}