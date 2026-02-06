package Main;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JPanel;
import entity.Player;
import objects.SuperObject;
import tile.*;
public class Gamepanel extends JPanel implements Runnable{
    //this gamepanel works as a game screen
    // screen settings
    final int originalTileSize = 16;// 16 by 16 tile 
    final int scale = 3;

    public  final int tileSize = originalTileSize * scale;//48 * 48 title
    public final int maxScreenCol = 16;//horizontally 
    public final int maxScreenRow = 12;//vertically
    public final int screenWidth = tileSize * maxScreenCol;//768 pixels
    public final int screenHeight = tileSize * maxScreenRow;//576 pixels

    // wworld map parameters
    public final int maxWorldCol = 50;
    public final int maxWorldRow = 50;
    public final int worldWidth = tileSize * maxScreenCol;
    public final int worldHeight = tileSize * maxScreenRow;


    
    // frame per second or fps
    int FPS = 2000;

    TileManager tileM = new TileManager(this);
    KeyHandler keyH = new KeyHandler();

    Sound music= new Sound();//instanciate sound class
    Sound se = new Sound();

    public UI ui = new UI(this);

    Thread gameThread;
    public CollisionChecker cChecker = new CollisionChecker(this);// instansiate an pass this game panel
    public AssetSetter aSetter = new AssetSetter(this);

    //ENTITY AND OBJECTS
    public Player player = new Player(this, keyH);
    public SuperObject obj[] = new SuperObject[10];/*we use this as array and 10 suggests
    that we can onkly display 10 opjects at the same time that  
    doesn't mean that we can only add 10 object*/


    




    // set players default position
    int playerX = 100;
    int playerY =100;
    int playerSpeed =4;



    public Gamepanel(){
        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        this.setBackground(Color.black);
        this.setDoubleBuffered(true);//if this is true
        //all the drawing from this component will be done in an offscreen painting buffer
        this.addKeyListener(keyH);
        this.setFocusable(true);
    }


    public void setupGame(){
        aSetter.setObject();//calling the setObject of assetsetter class

        playMusic(0); //PLAYUNG BACKGROUND MUSIC
    }


    
    public void startGameThread(){
        gameThread = new Thread(this);
        gameThread.start();//this will automatically start the run method

    }



    @Override
  
 public void run(){
    double drawInterval = 1000000000/FPS;
    double delta =0;
    long lastTime = System.nanoTime();
    long currentTime;
    long timer = 0;
    long drawCount=0;
    while(gameThread != null){
        currentTime = System.nanoTime();

        delta +=(currentTime - lastTime)/ drawInterval;
        timer +=(currentTime- lastTime);
         
        lastTime = currentTime;
        if (delta>=1){
             update();
            repaint();
             delta--;
             drawCount ++;
        }
        if (timer>=1000000000){
            System.out.println("FPS: "+drawCount);
            drawCount=0;
            timer=0;
        }
 
       
    }
 }

    public void update(){
        player.update();
        
    }


    public void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D)g;
       
        //tile
        tileM.draw(g2);

        //object
        for(int i =0; i< obj.length; i++){
            if(obj[i] != null){
                obj[i].draw(g2, this);
            }
        }
         

        //player
        player.draw(g2);

        //UI
        ui.draw(g2);

        g2.dispose();/*dispose of this graphics  context and
        release any system resourfces it is using
        */



    }
    public void playMusic(int i){
        music.setFile(i);
        music.play();
        music.loop();

   
    }

    public void stopMusic(){
        music.stop();
    }

    public void  playSE(int i){
        se.setFile(i);
        se.play();
    }





    
}
