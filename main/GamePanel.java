package main;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

import javax.swing.JPanel;

import entity.Player;
import entity.Entity;

import tile.TileManager;

public class GamePanel extends JPanel implements Runnable {

    //SCREEN SETTINGS
    final int originalTileSize = 16; //16*16 tile typhical size of 2D game  sprites 
    public final int scale = 3; //16*3 cuz 16px is too small

    public final int tileSize = originalTileSize * scale;
    public final int maxScreenCol = 16;
    public final int maxScreenRow = 12;
    public final int screenWidth = tileSize * maxScreenCol; //768 px
    public final int screenHeight = tileSize * maxScreenRow; //576 px

    //WORLD SETTINGS
    public final int maxWorldCol = 50;
    public final int maxWorldRow = 50;


    //FPS
    int FPS = 60;

    //Instantiate system objects
    TileManager tileM = new TileManager(this);
    public KeyHandler keyH = new KeyHandler(this);
    Sound music = new Sound();
    Sound sfx = new Sound();
    public CollisionChecker cChecker = new CollisionChecker(this);
    public AssetSetter aSetter = new AssetSetter(this);
    public UI ui = new UI(this, keyH);
    public EventChecker eChecker = new EventChecker(this);
    public InteractChecker iChecker = new InteractChecker(this);
    Thread gameThread;

    //Instantiate Entity and Object objects
    public Player player = new Player(this, keyH);
    public Entity obj[] = new Entity[10];
    public Entity npc[] = new Entity[10];
    ArrayList<Entity> entityList = new ArrayList<>();


    // Game State
    public int gameState;
    public final int playState = 1;
    public final int pauseState = 2;
    public final int dialogueState = 3;

    public GamePanel() {

        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        this.setBackground(Color.black);
        this.setDoubleBuffered(true);
        this.addKeyListener(keyH);
        this.setFocusable(true); //GamePanel can be focused to receive key input
    }

    public void setupGame() {
        
        aSetter.setObject();
        aSetter.setNPC();
        playMusic(0);
        stopMusic();
        gameState = playState;

    }

    public void startGameThread() {
        gameThread = new Thread(this);
        gameThread.start();
    }

    @Override
    public void run() {

/*         //Sleep method
            double drawInterval = 1000000000/FPS;  //0.01666 seconds , 1 bil nano sec = 1 sec
            double nextDrawTime = System.nanoTime() + drawInterval;
        
        while(gameThread != null) {
 
            //1. update information such as character positions
            update();

            //2. draw the screen with the updated info
            repaint(); //call paintComponent, its different from the method name when calling it

            

            try {
                double remainingTime = nextDrawTime - System.nanoTime();
                remainingTime = remainingTime/1000000; //covert nano sec to milli sec, 1 sec:1000 mili s:10^9 nano

                if(remainingTime < 0) { //this moist likely will not happen
                    remainingTime = 0;
                }

                Thread.sleep((long) remainingTime);

                nextDrawTime += drawInterval; //0.01666 sec later
            }
            catch (InterruptedException e){

                e.printStackTrace();
            }
            
        }
*/
        //Delta/Accumulator method (ppl choose this cuz Thread.sleep can be inaccurate)
        double drawInterval = 1000000000/FPS; 
        double delta = 0;
        long lastTime = System.nanoTime();
        long currentTime;
        long timer = 0;
        int drawCount = 0;

        while(gameThread != null) {

            currentTime = System.nanoTime();

            delta += (currentTime - lastTime) / drawInterval;
            timer += (currentTime - lastTime);
            lastTime = currentTime;

            if(delta >= 1) {
                update();
                repaint();
                delta--;
                drawCount++;
            }

            if(timer >= 1000000000) {
                System.out.println("FPS:" + drawCount);
                drawCount = 0;
                timer = 0;
            }
            
        }
    }


    public void update() {

        if(gameState == playState) {
            //PLAYER
            player.update();
            //NPC
            for(int i = 0; i < npc.length; i++) {
                if(npc[i] != null) {
                    npc[i].update();
                }
            }
        }
        if(gameState == pauseState) {
            //nothing
        }
        if(gameState == dialogueState) {
            if(keyH.nextDialoguePressed == true) {
                if(player.npcTarget != 999) {
                    npc[player.npcTarget].speak();
                }
                else{
                    gameState = playState;
                }

                keyH.nextDialoguePressed = false;
            

        }
    }

    }

    public void paintComponent(Graphics g) { //built-in method for JPanel
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D)g; //this has more functions compared to Graphics g

        //DEBUG
        long drawStart = 0;
        if(keyH.checkDrawTime == true) {
            drawStart = System.nanoTime();
        }
        

        //TILE
        tileM.draw(g2); //make tile comes first because player is above the tile layer

        //ADD ENTITIES TO THE LIST
        entityList.add(player);

        for(int i = 0; i < npc.length; i++) {
            if(npc[i] != null) {
                entityList.add(npc[i]);
            }

        }

        for(int i = 0; i < obj.length; i++) {
            
            if(obj[i] != null) {
                entityList.add(obj[i]);
            }
        }

        //SORT
        Collections.sort(entityList, new Comparator<Entity>() {

            @Override
            public int compare(Entity e1, Entity e2) {

                int e1Feet = e1.worldY + e1.solidArea.y + e1.solidArea.height;
                int e2Feet = e2.worldY + e2.solidArea.y + e2.solidArea.height;
                return Integer.compare(e1Feet, e2Feet);
            }
        });

        //DRAW ENTITIES
        for(int i = 0; i < entityList.size(); i++) {
            entityList.get(i).draw(g2);
        }

        //EMPTY ENTITY LIST
        entityList.clear();

        //UI
        ui.draw(g2);

        //DEBUG
        if(keyH.checkDrawTime == true) {
            long drawEnd = System.nanoTime();
            long passed = drawEnd - drawStart;
            g2.setColor(Color.white);
            g2.drawString("Draw Time: " + passed, 10, 400);
            System.out.println("Draw Time: " + passed);
        }

        
        

        g2.dispose();
    }

    public void playMusic(int i) {

        music.setFile(i);
        music.play();
        music.loop();

    }

    public void stopMusic() {

        music.stop();
    }

    public void playSFX (int i) {

        sfx.setFile(i);
        sfx.play();

    }
}
