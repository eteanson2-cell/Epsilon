package epsilon.controller.gameState.game4.areas;

import epsilon.controller.gameState.game4.entities.blocks.ObstacleBlock;

public class VictoryArea extends MapArea{

    public VictoryArea() {
        super(15, 40);
    }

    @Override
    public void init() {
        //G
        setBlock(new ObstacleBlock(), 1, 3);
        setBlock(new ObstacleBlock(), 1, 4);
        setBlock(new ObstacleBlock(), 1, 5);
        setBlock(new ObstacleBlock(), 1, 6);
        setBlock(new ObstacleBlock(), 2, 3);
        setBlock(new ObstacleBlock(), 3, 3);
        setBlock(new ObstacleBlock(), 4, 3);
        setBlock(new ObstacleBlock(), 5, 3);
        setBlock(new ObstacleBlock(), 5, 4);
        setBlock(new ObstacleBlock(), 5, 5);
        setBlock(new ObstacleBlock(), 5, 6);
        setBlock(new ObstacleBlock(), 4, 6);
        setBlock(new ObstacleBlock(), 3, 6);
        setBlock(new ObstacleBlock(), 3, 5);
        //A
        createVerticalLine(8, 2, 5, new ObstacleBlock());
        setBlock(new ObstacleBlock(), 1, 9);
        setBlock(new ObstacleBlock(), 3, 9);
        setBlock(new ObstacleBlock(), 1, 10);
        setBlock(new ObstacleBlock(), 3, 10);
        createVerticalLine(11, 2, 5, new ObstacleBlock());
        //N
        createVerticalLine(13, 1, 5, new ObstacleBlock());
        setBlock(new ObstacleBlock(), 2, 14);
        setBlock(new ObstacleBlock(), 2, 15);
        createVerticalLine(16, 2, 5, new ObstacleBlock());
        //A
        createVerticalLine(18, 2, 5, new ObstacleBlock());
        setBlock(new ObstacleBlock(), 1, 19);
        setBlock(new ObstacleBlock(), 3, 19);
        setBlock(new ObstacleBlock(), 1, 20);
        setBlock(new ObstacleBlock(), 3, 20);
        createVerticalLine(21, 2, 5, new ObstacleBlock());
        //S
        setBlock(new ObstacleBlock(), 1, 23);
        setBlock(new ObstacleBlock(), 1, 24);
        setBlock(new ObstacleBlock(), 1, 25);
        setBlock(new ObstacleBlock(), 2, 23);
        setBlock(new ObstacleBlock(), 3, 23);
        setBlock(new ObstacleBlock(), 5, 23);
        setBlock(new ObstacleBlock(), 5, 24);
        setBlock(new ObstacleBlock(), 5, 25);
        setBlock(new ObstacleBlock(), 4, 25);
        setBlock(new ObstacleBlock(), 3, 25);
        setBlock(new ObstacleBlock(), 3, 24);
        //T
        createHorizontalLine(1, 27, 29, new ObstacleBlock());
        createVerticalLine(28, 2, 5, new ObstacleBlock());
        //E
        setBlock(new ObstacleBlock(), 1, 31);
        setBlock(new ObstacleBlock(), 1, 32);
        setBlock(new ObstacleBlock(), 1, 33);
        setBlock(new ObstacleBlock(), 2, 31);
        setBlock(new ObstacleBlock(), 3, 31);
        setBlock(new ObstacleBlock(), 5, 31);
        setBlock(new ObstacleBlock(), 5, 32);
        setBlock(new ObstacleBlock(), 5, 33);
        setBlock(new ObstacleBlock(), 4, 31);
        setBlock(new ObstacleBlock(), 3, 33);
        setBlock(new ObstacleBlock(), 3, 32);
    }

}