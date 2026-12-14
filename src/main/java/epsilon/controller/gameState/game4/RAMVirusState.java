package epsilon.controller.gameState.game4;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.event.KeyEvent;

import epsilon.controller.GameStateManager;
import epsilon.controller.gameState.game4.areas.Area1;
import epsilon.controller.gameState.game4.areas.Area2;
import epsilon.controller.gameState.game4.areas.MainArea;
import epsilon.controller.gameState.game4.areas.MapArea;
import epsilon.controller.gameState.game4.areas.TutorialArea;
import epsilon.controller.gameState.game4.areas.VictoryArea;
import epsilon.controller.gameState.game4.entities.Blast;
import epsilon.controller.gameState.game4.entities.Direction;
import epsilon.controller.gameState.game4.entities.Player;
import epsilon.controller.gameState.game4.entities.blocks.ArrowBlock;
import epsilon.controller.gameState.game4.entities.blocks.AttackBlock;
import epsilon.controller.gameState.game4.entities.blocks.DestructableBlock;
import epsilon.controller.gameState.game4.entities.blocks.MapBlock;
import epsilon.controller.gameState.game4.entities.blocks.OneWayBlock;
import epsilon.controller.gameState.game4.entities.blocks.PickUpBlock;
import epsilon.controller.gameState.game4.entities.blocks.RechargeBlock;
import epsilon.controller.gameState.game4.entities.enemies.Virus3;
import epsilon.controller.gameState.game4.entities.enemies.VirusEnemy;
import epsilon.controller.interfaces.GameState;
import epsilon.model.dataStructure.linearStructure.dynamic.LinkedList;
import epsilon.model.dataStructure.linearStructure.statik.Array;
import epsilon.model.entities.audio.AudioTrack;
import static epsilon.utils.FunctionUtils.displaySFX;


public class RAMVirusState implements GameState{
    @SuppressWarnings("unused")
    private final GameStateManager gsm;
    boolean isInitialized = false;
    Array mapAreas;
    MapArea currentArea;
    int xMapOffset;
    int yMapOffset;
    boolean pause = false;
    Player player;
    LinkedList blasts;
    LinkedList areaEnemies;
    AudioTrack warpSFX;
    public RAMVirusState(GameStateManager gsm){
        this.gsm = gsm;
        warpSFX = new AudioTrack("RAMVirusFiles/warp.wav");
    }
    @Override
    public void init() {
        player = new Player(0, 0);
        //player.turnOnChargeBlast();
        //player.setBlastType(BlastType.EXPLOSIVE);
        blasts = new LinkedList();
        mapAreas = new Array(5);
        mapAreas.add(new TutorialArea());
        mapAreas.add(new MainArea());
        mapAreas.add(new Area1());
        mapAreas.add(new Area2());
        mapAreas.add(new VictoryArea());
        warpSFX.readFile();
        loadFromArea((MapArea)mapAreas.get(0));
        xMapOffset = 0;
        yMapOffset = 0;
        isInitialized = true;
    }
    public void loadFromArea(MapArea newArea){
        currentArea = newArea;
        areaEnemies = newArea.getEnemies();
        player.setPosition(currentArea.getXStartPoint(), currentArea.getYStartPoint());
        xMapOffset = 0;
        yMapOffset = 0;
        displaySFX(warpSFX);
        updateOffset();
    }
    @Override
    public void update() {
        if(isInitialized){
            player.update();
            currentArea.update();
            updateBlasts();
            updateEnemies();
            MapBlock blockPlayer = currentArea.getBlock(
                player.getYIndex(), 
                player.getXIndex()
            );
            if(blockPlayer != null){
                int index = blockPlayer.affectPlayer(player);
                if(index >= 0){
                    loadFromArea((MapArea)mapAreas.get(index));
                    int counter = 0;
                    for (int i = 0; i < 5; i++) {
                        MapArea tempArea = (MapArea)mapAreas.get(i);
                        if (tempArea.hasBeenCompleted()) {
                            counter++;
                        }
                    }
                    if(counter == 4){
                        loadFromArea((MapArea)mapAreas.get(4));
                    }
                }
            }
            if(player.getHP() <= 0){
                player.stopDamageBeep();
                gameover();
            }
        }
    }
    private void updateBlasts(){
        blasts.removeAll(1, (Object obj1, Object obj2) -> {
            Blast currentBlast = (Blast)obj1;
            currentBlast.update();
            Array hitEnemy = new Array(1);
            areaEnemies.iterateList((Object nodeObject) -> {
                if(nodeObject instanceof VirusEnemy ve){
                    if(ve.getXIndex() == currentBlast.getXIndex() && 
                       ve.getYIndex() == currentBlast.getYIndex()){
                        ve.hitByBlast(currentBlast);
                        hitEnemy.add(true);
                    }
                }
                return true;
            });
            if((hitEnemy.isEmpty() == false && currentBlast.isWeak()) || currentBlast.isActive() == false){
                return 0;
            }
            MapBlock hitBlock = currentArea.getBlock(currentBlast.getYIndex(), currentBlast.getXIndex());
            if(hitBlock != null){
                return blastCollision(currentBlast, hitBlock);
            }
            return -1;
        });
    }
    private int blastCollision(Blast currentBlast, MapBlock hitBlock){
        switch (hitBlock) {
            case DestructableBlock desBlock -> {
                if(!desBlock.isDestroyed()){
                    desBlock.destroy();
                    if(currentBlast.isWeak()){
                        return 0;    
                    }
                }                
            }
            case ArrowBlock arrBlock -> {}
            case RechargeBlock rechBlock -> {}
            case PickUpBlock pickBlock -> {}
            case AttackBlock atkBlock -> { 
                if(atkBlock.isAttacking() && currentBlast.isWeak()){
                    return 0;
                }
            }
            case OneWayBlock owblock-> {
                if(Direction.areOposite(owblock.getDirection(), currentBlast.getDirection()) && 
                    currentBlast.isWeak()){
                    return 0;    
                }
            }
            default -> {
                if(currentBlast.isWeak()){
                    return 0;    
                }
            }
        }
        return -1;
    }
    private void updateEnemies(){
        areaEnemies.removeAll(1, (Object obj1, Object obj2) -> {
            VirusEnemy currentEnemy = (VirusEnemy)obj1;
            currentEnemy.update();
            if(player.isHurt() == false && 
               currentEnemy.getXIndex() == player.getXIndex() && 
               currentEnemy.getYIndex() == player.getYIndex()){
                player.changeHP(-currentEnemy.getDamage());
                player.setInvFrames(60);
            }
            if(player.isHurt() == false && currentEnemy instanceof Virus3 v3){
                v3.hitPlayer(player);
            }
            if(currentEnemy.getHitPoints() <= 0){
                currentEnemy.exectureDeathEvent();
                return 0;
            }
            return 1;
        });
    }
    public void gameover(){
        isInitialized = false;
        init();
    }
    @Override
    public void draw(Graphics2D g2d) {
        if(!isInitialized){
            return;
        }
        updateOffset();
        int scale = 35;
        g2d.setColor(Color.BLACK);
        g2d.fillRect(0, 0, 700, 500);
        currentArea.draw(g2d, xMapOffset, yMapOffset, 20, 21, scale);
        blasts.iterateList((Object nodeObject) -> {
            Blast currentBlast = (Blast)nodeObject;
            currentBlast.draw(g2d, xMapOffset, yMapOffset, scale);
            return true;
        });
        areaEnemies.iterateList((Object nodeObject) -> {
            VirusEnemy ve = (VirusEnemy)nodeObject;
            ve.draw(g2d, xMapOffset, yMapOffset, scale);
            return true;
        });
        player.draw(g2d, xMapOffset, yMapOffset, scale);
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("",Font.PLAIN,24));
        g2d.drawString((int)player.getHP() + "/" + player.getMAXHP(), 20, 20);
    }
    private void updateOffset(){
        int xOffsetUnit = 9;
        int yOffsetUnit = 6;
        if(player.getXIndex() >= xOffsetUnit && player.getXIndex() < currentArea.getWidth()-xOffsetUnit){
            xMapOffset = player.getXIndex()-xOffsetUnit;
        }
        if(player.getYIndex() >= yOffsetUnit && player.getYIndex() < currentArea.getHeight()-yOffsetUnit){
            yMapOffset = player.getYIndex()-yOffsetUnit;
        }
    }
    @Override
    public void keyPressed(int k) {
        switch (k) {
            case KeyEvent.VK_RIGHT -> {
                player.setDirection(Direction.RIGHT);
                player.setSpeed(1);
            }
            case KeyEvent.VK_LEFT -> {
                player.setDirection(Direction.LEFT);
                player.setSpeed(1);
            }
            case KeyEvent.VK_UP -> {
                player.setDirection(Direction.UP);
                player.setSpeed(1);
            }
            case KeyEvent.VK_DOWN -> {
                player.setDirection(Direction.DOWN);
                player.setSpeed(1);
            }
            case KeyEvent.VK_X -> {
                player.chargeBlast();
            }
        }
        
    }

    @Override
    public void keyReleased(int k) {
        if(k == KeyEvent.VK_RIGHT || k == KeyEvent.VK_LEFT || 
           k == KeyEvent.VK_UP || k == KeyEvent.VK_DOWN){
            player.setSpeed(0);
        }
        switch (k) {
            case KeyEvent.VK_X -> {
                Blast[] plasmas = player.shootBlast();
                for (int i = 0; i < 3 && plasmas[i] != null; i++) {
                    blasts.add(plasmas[i]);
                }
            }
        }
    }

    @Override
    public void keyTyped(int k) {
        switch (k) {
            case KeyEvent.VK_X -> {
                Blast[] plasmas = player.shootBlast();
                for (int i = 0; i < 3 && plasmas[i] != null; i++) {
                    blasts.add(plasmas[i]);
                }
            }
            /*case KeyEvent.VK_W ->{
                player.setPosition(player.getXIndex(), player.getYIndex()-1);
            }
            case KeyEvent.VK_S ->{
                player.setPosition(player.getXIndex(), player.getYIndex()+1);
            }
            case KeyEvent.VK_A ->{
                player.setPosition(player.getXIndex()-1, player.getYIndex());
            }
            case KeyEvent.VK_D ->{
                player.setPosition(player.getXIndex()+1, player.getYIndex());
            }*/
        }
    }

    @Override
    public void mouseClicked(int x, int y, int button) {
        //throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void mousePressed(int x, int y, int button) {
        //throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void mouseReleased(int x, int y, int button) {
        //throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void mouseDragged(int x, int y, int button) {
        //throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void mouseMoved(int x, int y) {
        //throw new UnsupportedOperationException("Not supported yet.");
    }

}