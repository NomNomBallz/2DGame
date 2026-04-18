package object;

import java.io.IOException;

import javax.imageio.ImageIO;

import main.GamePanel;
import entity.Entity;

public class OBJ_Boots extends Entity{
    
    GamePanel gp;

    public OBJ_Boots(GamePanel gp) {
        super(gp);
        name = "Boots";
        right0 = setup("/res/object/OBJ_Boots.java");
        
    }
}
