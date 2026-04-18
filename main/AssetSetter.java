package main;

import entity.NPC_Wizard;
import object.OBJ_Door;

public class AssetSetter {
    
    GamePanel gp;
    KeyHandler keyH;

    public AssetSetter(GamePanel gp) {
        this.gp = gp;

    }

    public void setObject() {

    }

    public void setNPC() {
        gp.npc[0] = new NPC_Wizard(gp);
        gp.npc[0].worldX = gp.tileSize * 20;
        gp.npc[0].worldY = gp.tileSize * 20;


    }
}
