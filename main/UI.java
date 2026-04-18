package main;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.awt.BasicStroke;
import java.io.IOException;
import java.io.InputStream;

import java.text.DecimalFormat;



import object.OBJ_Heart;

import entity.Entity;

public class UI {
    
    GamePanel gp;
    Graphics2D g2;
    KeyHandler keyH;
    Font perfectDOS;
    BufferedImage heartFull, heartHalf, heartNone;
    public boolean messageOn = false;
    public String message = "";
    int messageCounter = 0;
    public boolean gameFinished = false;
    public String currentDialogue = "";

    double playTime;
    DecimalFormat dFormat = new DecimalFormat("#0.00");

    public UI(GamePanel gp, KeyHandler keyH) {
        this.gp = gp;
        this.keyH = keyH;

        InputStream is = getClass().getResourceAsStream("/res/font/Perfect DOS VGA 437.ttf");

        try {
            perfectDOS = Font.createFont(Font.TRUETYPE_FONT, is);
        } catch (FontFormatException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }

        //CREATE HUD OBJECT
        Entity heart = new OBJ_Heart(gp);
        heartFull = heart.image;
        heartHalf = heart.image2;
        heartNone = heart.image3;
        

        

    }

    public void showMessage(String text) {
        message = text;
        messageOn = true;
    }

    public void draw(Graphics2D g2) {
        this.g2 = g2;

        g2.setFont(perfectDOS);
        g2.setColor(Color.white);

        //PLAY STATE
        if(gp.gameState == gp.playState) {
            //Do playstate stuff
            drawPlayerLife();
            showCoordinates();
        }
        //PAUSE STATE
        if(gp.gameState == gp.pauseState) {
            drawPlayerLife();
            drawPauseScreen();
            
        }
        //DIALOGUE STATE
        if(gp.gameState == gp.dialogueState) {
            drawDialogueScreen();
        }
    }

    public void drawPlayerLife() {

        int x = gp.tileSize/2;
        int y = gp.tileSize/2;
        int i = 0;

        //Draw blank heart
        while(i < gp.player.maxLife/2) {
            g2.drawImage(heartNone, x, y, null);
            i++;
            x += gp.tileSize - 3;
        }

        //Reset
        x = gp.tileSize/2;
        y = gp.tileSize/2;
        i = 0;

        //Draw current life
        while(i < gp.player.currentLife) {
            g2.drawImage(heartHalf, x, y, null);
            i++;
            if(i < gp.player.currentLife) {
                g2.drawImage(heartFull, x, y, null);
            }
            i++;
            x += gp.tileSize - 3;
        }
    }

    public void drawPauseScreen() {

        g2.setFont(g2.getFont().deriveFont(Font.PLAIN, 80));
        String text = "PAUSED";
        int x = getXforCenteredText(text);
        int y = gp.screenHeight/2;

        int thickness = 4;

        // Draw outline
        g2.setColor(Color.BLACK);
        g2.drawString(text, x + thickness, y + thickness);
        g2.drawString(text, x - thickness, y + thickness);
        g2.drawString(text, x + thickness, y - thickness);
        g2.drawString(text, x - thickness, y - thickness);

        // Draw main text on top
        g2.setColor(Color.WHITE);
        g2.drawString(text, x, y);
    }

    public void drawDialogueScreen() {

        //WINDOW
        int x = gp.tileSize*2;
        int y = gp.tileSize/2;
        int width = gp.screenWidth - (gp.tileSize*4);
        int height = gp.tileSize*4;


        g2.setFont(g2.getFont().deriveFont(Font.PLAIN, 24));
        drawSubWindow(x, y, width, height);
        x += gp.tileSize;
        y += gp.tileSize;

        for(String line : currentDialogue.split("\n")) {
            g2.drawString(line, x, y);
            y += 40;
        }
    }

    public void drawSubWindow(int x, int y, int width, int height) {

        Color c = new Color(0, 0, 0, 210);
        g2.setColor(c);
        g2.fillRoundRect(x, y, width, height, 35, 35);

        c = new Color(255, 255, 255);
        g2.setColor(c);
        g2.setStroke(new BasicStroke(5));
        g2.drawRoundRect(x + 5, y + 5, width -10, height - 10, 25, 25);

    }

    public int getXforCenteredText(String text) {

        int length = (int)g2.getFontMetrics().getStringBounds(text, g2).getWidth();
        int x = gp.screenWidth/2 - length/2;
        return x;
    }

    public void showCoordinates() {

        g2.setFont(g2.getFont().deriveFont(Font.PLAIN, 24));

        int xCord = gp.player.worldX/gp.tileSize;
        int yCord = gp.player.worldY/gp.tileSize;
        int x = gp.tileSize * (gp.maxScreenCol - 2);

        g2.setColor(Color.WHITE);
        g2.drawString("x:" + String.valueOf(xCord), x, 20);
        g2.drawString("y:" + String.valueOf(yCord), x, 40);


    }
}
