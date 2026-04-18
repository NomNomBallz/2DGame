package object;

import java.io.IOException;

import javax.imageio.ImageIO;

import main.GamePanel;
import entity.Entity;

public class OBJ_Heart extends Entity {
    
    GamePanel gp;

    public OBJ_Heart(GamePanel gp) {

        super(gp);

        name = "Heart";
        image = setup("/res/objects/heart-full.png");
        image2 = setup("/res/objects/heart-half.png");
        image3 = setup("/res/objects/heart-none.png");

    }
}
