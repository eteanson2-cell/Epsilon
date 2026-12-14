package epsilon.controller.gameState.game4.areas;

import java.awt.Graphics2D;

import epsilon.controller.gameState.game4.entities.Direction;
import epsilon.controller.gameState.game4.entities.Player;
import epsilon.controller.gameState.game4.entities.blocks.ArrowBlock;
import epsilon.controller.gameState.game4.entities.blocks.MapBlock;
import epsilon.controller.gameState.game4.entities.blocks.RechargeBlock;
import epsilon.controller.gameState.game4.entities.blocks.WarpBlock;
import epsilon.controller.gameState.game4.entities.enemies.VirusEnemy;
import epsilon.model.dataStructure.linearStructure.dynamic.LinkedList;
import epsilon.model.dataStructure.nonLinearStructure.Array2D;
import static epsilon.utils.FunctionUtils.getMin;

public abstract class MapArea{
    Array2D mapzone;
    int xStartPoint;
    int yStartPoint;
    LinkedList enemies;
    boolean areaComplete;
    public MapArea(int height, int width){
        mapzone = new Array2D(height, width);
        enemies = new LinkedList();
        areaComplete = false;
        init();
    }
    public abstract void init();
    public void update(){
        mapzone.iterateRows((Object nodeObject) -> {
            if(nodeObject instanceof MapBlock cellBlock){
                cellBlock.update();
            }
            return true;
        });
    }
    public LinkedList getEnemies(){
        return enemies;
    }
    public MapBlock getBlock(int row, int column){
        return (MapBlock)mapzone.getObject(row, column);
    }
    public int getXStartPoint(){
        return xStartPoint;
    }
    public int getYStartPoint(){
        return yStartPoint;
    }
    public int getHeight(){
        return mapzone.getHeight();
    }
    public int getWidth(){
        return mapzone.getWidth();
    }
    public boolean hasBeenCompleted(){
        return areaComplete;
    }
    public void draw(Graphics2D g2d, int xInit, int yInit, int width, int height, int scale){
        int yOffset = 0;
        for (int row = yInit; row < getMin(yInit+height, mapzone.getHeight()-1); row++) {
            int xOffset = 0;
            for (int column = xInit; column < getMin(xInit+width,mapzone.getWidth()-1); column++) {
                Object nodeObject = mapzone.getObject(row, column);
                if(nodeObject instanceof MapBlock cellBlock){
                    cellBlock.draw(g2d, xOffset, yOffset, scale);
                }
                xOffset += scale;
            }
            yOffset += scale;
        }
    }
    public boolean setBlock(MapBlock block, int y, int x){
        return mapzone.modify(block, y, x);
    }
    public void setRechargeBlock(int y, int x){
        mapzone.modify(new RechargeBlock(), y, x);
    }
    public void targetBlock(int y, int x){
        mapzone.modify(new ArrowBlock(Direction.RIGHT), y, x-1);
        mapzone.modify(new ArrowBlock(Direction.LEFT), y, x+1);
        mapzone.modify(new ArrowBlock(Direction.UP), y+1, x);
        mapzone.modify(new ArrowBlock(Direction.DOWN), y-1, x);
    }
    public void createVerticalLine(int x, int y1, int y2, MapBlock block){
        for (int i = y1; i <= y2; i++) {
            setBlock(block, i, x);
        }
    }
    public void createHorizontalLine(int y, int x1, int x2, MapBlock block){
        for (int i = x1; i <= x2; i++) {
            setBlock(block, y, i);
        }
    }
    public void createVerticalArrowLine(int x, int y1, int y2, Direction arrowDir){
        createVerticalLine(x, y1, y2, new ArrowBlock(arrowDir));
    }
    public void createHorizontalArrowLine(int y, int x1, int x2, Direction arrowDir){
        createHorizontalLine(y, x1, x2, new ArrowBlock(arrowDir));
    }
    public void setEnemy(VirusEnemy virusEnemy){
        enemies.add(virusEnemy);
    }
    public void setStartPosition(int xStartPosition, int yStartPosition){
        this.xStartPoint = xStartPosition;
        this.yStartPoint = yStartPosition;
    }
    public MapBlock getAreaEntrance(int areaIndex, int newXStart, int newYStart){
        MapBlock warp = new WarpBlock(){
            @Override
            public int affectPlayer(Player player) {
                xStartPoint = newXStart;
                yStartPoint = newYStart;
                areaComplete = true;
                return areaIndex;
            }
        };
        return warp;
    }
}