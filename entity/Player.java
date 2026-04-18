package entity;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.awt.Rectangle;
import java.awt.Color;

import java.io.IOException;

import javax.imageio.ImageIO;

import main.GamePanel;
import main.KeyHandler;
import main.UtilityTool;

public class Player extends Entity{
    
    KeyHandler keyH;
    public final int screenX;
    public final int screenY;
    public int npcTarget;
    
    public Player(GamePanel gp, KeyHandler keyH) {

        super(gp);//need this bcuz entity is abstract class, cannot use contructor 
        this.keyH = keyH;

        //draw character in center of the screen
        screenX = gp.screenWidth/2 - (gp.tileSize/2);
        screenY = gp.screenHeight/2 - (gp.tileSize/2);

        setInteractArea();
        setSolidArea();
        setDefaultValues();
        getPlayerImage();

    }

    public void setInteractArea() {
        interactArea.x = 2 * gp.scale; //2nd pixel in x-axis in 16x16 sprite
        interactArea.y = 0 * gp.scale;
        interactAreaDefaultX = interactArea.x;
        interactAreaDefaultY = interactArea.y;
        interactArea.width = 10 * gp.scale;
        interactArea.height = 14 * gp.scale;
    }

    public void setSolidArea() {
        solidArea.x = 4 * gp.scale; //2nd pixel in x-axis in 16x16 sprite
        solidArea.y = 8 * gp.scale;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = 7 * gp.scale;
        solidArea.height = 6 * gp.scale;
    }

    public void setDefaultValues() {

        worldX = gp.tileSize * 23;
        worldY = gp.tileSize * 21;
        speed = 4;
        directionX = "null";
        directionY = "null";
        lastDirectionX = "null";
        lastDirectionY = "null";

        //PLAYER STATS
        maxLife = 6;
        currentLife = maxLife;
    }

    public void getPlayerImage() {

        right0 = setup("/res/player/playerRight0.png");
        right1 = setup("/res/player/playerRight1.png");
        right2 = setup("/res/player/playerRight2.png");
        right3 = setup("/res/player/playerRight3.png");
        right4 = setup("/res/player/playerRight4.png");

        left0 = setup("/res/player/playerLeft0.png");
        left1 = setup("/res/player/playerLeft1.png");
        left2 = setup("/res/player/playerLeft2.png");
        left3 = setup("/res/player/playerLeft3.png");
        left4 = setup("/res/player/playerLeft4.png");

        backRight0 = setup("/res/player/playerBackRight0.png");
        backRight1 = setup("/res/player/playerBackRight1.png");
        backRight2 = setup("/res/player/playerBackRight2.png");
        backRight3 = setup("/res/player/playerBackRight3.png");
        backRight4 = setup("/res/player/playerBackRight4.png");

        backLeft0 = setup("/res/player/playerBackLeft0.png");
        backLeft1 = setup("/res/player/playerBackLeft1.png");
        backLeft2 = setup("/res/player/playerBackLeft2.png");
        backLeft3 = setup("/res/player/playerBackLeft3.png");
        backLeft4 = setup("/res/player/playerBackLeft4.png");
    }

    public void update() {
        directionX = "null";
        directionY = "null";

        //Check for interactable npc
        int npcIndex = gp.iChecker.checkEntityInteracted(this, gp.npc);
        interactNPC(npcIndex);
        npcTarget = npcIndex;

        //Check Interactable tiles of objects
        gp.iChecker.checkInteractable();

        if(keyH.upPressed || keyH.downPressed || keyH.leftPressed || keyH.rightPressed){

            if(keyH.upPressed){
                directionY = "up";
            }
            if(keyH.downPressed){
                directionY = "down";
            }
            if(keyH.leftPressed){
                directionX = "left";
            }
            if(keyH.rightPressed){
                directionX = "right";
            }


            //Check tile collison
            collisionOn = false;
            gp.cChecker.checkTile(this);

            //Check object collision
            int objIndex = gp.cChecker.checkObject(this, true);
            pickUpObject(objIndex);

            //Check NPC Collision
            npcIndex = gp.cChecker.checkEntity(this, gp.npc);

            //Check Event
            gp.eChecker.checkEvent();
            

            //If collision is false, player can move, vice versa
            if(collisionOn == false) {
                if(directionY == "up" && directionX == "null") {
                    worldY -= speed;
                    lastDirectionY = directionY;
                }
                if(directionY == "down" && directionX == "null") {
                    worldY += speed;
                    lastDirectionY = directionY;
                }
                if(directionY == "null" && directionX == "left") {
                    worldX -= speed;
                    lastDirectionX = directionX;
                }
                if(directionY == "null" && directionX == "right") {
                    worldX += speed;
                    lastDirectionX = directionX;
                }
                if(directionY == "up" && directionX == "left") {
                    worldY -= speed * ratio;
                    worldX -= speed * ratio;
                    lastDirectionX = directionX;
                    lastDirectionY = directionY;
                }
                if(directionY == "up" && directionX == "right") {
                    worldY -= speed * ratio;
                    worldX += speed * ratio;
                    lastDirectionX = directionX;
                    lastDirectionY = directionY;
                }
                if(directionY == "down" && directionX == "left") {
                    worldY += speed * ratio;
                    worldX -= speed * ratio;
                    lastDirectionX = directionX;
                    lastDirectionY = directionY;
                }
                if(directionY == "down" && directionX == "right") {
                    worldY += speed * ratio;
                    worldX += speed * ratio;
                    lastDirectionX = directionX;
                    lastDirectionY = directionY;
                }
            }

            
            

            spriteCounter++;

            if(spriteCounter > 6){
                spriteNum = spriteNum % 4 + 1;   // cycle 1→2→3→4→1
                spriteCounter = 0;
            }

        } 
        else {
            spriteNum = 0;   // idle state  

        }
    }
    
    public void pickUpObject(int index) {
        if(index != 999) {
            
            
        }
    }

    public void interactNPC(int npcIndex) {

        if(npcIndex != 999) {

            if(gp.keyH.interactPressed == true) {
                gp.gameState = gp.dialogueState;
                gp.npc[npcIndex].speak();
            }
        }
            
    }

    public void draw(Graphics2D g2) {

       // g2.setColor(Color.white);

       // g2.fillRect(x, y, gp.tileSize, gp.tileSize);

       BufferedImage image = null;

        if(directionX == "null" && directionY == "null") {
            if(lastDirectionY == "null" && lastDirectionX == "null") image = right0;
            if(lastDirectionY == "up" && lastDirectionX == "null") image = backRight0;
            if(lastDirectionY == "down" && lastDirectionX == "null") image = right0;
            if(lastDirectionY == "null" && lastDirectionX == "left") image = left0;
            if(lastDirectionY == "null" && lastDirectionX == "right") image = right0;
            if(lastDirectionY == "up" && lastDirectionX == "left") image = backLeft0;
            if(lastDirectionY == "up" && lastDirectionX == "right") image = backRight0;
            if(lastDirectionY == "down" && lastDirectionX == "left") image = left0;
            if(lastDirectionY == "down" && lastDirectionX == "right") image = right0;
        }
        if(directionY == "up" && directionX == "null") {
            if(lastDirectionX == "left") {
                if(spriteNum == 0) image = backLeft0;
                if(spriteNum == 1) image = backLeft1;
                if(spriteNum == 2) image = backLeft2;
                if(spriteNum == 3) image = backLeft3;
                if(spriteNum == 4) image = backLeft4;
            }
            if(lastDirectionX == "right" || lastDirectionX == "null") {
                if(spriteNum == 0) image = backRight0;
                if(spriteNum == 1) image = backRight1;
                if(spriteNum == 2) image = backRight2;
                if(spriteNum == 3) image = backRight3;
                if(spriteNum == 4) image = backRight4;
            }

        }
        if(directionY == "down" && directionX == "null") {
            if(lastDirectionX == "left") {
                if(spriteNum == 0) image = left0;
                if(spriteNum == 1) image = left1;
                if(spriteNum == 2) image = left2;
                if(spriteNum == 3) image = left3;
                if(spriteNum == 4) image = left4;
            }
            if(lastDirectionX == "right" || lastDirectionX == "null") {
                if(spriteNum == 0) image = right0;
                if(spriteNum == 1) image = right1;
                if(spriteNum == 2) image = right2;
                if(spriteNum == 3) image = right3;
                if(spriteNum == 4) image = right4;
            }
        }

        if(directionY == "null" && directionX == "left") {
            if(lastDirectionY == "up") {
                if(spriteNum == 0) image = backLeft0;
                if(spriteNum == 1) image = backLeft1;
                if(spriteNum == 2) image = backLeft2;
                if(spriteNum == 3) image = backLeft3;
                if(spriteNum == 4) image = backLeft4;
            }
            if(lastDirectionY == "down" || lastDirectionY == "null") {
                if(spriteNum == 0) image = left0;
                if(spriteNum == 1) image = left1;
                if(spriteNum == 2) image = left2;
                if(spriteNum == 3) image = left3;
                if(spriteNum == 4) image = left4;
            }
        }
        if(directionY == "null" && directionX == "right") {

            if(lastDirectionY == "up") {
                if(spriteNum == 0) image = backRight0;
                if(spriteNum == 1) image = backRight1;
                if(spriteNum == 2) image = backRight2;
                if(spriteNum == 3) image = backRight3;
                if(spriteNum == 4) image = backRight4;
            }
            if(lastDirectionY == "down" || lastDirectionY == "null") {
                if(spriteNum == 0) image = right0;
                if(spriteNum == 1) image = right1;
                if(spriteNum == 2) image = right2;
                if(spriteNum == 3) image = right3;
                if(spriteNum == 4) image = right4;
            }
        }
        if(directionY == "up" && directionX == "left") {
            if(spriteNum == 0) image = backLeft0;
            if(spriteNum == 1) image = backLeft1;
            if(spriteNum == 2) image = backLeft2;
            if(spriteNum == 3) image = backLeft3;
            if(spriteNum == 4) image = backLeft4;
        }
        if(directionY == "up" && directionX == "right") {
            if(spriteNum == 0) image = backRight0;
            if(spriteNum == 1) image = backRight1;
            if(spriteNum == 2) image = backRight2;
            if(spriteNum == 3) image = backRight3;
            if(spriteNum == 4) image = backRight4;
        }
        if(directionY == "down" && directionX == "left") {
            if(spriteNum == 0) image = left0;
            if(spriteNum == 1) image = left1;
            if(spriteNum == 2) image = left2;
            if(spriteNum == 3) image = left3;
            if(spriteNum == 4) image = left4;
        }
        if(directionY == "down" && directionX == "right") {
            if(spriteNum == 0) image = right0;
            if(spriteNum == 1) image = right1;
            if(spriteNum == 2) image = right2;
            if(spriteNum == 3) image = right3;
            if(spriteNum == 4) image = right4;
        }
        

        g2.drawImage(image, screenX, screenY,null);

        //draw hitbox if "H" key is pressed
        if(gp.keyH.checkSolidArea == true) {
        g2.setColor(Color.green);
        g2.drawRect(screenX + solidArea.x, screenY + solidArea.y, solidArea.width, solidArea.height);
        }
        if(gp.keyH.checkInteractArea == true) {
        g2.setColor(Color.red);
        g2.drawRect(screenX + interactArea.x, screenY + interactArea.y, interactArea.width, interactArea.height);
        }
    }
}

