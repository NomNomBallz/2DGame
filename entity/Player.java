package entity;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.awt.Rectangle;
import java.awt.Color;

import java.io.IOException;

import javax.imageio.ImageIO;

//import java.awt.Color;

import main.GamePanel;
import main.KeyHandler;
import main.UtilityTool;

public class Player extends Entity{
    
    GamePanel gp;
    KeyHandler keyH;
    public final int screenX;
    public final int screenY;
    public int hasKey = 0;
    
    public Player(GamePanel gp, KeyHandler keyH) {

        this.gp = gp;
        this.keyH = keyH;

        //draw character in center of the screen
        screenX = gp.screenWidth/2 - (gp.tileSize/2);
        screenY = gp.screenHeight/2 - (gp.tileSize/2);

        solidArea = new Rectangle();
        solidArea.x = 12;
        solidArea.y = 32;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = 20;
        solidArea.height = 8;

        setDefaultValues();
        getPlayerImage();

    }

    public void setDefaultValues() {

        worldX = gp.tileSize * 23;
        worldY = gp.tileSize * 21;
        speed = 4;
        directionX = "null";
        directionY = "null";
        lastDirectionX = "null";
        lastDirectionY = "null";
    }

    public void getPlayerImage() {

        right0 = setup("playerright0");
        right1 = setup("playerright1");
        right2 = setup("playerright2");
        right3 = setup("playerright3");
        right4 = setup("playerright4");

        left0 = setup("playerleft0");
        left1 = setup("playerleft1");
        left2 = setup("playerleft2");
        left3 = setup("playerleft3");
        left4 = setup("playerleft4");

        backRight0 = setup("playerBackRight0");
        backRight1 = setup("playerBackRight1");
        backRight2 = setup("playerBackRight2");
        backRight3 = setup("playerBackRight3");
        backRight4 = setup("playerBackRight4");

        backLeft0 = setup("playerBackLeft0");
        backLeft1 = setup("playerBackLeft1");
        backLeft2 = setup("playerBackLeft2");
        backLeft3 = setup("playerBackLeft3");
        backLeft4 = setup("playerBackLeft4");
    }

    public BufferedImage setup(String imageName) {

        UtilityTool uTool = new UtilityTool();
        BufferedImage image = null;

        try {
            image = ImageIO.read(getClass().getResourceAsStream("/res/player/" + imageName + ".png"));
            image = uTool.scaleImage(image, gp.tileSize, gp.tileSize);

        }catch(IOException e) {
            e.printStackTrace();
        }

        return image;

    }

    public void update() {
        directionX = "null";
        directionY = "null";
        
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

            lastDirectionX = directionX;
            lastDirectionY = directionY;

            //Check tile collison
            collisionOn = false;
            gp.cChecker.checkTile(this);

            //Check object collision
            int objIndex = gp.cChecker.checkObject(this, true);
            pickUpObject(objIndex);

            //If collision is false, player can move, vice versa
            if(collisionOn == false) {
                if(directionY == "up" && directionX == "null") {
                    worldY -= speed;
                }
                if(directionY == "down" && directionX == "null") {
                    worldY += speed;
                }
                if(directionY == "null" && directionX == "left") {
                    worldX -= speed;
                }
                if(directionY == "null" && directionX == "right") {
                    worldX += speed;
                }
                if(directionY == "up" && directionX == "left") {
                    worldY -= speed * ratio;
                    worldX -= speed * ratio;
                }
                if(directionY == "up" && directionX == "right") {
                    worldY -= speed * ratio;
                    worldX += speed * ratio;
                }
                if(directionY == "down" && directionX == "left") {
                    worldY += speed * ratio;
                    worldX -= speed * ratio;
                }
                if(directionY == "down" && directionX == "right") {
                    worldY += speed * ratio;
                    worldX += speed * ratio;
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
            
            String objectName = gp.obj[index].name;

            switch(objectName) {
                case "Key":
                    gp.playSFX(1);
                    hasKey++;
                    gp.obj[index] = null;
                    gp.ui.showMessage("You got a key!");
                    break;
                case "Door":
                    if(hasKey > 0) {
                        gp.playSFX(3);
                        gp.obj[index] = null;
                        hasKey--;
                        gp.ui.showMessage("You opened the door!");
                    }
                    else {
                        gp.ui.showMessage("You need a key!");
                    }
                    break;
                case "Boots":
                    gp.playSFX(2);
                    speed += 1;
                    gp.obj[index] = null;
                    gp.ui.showMessage("Speed up!");
                    break;
                case "Chest":
                    gp.ui.gameFinished = true;
                    gp.stopMusic();
                    gp.playSFX(4);
                    break;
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
            if(spriteNum == 0) image = backRight0;
            if(spriteNum == 1) image = backRight1;
            if(spriteNum == 2) image = backRight2;
            if(spriteNum == 3) image = backRight3;
            if(spriteNum == 4) image = backRight4;
        }
        if(directionY == "down" && directionX == "null") {
            if(spriteNum == 0) image = right0;
            if(spriteNum == 1) image = right1;
            if(spriteNum == 2) image = right2;
            if(spriteNum == 3) image = right3;
            if(spriteNum == 4) image = right4;
        }
        if(directionY == "null" && directionX == "left") {
            if(spriteNum == 0) image = left0;
            if(spriteNum == 1) image = left1;
            if(spriteNum == 2) image = left2;
            if(spriteNum == 3) image = left3;
            if(spriteNum == 4) image = left4;
        }
        if(directionY == "null" && directionX == "right") {
            if(spriteNum == 0) image = right0;
            if(spriteNum == 1) image = right1;
            if(spriteNum == 2) image = right2;
            if(spriteNum == 3) image = right3;
            if(spriteNum == 4) image = right4;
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
        if(keyH.checkHitBox == true) {
        g2.setColor(Color.green);
        g2.drawRect(screenX + solidArea.x, screenY + solidArea.y, solidArea.width, solidArea.height);
        }
    }
}

