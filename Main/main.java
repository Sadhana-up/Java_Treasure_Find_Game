package Main;


import javax.swing.JFrame;

public class main {
    public static void main(String[] args) {
        JFrame window = new JFrame();//to create a window frame in java
        //lets user properly close the window when cross is clicked
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setResizable(false);//can't resize now
        window.setTitle("2D Adventure");
     
        Gamepanel gamePanel = new Gamepanel();
        window.add(gamePanel);
        window.pack();/*causes the window to be sized to fit the preffered 
        size and layout of its subcomponent ie game opanel*/

        // the window will be displayed in the center
        window.setLocationRelativeTo(null);
        window.setVisible(true);
        gamePanel.setupGame();//running / callling before the game starts
  
        gamePanel.startGameThread();
       




    }
    
}