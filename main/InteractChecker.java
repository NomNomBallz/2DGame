package main;

import java.awt.Rectangle;

import entity.Entity;

public class InteractChecker {
    
    GamePanel gp;
    public Rectangle eventRect;
    int eventRectDefaultX, eventRectDefaultY;


    public InteractChecker(GamePanel gp) {
        this.gp = gp;

        eventRect = new Rectangle();
        eventRect.x = 0;
        eventRect.y = 0;
        eventRect.width = gp.tileSize;
        eventRect.height = gp.tileSize;
        eventRectDefaultX = eventRect.x;
        eventRectDefaultY = eventRect.y;
    }
    
    public void checkInteractable() {
        if(interactTile(23, 11)) { 
            System.out.println("on healing pool tile");
            healingPool(gp.dialogueState);
        }
    }

    public void setHitArea(int x, int y, int width, int height) {
        eventRect = new Rectangle();
        eventRect.x = x;
        eventRect.y = y;
        eventRect.width = width;
        eventRect.height = height;
    }
    
    public boolean interactTile(int eventCol, int eventRow, String reqDirectionX, String reqDirectionY) {

        boolean hit = false;

        gp.player.interactArea.x = gp.player.worldX + gp.player.interactArea.x;
        gp.player.interactArea.y = gp.player.worldY + gp.player.interactArea.y;
        eventRect.x = eventCol*gp.tileSize + eventRect.x;
        eventRect.y = eventRow*gp.tileSize + eventRect.y;

        if(gp.player.interactArea.intersects(eventRect)) {
            if(gp.player.directionX.contentEquals(reqDirectionX) &&
            gp.player.directionY.contentEquals(reqDirectionY)) {
        
                hit = true;
            }
            else if (reqDirectionX.contentEquals("any") && 
            gp.player.directionY.contentEquals(reqDirectionY)) {

                hit = true;   
            }
            else if (gp.player.directionX.contentEquals(reqDirectionX) && 
            reqDirectionY.contentEquals("any")) {

                    hit = true;
                
            }
            else if(reqDirectionX.contentEquals("any") && 
            reqDirectionY.contentEquals("any")) {

                hit = true;
            }

        }


        gp.player.interactArea.x = gp.player.interactAreaDefaultX;
        gp.player.interactArea.y = gp.player.interactAreaDefaultY;
        eventRect.x = eventRectDefaultX;
        eventRect.y = eventRectDefaultY;



        return hit;
    }

    //overload for tiles that doesnt require movement to interact
    public boolean interactTile(int eventCol, int eventRow) {

        boolean hit = false;

        gp.player.interactArea.x = gp.player.worldX + gp.player.interactArea.x;
        gp.player.interactArea.y = gp.player.worldY + gp.player.interactArea.y;
        eventRect.x = eventCol*gp.tileSize + eventRect.x;
        eventRect.y = eventRow*gp.tileSize + eventRect.y;

        if(gp.player.interactArea.intersects(eventRect)) {

                hit = true;
                
            }
            
        gp.player.interactArea.x = gp.player.interactAreaDefaultX;
        gp.player.interactArea.y = gp.player.interactAreaDefaultY;
        eventRect.x = eventRectDefaultX;
        eventRect.y = eventRectDefaultY;

        return hit;
    }

    //NPC or Monster collision of InteractArea
    public int checkEntityInteracted(Entity entity, Entity[] target) {

        int index = 999;

        for(int i = 0; i < target.length; i++) {

            if(target[i] != null) {

                //Get entity's interact area position
                entity.interactArea.x = entity.worldX + entity.interactArea.x;
                entity.interactArea.y = entity.worldY + entity.interactArea.y;


                //Get the object's area position
                target[i].interactArea.x = target[i].worldX + target[i].interactArea.x;
                target[i].interactArea.y = target[i].worldY + target[i].interactArea.y;

                if(entity.interactArea.intersects(target[i].interactArea)) {
                    target[i].interactOn = true;
                    index = i;
                }
                else{
                    target[i].interactOn = false;
                }
                
                entity.interactArea.x = entity.interactAreaDefaultX;
                entity.interactArea.y = entity.interactAreaDefaultY;
                target[i].interactArea.x = target[i].interactAreaDefaultX;
                target[i].interactArea.y = target[i].interactAreaDefaultY;
            }
        }

        return index;

    }

    public void damagePit(int gameState) {
        
        gp.gameState = gameState;

        gp.ui.currentDialogue = "You fell into a pit!";
        gp.player.currentLife -= 1;

    }

    public void healingPool(int gameState) {

       System.out.println("healingPool called, interactPressed: " + gp.keyH.interactPressed);
        if(gp.keyH.interactPressed == true) {
            System.out.println("interact pressed - healing");
             gp.gameState = gameState;
             gp.ui.currentDialogue = "You drank the water. \nYou are now filled with determination";
             gp.player.currentLife = gp.player.maxLife;
        }

    }

    public void teleport(int gameState) {

        gp.gameState = gameState;
        gp.ui.currentDialogue = "You teleported!";
        gp.player.worldX = gp.tileSize * 37;
        gp.player.worldY = gp.tileSize * 10;

    }

    public void drawHitBox() {


    }

}