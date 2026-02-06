package entity;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import Main.*;

public class Player extends Entity{
    Gamepanel gp;
    KeyHandler keyH;

    public final int screenX;//this determines where we draw the character
    public final int screenY;
    public int hasKey =0;


    public Player(Gamepanel gp, KeyHandler keyH2){
        this.gp = gp;
        this.keyH = keyH2;

        screenX = gp.screenWidth/2-(gp.tileSize/2);
        screenY = gp.screenHeight/2-(gp.tileSize/2);//this returns the halfway point of the screen

        solidArea = new Rectangle(8,16,32,32); // instanciate the solidarea

        solidAreaDefaultX = solidArea.x; // cuz we want to change x and y later
        solidAreaDefaultY = solidArea.y;

        setDefaultValues();
        getPlayerImage();
    

    }
  
    public void getPlayerImage(){
        try{
            up1 = ImageIO.read(getClass().getResourceAsStream("/res/boy_up_1.png"));
            up2 = ImageIO.read(getClass().getResourceAsStream("/res/boy_up_2.png"));
            down1 = ImageIO.read(getClass().getResourceAsStream("/res/boy_down_1.png"));
            down2 = ImageIO.read(getClass().getResourceAsStream("/res/boy_down_2.png"));
            left1 = ImageIO.read(getClass().getResourceAsStream("/res/boy_left_1.png"));
            left2 = ImageIO.read(getClass().getResourceAsStream("/res/boy_left_2.png"));
            right1 = ImageIO.read(getClass().getResourceAsStream("/res/boy_right_1.png"));
            right2 = ImageIO.read(getClass().getResourceAsStream("/res/boy_right_2.png"));
        }catch(IOException e){
            e.printStackTrace();
        }
    }



    public void setDefaultValues(){
        worldX = gp.tileSize * 23;//this is the starting position
        worldY = gp.tileSize * 21;
        speed = 4;
        direction="down";
    }

    public void update(){
        if(keyH.downPressed== true || keyH.leftPressed == true || keyH.rightPressed == true ||
             keyH.upPressed == true){
        if(keyH.upPressed == true){
          direction ="up";
           }
        else if (keyH.downPressed == true){
            direction="down";    
        }
        else if(keyH.leftPressed == true){
            direction = "left";
        }
        else if(keyH.rightPressed == true){
            direction="right"; 
        }

        // check if there is any collision
        collisionOn = false;
        gp.cChecker.checkTile(this);// we will pass this player class as the entity
        int objIndex = gp.cChecker.checkObject(this, true);
        pickUpObject(objIndex);

        //if coliision is false, player can miove 
        if(collisionOn == false){
            switch (direction) {
                case "up":
                worldY -= speed ;
                break;
                case "down":
                worldY += speed;
                break;
                case "left":
                worldX -= speed;
                break;
                case "right":
                worldX += speed;
                break;
            }
        }

        spriteCounter++;
        if(spriteCounter > 12){
            if(spriteNum == 1){
                spriteNum = 2;
            }
            else if (spriteNum == 2){
                spriteNum = 1;
            }
            spriteCounter = 0;
        }
        }
        
    }
    public void pickUpObject(int i){
        if (i != 999){
            String objectName = gp.obj[i].name;

            switch (objectName) {
                case "Key":
                    gp.playSE(1); // sound effect for picking key
                    hasKey++;
                    gp.obj[i] = null; 
                    // System.out.println("Keys: " + hasKey);
                    gp.ui.showMessage("You got a key!"); // show message on UI
                    break;
            
                case "Door":
                    if (hasKey > 0){
                        gp.playSE(3); // sound effect for unlocking door
                        gp.obj[i] = null;
                        hasKey--;
                        gp.ui.showMessage("You opened the door!");
                        
                    }
                    else{
                        gp.ui.showMessage("You need a key to open!");
                    } 
            
                    break;
                case "Boots":
                    gp.playSE(2);
                    speed +=2;
                    gp.obj[i] = null;
                    gp.ui.showMessage("Speed up");  
                    break;
                    case "Chest":
                        // gp.ui.showMessage("You win!");
                        gp.ui.gameFinished = true;
                        gp.stopMusic();
                        gp.playSE(4); // fanfare sound
                        break;
            }
            

            
        }
    }

    public void draw(Graphics2D g2){
      
        // g2.setColor(Color.white);
        // g2.fillRect(x,y, gp.tileSize, gp.tileSize); \

        BufferedImage image = null;

        switch(direction){
            case "up":
                if (spriteNum == 1){
                    image = up1;
                }
                if (spriteNum ==2){
                    image = up2;
                }
                break;
            case "down":
                if (spriteNum == 1){
                    image = down1;
                }
                if (spriteNum ==2){
                    image = down2;
                }
                break;
            case "left":
                if (spriteNum == 1){
                    image = left1;
                }
                if (spriteNum ==2){
                    image = left2;
                }
                break;
            case "right":
                if (spriteNum == 1){
                    image = right1;
                }
                if (spriteNum ==2){
                    image = right2;
                }
                break;
                
            
        }
        g2.drawImage(image, screenX,screenY,gp.tileSize,gp.tileSize,null);
        // image observer

        // collision herne way 
        // g2.drawRect(screenX + solidArea.x, screenY + solidArea.y, solidArea.width, solidArea.height );

    }

}
