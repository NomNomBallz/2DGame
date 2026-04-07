package entity;
import java.awt.image.BufferedImage;
import java.awt.Rectangle;

public class Entity {
    
    public int worldX, worldY;
    public int speed;

    public BufferedImage right1, right2, right3, right4, rightidle, left1, left2, left3, left4, leftidle, backRight1, backRight2, backRight3, backRight4, backLeft1, backLeft2, backLeft3, backLeft4 ;
    public String direction;

    public int spriteCounter = 0;
    public int spriteNum = 1;
    public Rectangle solidArea;
    public int solidAreaDefaultX, solidAreaDefaultY;

    public boolean collisionOn = false;
}
