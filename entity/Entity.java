package entity;

import java.awt.Rectangle;
import java.awt.image.BufferedImage;

public class Entity {
    public int worldX,worldY;
    public int speed;
    // we use this ti store our images
    public BufferedImage up1, up2, down1, down2,left1, left2, right1, right2 ;
    public String direction;
    
    public int spriteCounter = 0;
    public int spriteNum = 1;

    public Rectangle solidArea;/*this helps to create a invisble rectangle with x, y ,width, eight 
    which we will use in the collision part*/
    
    public int  solidAreaDefaultX, solidAreaDefaultY;/*we will use this to store the default x and y of the solid area*/


    public boolean collisionOn = false;


    
}
