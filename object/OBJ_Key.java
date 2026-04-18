package object;

import main.GamePanel;
import entity.Entity;

public class OBJ_Key extends Entity {
    
    GamePanel gp;

    public OBJ_Key(GamePanel gp) {
        super(gp);

        name = "Key";
        right0 = setup("/res/objects/key.png");

        
    }
    
}
