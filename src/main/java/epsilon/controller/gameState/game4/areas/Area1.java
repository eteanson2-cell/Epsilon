package epsilon.controller.gameState.game4.areas;

import epsilon.controller.gameState.game4.entities.Direction;
import epsilon.controller.gameState.game4.entities.blocks.ArrowBlock;
import epsilon.controller.gameState.game4.entities.blocks.AttackBlock;
import epsilon.controller.gameState.game4.entities.blocks.ChargeBlastPickUp;
import epsilon.controller.gameState.game4.entities.blocks.DamagePickUpBlock;
import epsilon.controller.gameState.game4.entities.blocks.HurtBlock;
import epsilon.controller.gameState.game4.entities.blocks.ObstacleBlock;
import epsilon.controller.gameState.game4.entities.blocks.OneWayBlock;
import epsilon.controller.gameState.game4.entities.enemies.OnDeath;
import epsilon.controller.gameState.game4.entities.enemies.Virus1;
import epsilon.controller.gameState.game4.entities.enemies.Virus2;
import epsilon.model.dataStructure.linearStructure.statik.Queue;
import static epsilon.utils.FunctionUtils.randomNumber;

public class Area1 extends MapArea{

    public Area1() {
        super(100, 100);
        xStartPoint = 20;
        yStartPoint = 20;
    }

    @Override
    public void init() {
        createHorizontalLine(21, 19, 21, new OneWayBlock(Direction.UP));
        setBlock(new ArrowBlock(Direction.UP), 22, 20);
        setBlock(new ObstacleBlock(), 22, 19);
        setBlock(new ObstacleBlock(), 22, 21);
        setBlock(new ObstacleBlock(), 23, 20);
        createVerticalLine(22, 0, 21, new ObstacleBlock());
        createHorizontalLine(21, 0, 18, new ObstacleBlock());
        createVerticalLine(0, 1, 20, new ObstacleBlock());
        createHorizontalLine(0, 0, 21, new ObstacleBlock());

        for (int x = 7; x <= 13; x += 2) {
            setBlock(new AttackBlock(60, 120), 7, x);
            setBlock(new AttackBlock(60, 120), 13, x);
        }
        Virus2 roomVirus1 = new Virus2(60, 10, 10, 10, 300, new int[]{5,10,15}, new int[]{5,15,5});
        roomVirus1.setOnDeath(() -> {
            for (int x = 7; x <= 13; x += 2) {
                int[] y = {7,13};
                for (int i = 0; i < 2; i++) {
                    Object cell = mapzone.getObject(y[i], x);
                    if(cell instanceof AttackBlock ab){
                        ab.turnOff();
                    }
                }
            }
            for (int y = 7; y < 12; y++) {
                mapzone.modify(null, y, 22);
            }
        });
        setEnemy(roomVirus1);
        createHorizontalLine(6, 23, 27, new ObstacleBlock());
        createHorizontalLine(12, 23, 27, new ObstacleBlock());
        setBlock(new ChargeBlastPickUp(), 9, 25);
        //create second room
        createVerticalLine(28, 0, 6, new ObstacleBlock());
        createVerticalLine(28, 12, 20, new ObstacleBlock());
        createHorizontalLine(0, 29, 50, new ObstacleBlock());
        createHorizontalLine(20, 29, 50, new ObstacleBlock());
        createVerticalLine(50, 1, 19, new ObstacleBlock());

        Virus2 roomVirus2 = new Virus2(100, 40, 10, 10, 200, 
            new int[]{35, 35, 35, 40, 40, 40, 45, 45, 45}, 
            new int[]{5,  10, 15,  5, 10, 15,  5, 10, 15}
        );
        for (int x = 37; x < 44; x++) {
            int[] y = {7,13};
            for (int i = 0; i < 2; i++) {
                setBlock(new AttackBlock(120, 120), y[i], x);
            }
        }
        for (int y = 8; y < 13; y++) {
            int[] x = {37,43};
            for (int i = 0; i < 2; i++) {
                setBlock(new AttackBlock(120, 120), y, x[i]);
            }
        }
        roomVirus2.setOnDeath(() -> {
            for (int x = 37; x < 44; x++) {
                int[] y = {7,13};
                for (int i = 0; i < 2; i++) {
                    AttackBlock currentBlock = (AttackBlock)mapzone.getObject(y[i], x);
                    currentBlock.turnOff();
                }
            }
            for (int y = 8; y < 13; y++) {
                int[] x = {37,43};
                for (int i = 0; i < 2; i++) {
                    AttackBlock currentBlock = (AttackBlock)mapzone.getObject(y, x[i]);
                    currentBlock.turnOff();
                }
            }
            for (int x = 37; x < 42; x++) {
                mapzone.modify(null, 20, x);
            }
        });
        setEnemy(roomVirus2);
        createVerticalLine(36, 21, 25, new ObstacleBlock());
        createVerticalLine(42, 21, 25, new ObstacleBlock());
        setBlock(new DamagePickUpBlock(), 23, 39);
        //third room
        createHorizontalLine(26, 29, 36, new ObstacleBlock());
        createHorizontalLine(26, 42, 50, new ObstacleBlock());
        createVerticalLine(29, 27, 46, new ObstacleBlock());
        createVerticalLine(50, 27, 46, new ObstacleBlock());
        createHorizontalLine(47, 26, 50, new ObstacleBlock());

        int x1 = 30;
        int x2 = 49;
        for (int y = 27; y < 47; y++) {
            setBlock(new AttackBlock(90,90), y, x1);
            setBlock(new AttackBlock(90,90), y, x2);
            x1++;
            x2--;
        }
        Virus2 roomVirus3 = new Virus2(150, 39, 37, 15, 150, 
            new int[]{35,44,40,40}, 
            new int[]{37,37,32,41});
        roomVirus3.setOnDeath(()->{
            int x3 = 30;
            int x4 = 49;
            for (int y = 27; y < 47; y++) {
                AttackBlock at1 = (AttackBlock)mapzone.getObject(y, x3);
                AttackBlock at2 = (AttackBlock)mapzone.getObject(y, x4);
                at1.turnOff();
                at2.turnOff();
                x3++;
                x4--;
            }
            for (int y = 34; y < 40; y++) {
                mapzone.modify(null, y, 29);
            }
        });
        setEnemy(roomVirus3);
        createHorizontalLine(33, 6, 28, new HurtBlock());
        createHorizontalLine(40, 6, 28, new HurtBlock());
        Queue deathEvents = new Queue(4);
        for (int x = 2; x < 6; x++){
            createVerticalLine(x, 34, 39, new ObstacleBlock());
            int m = x;
            deathEvents.add((OnDeath) () -> {
                for (int yy = 34; yy < 40; yy++) {
                    mapzone.modify(null, yy, m);
                }
            });
        }
        for (int x = 10; x < 28; x += 5) {
            for (int y = 34; y < 40; y++) {
                setBlock(new AttackBlock(60 + randomNumber(-30,30), 120), y, x);
            }
            Virus1 newVirus = new Virus1(30, x-3, randomNumber(34, 40), 0, 0, 0, 5);
            newVirus.setOnDeath((OnDeath)deathEvents.remove());
            setEnemy(newVirus);
        }
        createHorizontalLine(33, 1, 5, new ObstacleBlock());
        createHorizontalLine(40, 3, 5, new ObstacleBlock());
        createVerticalLine(1, 34, 43, new ObstacleBlock());
        createVerticalLine(3, 41, 43, new ObstacleBlock());
        setBlock(new ObstacleBlock(), 43, 2);
        setBlock(getAreaEntrance(1, 20, 20), 42, 2);
    }

}