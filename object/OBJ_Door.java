package object;

import java.io.IOException;

import javax.imageio.ImageIO;

import main.GamePanel;
import entity.Entity;

public class OBJ_Door extends Entity {
    
    GamePanel gp;

    public OBJ_Door(GamePanel gp) {
        super(gp);
        name = "Door";
        right0 = setup("/res/objects/door.png");
        collision = true;

        //SET SOLID AREA
        solidArea.x = 0;
        solidArea.y = 16;
        solidArea.width = 48;
        solidArea.height = 32;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
    }

    

    
}
