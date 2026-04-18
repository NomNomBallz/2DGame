package entity;
import java.awt.image.BufferedImage;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.Color;


import javax.imageio.ImageIO;

import java.io.IOException;


import main.GamePanel;
import main.UtilityTool;
import main.KeyHandler;


public class Entity {
    
    GamePanel gp;
    main.KeyHandler keyH;

    public int worldX, worldY;
    public int speed;

    public BufferedImage right0, right1, right2, right3, right4, left0, left1, left2, left3, left4, backRight0, backRight1, backRight2, backRight3, backRight4, backLeft0, backLeft1, backLeft2, backLeft3, backLeft4 ;
    public String directionX = "null", directionY = "null", lastDirectionX = "null", lastDirectionY = "null";

    public int spriteCounter = 0;
    public int spriteNum = 0;
    public double ratio = 0.707; //hypothenous ratio when moving diagonally;
    public Rectangle solidArea = new Rectangle(0, 0, 48, 48);
    public Rectangle interactArea = new Rectangle(0, 0, 48, 48);
    public int solidAreaDefaultX, solidAreaDefaultY, interactAreaDefaultX, interactAreaDefaultY;
    public boolean collisionOn = false;
    public boolean interactOn = false;
    public int actionLockCounter = 0;
    String dialogues[] = new String[20];
    int dialogueIndex = 0;
    public BufferedImage image, image2, image3;
    public String name;
    public boolean collision = false;

    //CHARACTER STATS
    public int maxLife;
    public int currentLife;


    public Entity(GamePanel gp){
        this.gp = gp;
        
    }

    public void setSolidArea() {
        
    }

    public void setInteractArea() {

    }

    public void setAction() {

    }

    public void speak() {

        if(dialogues[dialogueIndex] == null) {
            dialogueIndex = 0;
            gp.gameState = gp.playState;
        }
        else {

            if(gp.keyH.nextDialoguePressed == true) {
                dialogueIndex++;
                gp.keyH.nextDialoguePressed = false;
            }

            if(dialogues[dialogueIndex] != null) {
                gp.ui.currentDialogue = dialogues[dialogueIndex];
            }
            else{
                dialogueIndex = 0;
                gp.gameState = gp.playState;
            }
            

            switch(gp.player.directionY) {
                case "up": directionY = "down"; break;
                case "down": directionY = "up"; break;
                case "null": break;
            }
            switch(gp.player.directionX) {
                case "left": directionX = "right"; break;
                case "right": directionX = "left"; break;
                case "null": break;
            }
        }
    }

    public void update() {

        setAction(); //uses subClass setAction method as priority

        collisionOn = false;
        gp.cChecker.checkTile(this);
        gp.cChecker.checkObject(this, false);
        gp.cChecker.checkPlayer(this);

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
                //System.out.println("npc running upleft");
            }
            if(directionY == "up" && directionX == "right") {
                worldY -= speed * ratio;
                worldX += speed * ratio;
                lastDirectionX = directionX;
                lastDirectionY = directionY;
                //System.out.println("npc running upRight");
            }
            if(directionY == "down" && directionX == "left") {
                worldY += speed * ratio;
                worldX -= speed * ratio;
                lastDirectionX = directionX;
                lastDirectionY = directionY;
                //System.out.println("npc running downleft");
            }
            if(directionY == "down" && directionX == "right") {
                worldY += speed * ratio;
                worldX += speed * ratio;
                lastDirectionX = directionX;
                lastDirectionY = directionY;
                //System.out.println("npc running downright");
            }
            //System.out.println("x:" + worldX + " y:" + worldY);
            
        }

            spriteCounter++;

            if(spriteCounter > 6){
                spriteNum = spriteNum % 4 + 1;   // cycle 1→2→3→4→1
                spriteCounter = 0;
            }
        
    }

    public void draw(Graphics2D g2) {

        BufferedImage image = null;
        int screenX = worldX - gp.player.worldX + gp.player.screenX;
        int screenY = worldY - gp.player.worldY + gp.player.screenY;
        
        if(worldX + (gp.tileSize)> gp.player.worldX - gp.player.screenX && 
            worldX - (gp.tileSize)< gp.player.worldX + gp.player.screenX &&
            worldY + (gp.tileSize)> gp.player.worldY - gp.player.screenY && 
            worldY - (gp.tileSize)< gp.player.worldY + gp.player.screenY ) {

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

                g2.drawImage(image, screenX, screenY, null);
            }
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

    public BufferedImage setup(String imagePath) {

        UtilityTool uTool = new UtilityTool();
        BufferedImage image = null;

        try {
            image = ImageIO.read(getClass().getResourceAsStream(imagePath));
            image = uTool.scaleImage(image, gp.tileSize, gp.tileSize);

        }catch(IOException e) {
            e.printStackTrace();
        }

        return image;

    }

}
