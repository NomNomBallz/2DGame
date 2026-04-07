package entity;
import java.awt.image.BufferedImage;
import java.awt.Rectangle;
import java.util.HashMap;

public class Entity {
    
    public int worldX, worldY;
    public int speed;

    public BufferedImage right0, right1, right2, right3, right4, left0, left1, left2, left3, left4, backRight0, backRight1, backRight2, backRight3, backRight4, backLeft0, backLeft1, backLeft2, backLeft3, backLeft4 ;
    public String directionX, directionY, lastDirectionX, lastDirectionY;

    public int spriteCounter = 0;
    public int spriteNum = 1;
    public double ratio = 0.8; //hypothenous ratio when moving diagonally;
    public Rectangle solidArea;
    public int solidAreaDefaultX, solidAreaDefaultY;


    public boolean collisionOn = false;
}
