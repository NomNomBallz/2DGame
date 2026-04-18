package main;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyHandler implements KeyListener{

    GamePanel gp;
    public boolean upPressed, downPressed, leftPressed, rightPressed, interactPressed, nextDialoguePressed;
    
    //DEBUG
    public boolean checkDrawTime = false;
    public boolean checkPlayTime = false;

    public boolean checkSolidArea = false;
    public boolean checkInteractArea = false;
    
    public KeyHandler(GamePanel gp) {
        this.gp = gp;
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        
        int code = e.getKeyCode(); //get key that is pressed

        //PLAY STATE
        if(gp.gameState == gp.playState){

            if(code == KeyEvent.VK_W) {
            upPressed = true;
            }
            if(code == KeyEvent.VK_S) {
                downPressed = true;
            }
            if(code == KeyEvent.VK_A) {
                leftPressed = true;
            }
            if(code == KeyEvent.VK_D) {
                rightPressed = true; 
            }
            if(code == KeyEvent.VK_E) {
                interactPressed = true;
            }
            if(code == KeyEvent.VK_ESCAPE) {
                gp.gameState = gp.pauseState;
 
            }

            //DEBUG
            if(code == KeyEvent.VK_T) {
                checkDrawTime = !checkDrawTime;
                checkPlayTime = !checkPlayTime;
            }
            if(code == KeyEvent.VK_H) {
                checkSolidArea = !checkSolidArea;
                checkInteractArea = !checkInteractArea;
            }

        }

        //PAUSE STATE
        else if(gp.gameState == gp.pauseState) {
            if(code == KeyEvent.VK_ESCAPE) {
                gp.gameState = gp.playState;
 
            }
        }

        //DIALOGUE STATE
        else if(gp.gameState == gp.dialogueState) {
            if(code == KeyEvent.VK_ESCAPE) {
                gp.gameState = gp.playState;
                System.out.println("ESC pressed");

            }
            if(code == KeyEvent.VK_E) {
                nextDialoguePressed = true;
                System.out.println("next dialogue pressed");
            }
            
        }

        
    }


    @Override
    public void keyReleased(KeyEvent e) {
        
        int code = e.getKeyCode();

        if(code == KeyEvent.VK_W) {
            upPressed = false;
        }

        if(code == KeyEvent.VK_S) {
            downPressed = false;
        }

        if(code == KeyEvent.VK_A) {
            leftPressed = false;
        }

        if(code == KeyEvent.VK_D) {
            rightPressed = false;
            
        }

        if(code == KeyEvent.VK_E) {
            interactPressed = false;
            
        }
    }
}
