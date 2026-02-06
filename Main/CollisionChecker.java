package Main;

import entity.Entity;

public class CollisionChecker {
    Gamepanel gp;
    public CollisionChecker(Gamepanel gp){
        this.gp = gp;
    }
    public void checkTile(Entity entity){
        /*we are using entity instead of player cuz we will check coliiision of 
        not only the player but also the monster later  */
        
        int entityLeftWorldX = entity.worldX + entity.solidArea.x;
        int entityRightWorldX = entity.worldX + entity.solidArea.x + entity.solidArea.width;
        int entityTopWorldY = entity.worldY + entity.solidArea.y;
        int entityBottomWorldY =entity.worldY + entity.solidArea.y + entity.solidArea.height;
        //this will help to find the row and column number

        int entityLeftCol = entityLeftWorldX/gp.tileSize;
        int entityRightCol =  entityRightWorldX/gp.tileSize;
        int entityTopRow =     entityTopWorldY/gp.tileSize;
        int entityBottomRow = entityBottomWorldY/gp.tileSize;

        int tileNum1, tileNum2;

        switch(entity.direction){
            case "up":
                entityTopRow = (entityTopWorldY-entity.speed)/gp.tileSize;
                //we are trying to predict where the player postion wil be after the speed
                tileNum1 = gp.tileM.mapTileNum[entityLeftCol][entityTopRow];
                tileNum2 = gp.tileM.mapTileNum[entityRightCol][entityTopRow];
                if (gp.tileM.tile[tileNum1].collision == true || gp.tileM.tile[tileNum2].collision == true ){
                    entity.collisionOn = true;
                }

                
                break;

            case "down":

            entityBottomRow = (entityBottomWorldY+entity.speed)/gp.tileSize;
                //we are trying to predict where the player postion wil be after the speed
                tileNum1 = gp.tileM.mapTileNum[entityLeftCol][entityBottomRow];
                tileNum2 = gp.tileM.mapTileNum[entityRightCol][entityBottomRow];
                if (gp.tileM.tile[tileNum1].collision == true || gp.tileM.tile[tileNum2].collision == true ){
                    entity.collisionOn = true;}
                break;

            case "left":
                entityLeftCol = (entityLeftWorldX-entity.speed)/gp.tileSize;
                //we are trying to predict where the player postion wil be after the speed
                tileNum1 = gp.tileM.mapTileNum[entityLeftCol][entityTopRow];
                tileNum2 = gp.tileM.mapTileNum[entityLeftCol][entityBottomRow];
                if (gp.tileM.tile[tileNum1].collision == true || gp.tileM.tile[tileNum2].collision == true ){
                    entity.collisionOn = true;}
                break;

            case "right":
                entityRightCol = (entityRightWorldX+entity.speed)/gp.tileSize;
                //we are trying to predict where the player postion wil be after the speed
                tileNum1 = gp.tileM.mapTileNum[entityRightCol][entityTopRow];
                tileNum2 = gp.tileM.mapTileNum[entityRightCol][entityBottomRow];
                if (gp.tileM.tile[tileNum1].collision == true || gp.tileM.tile[tileNum2].collision == true ){
                    entity.collisionOn = true;}
                break;

        }


    }
    public int checkObject(Entity entity, boolean player){
        int index = 999; // IF PLAYER I SHITTING ANY OBJECT, THIS INDEX WILL TELL US WHICH OBJECT IT IS

        for(int i = 0; i < gp.obj.length; i++){
            if(gp.obj[i] != null){
                // get entity solid area position
                entity.solidArea.x = entity.worldX + entity.solidArea.x;
                entity.solidArea.y = entity.worldY + entity.solidArea.y;

                // get the object solid area position
                gp.obj[i].solidArea.x = gp.obj[i].worldX + gp.obj[i].solidArea.x;
                gp.obj[i].solidArea.y = gp.obj[i].worldY + gp.obj[i].solidArea.y;

                switch(entity.direction){
                    case "up":
                    entity.solidArea.y -= entity.speed;
                    break;
                    case "down":
                    entity.solidArea.y += entity.speed;
                    break;
                    case "left":
                    entity.solidArea.x -= entity.speed;
                    break;
                    case "right":
                    entity.solidArea.x += entity.speed;
                    break;
                }

                if(entity.solidArea.intersects(gp.obj[i].solidArea)){ //check two tiles for each direction
                    if(gp.obj[i].collision == true){
                        entity.collisionOn = true;
                    }
                    if(player == true){
                        index = i;
                    }
                }

                // reset solid area position
                entity.solidArea.x = entity.solidAreaDefaultX;
                entity.solidArea.y = entity.solidAreaDefaultY;
                gp.obj[i].solidArea.x = gp.obj[i].solidAreaDefaultX;
                gp.obj[i].solidArea.y = gp.obj[i].solidAreaDefaultY;

            }
        }
        return index;
    }
}
