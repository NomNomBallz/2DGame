package entity;

import java.awt.image.BufferedImage;
import java.awt.Rectangle;
import java.awt.Color;
import java.io.IOException;

import javax.imageio.ImageIO;

import java.util.Random;

import java.awt.Graphics2D;
import main.GamePanel;
import main.UtilityTool;
import main.KeyHandler;

public class NPC_Wizard extends Entity{

    KeyHandler keyH;

    public  NPC_Wizard(GamePanel gp) {
        super(gp);

        speed = 2;

        setInteractArea();
        setSolidArea();
        getWizardImage();
        setDialogue();
        
    }

    public void setInteractArea() {
        interactArea.x = 12 * gp.scale; //2nd pixel in x-axis in 16x16 sprite
        interactArea.y = 15 * gp.scale;
        interactAreaDefaultX = interactArea.x;
        interactAreaDefaultY = interactArea.y;
        interactArea.width = 24 * gp.scale;
        interactArea.height = 18 * gp.scale;
    }

    public void setSolidArea() {
        //top left vertex of the hitbox
        solidArea.x = 14 * gp.scale;  //normal sprite pixel *  scale
        solidArea.y = 25 * gp.scale;  //25 pixels downwards from top
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = 16 * gp.scale;
        solidArea.height = 8 * gp.scale;
    }

    public void getWizardImage() {

        right0 = setup("/res/npc/wizard/wizard-right0.png");
        right1 = setup("/res/npc/wizard/wizard-right1.png");
        right2 = setup("/res/npc/wizard/wizard-right2.png");
        right3 = setup("/res/npc/wizard/wizard-right3.png");
        right4 = setup("/res/npc/wizard/wizard-right4.png");

        left0 = setup("/res/npc/wizard/wizard-left0.png");
        left1 = setup("/res/npc/wizard/wizard-left1.png");
        left2 = setup("/res/npc/wizard/wizard-left2.png");
        left3 = setup("/res/npc/wizard/wizard-left3.png");
        left4 = setup("/res/npc/wizard/wizard-left4.png");

        backRight0 = setup("/res/npc/wizard/wizard-backRight0.png");
        backRight1 = setup("/res/npc/wizard/wizard-backRight1.png");
        backRight2 = setup("/res/npc/wizard/wizard-backRight2.png");
        backRight3 = setup("/res/npc/wizard/wizard-backRight3.png");
        backRight4 = setup("/res/npc/wizard/wizard-backRight4.png");

        backLeft0 = setup("/res/npc/wizard/wizard-backLeft0.png");
        backLeft1 = setup("/res/npc/wizard/wizard-backLeft1.png");
        backLeft2 = setup("/res/npc/wizard/wizard-backLeft2.png");
        backLeft3 = setup("/res/npc/wizard/wizard-backLeft3.png");
        backLeft4 = setup("/res/npc/wizard/wizard-backLeft4.png");
    }

    public BufferedImage setup(String imagePath) {

        UtilityTool uTool = new UtilityTool();
        BufferedImage image = null;

        try {
            image = ImageIO.read(getClass().getResourceAsStream(imagePath));
            image = uTool.scaleImage(image, gp.tileSize*3, gp.tileSize*3);

        }catch(IOException e) {
            e.printStackTrace();
        }

        return image;

    }

    public void setDialogue() {

        dialogues[0] = "Hello there, stranger.";
        dialogues[1] = "It's unusual seeing a new face here.";
        dialogues[2] = "You must be here to find a sacred \nartifact.";
        dialogues[3] = "The last time someone attempted to \nfind it...";
        dialogues[4] = "They were never to be seen again.";
        dialogues[5] = "I won't try to stop you but be \ncareful out there.";
        dialogues[6] = "Good luck on your adventure.";
    }

    public void setAction() {

        actionLockCounter++;
        
        if(actionLockCounter == 1) {
            directionX = "null";
            directionY = "null";
        }
       if(actionLockCounter == 120) {
        Random random = new Random();
        int xRandomizer, yRandomizer;

        // Keep rolling until NPC actually moves
        do {
            xRandomizer = random.nextInt(3);
            yRandomizer = random.nextInt(3);
        } while(xRandomizer == 0 && yRandomizer == 0);

            if(xRandomizer == 0) directionX = "null";
            if(xRandomizer == 1) directionX = "left";
            if(xRandomizer == 2) directionX = "right";

            if(yRandomizer == 0) directionY = "null";
            if(yRandomizer == 1) directionY = "up";
            if(yRandomizer == 2) directionY = "down";
        }
        if(actionLockCounter >= 240){
            actionLockCounter = 0;
        }
        
    }

    public void speak() {

        super.speak();
    }


    
}
