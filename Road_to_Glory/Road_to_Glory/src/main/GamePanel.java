package main;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JPanel;

import Tile.TileManager;
import entity.Player;
import object.SuperObject;

// JPanel class used to group & organize component inside a window
@SuppressWarnings("serial")
public class GamePanel extends JPanel implements Runnable {
	
	//Screen Settings
	final int originalTileSize = 16; // 16x16 tile the size of the player character and NPCs
	final int scale = 3;  // to scale up the 16 pixel character to be able to be seen on the monitor
	
	public final int tileSize = originalTileSize * scale; // 48x48 tile
	//Screen Size
	public final int maxScreenCol = 16;
	public final int maxScreenRow = 12;
	public final int screenWidth = tileSize * maxScreenCol; // 768 pixels
	public final int screenHeight = tileSize * maxScreenRow; // 576 pixels
	
	//world settings
	public final int maxWorldCol=50;
	public final int maxWorldRow=50;
	public final int worldWidth=tileSize*maxWorldCol;
	public final int worldHight=tileSize*maxWorldRow;
	
	//FBS
	int FBS = 60;
	TileManager tileM= new TileManager(this);
	KeyHandler keyH = new KeyHandler();
	Sound music = new Sound();
	Sound se = new Sound();
	public CollisionChecker cChecker= new CollisionChecker(this);
	public AssetSetter aSetter = new AssetSetter (this);
	public UI ui = new UI(this);
	//entity and object
	public Player player = new Player(this , keyH);
	public SuperObject obj[] =new SuperObject[10]; // slots of objects
	Thread gameThread; // to apply the concept of FBS in the game

	
	//set Player's default position
	int playerX = 100;							// delete this Marco  
	int playerY = 100;
	int playerSpeed = 4;
	
	public GamePanel () {
		
		this.setPreferredSize(new Dimension(screenWidth, screenHeight)); // set the size of JPanel class
		this.setBackground(Color.black);
		this.setDoubleBuffered(true); // Enabling this can improve game's rendering performance
		this.addKeyListener(keyH);
		this.setFocusable(true); // GamePanel focus to get key input
		
	}
public void setupGame() {
	// to add other setup stuff in the future
	aSetter.setObject();
	// play background music
	playMusic(0);
}
	public void startGameThread() {
		
		// to instantiate a Thread
		gameThread = new Thread(this); // Pass GamePanel class to Thread constructor
		gameThread.start(); // this will automatically call run method
	}
	
	// RUN method with sleep method
//	@Override
//	public void run() {  // we will create a Game loop which is the core of our Game
//		
//		double drawInterval = 1e9/FBS; // Every 0.01666 sec. = 1 FBS
//		double nextDrawTime = System.nanoTime() + drawInterval;
//		
//		while (gameThread != null) {
//			
//			// 1.UPDATE: update information such as character positions
//			update();
//			
//			// 2.Draw: draw the screen with the updated information
//			repaint(); // This is how to call the paintComponent method
//			
//			try {
//				double remainingTime = nextDrawTime - System.nanoTime();
//				remainingTime /= 1e6; // sleep method accepts time in millisecond
//				
//				if (remainingTime < 0) {
//					remainingTime = 0;
//				}
//				
//				Thread.sleep((long) remainingTime);
//				
//				nextDrawTime += drawInterval;
//				
//			} catch (InterruptedException e) {
//
//				e.printStackTrace();
//			}
//			
//		}
//		
//	}
	
	// Run method but with delta method rather than sleep method
	/*
	 */
	@Override
	public void run() {
		
		double drawInterval = 1e9 / FBS;
		double delta = 0;
		long lastTime = System.nanoTime();
		long currentTime;
		long timer = 0;
		int drawCount = 0;
		
		while (gameThread != null) {
			
			currentTime = System.nanoTime();
			
			delta += (currentTime - lastTime) / drawInterval;
			timer += (currentTime - lastTime);
			lastTime = currentTime;
			
			if (delta >= 1) {
				update();
				repaint();
				delta--;
				drawCount++;
			}
			
			if (timer >= 1e9) {
				System.out.println("FBS: " + drawCount);
				timer = 0;
				drawCount = 0;
			}
		}
	}
	
	public void update() {
		
		player.update();
	}
	
	public void paintComponent(Graphics g) { // this is a built-in function
		
		// Graphics class has many functions to draw objects on the screen
		
		super.paintComponent(g); // Clear the screen first
		
		Graphics2D g2 = (Graphics2D) g; // (Down Casting) Graphics2D extends Graphics
		//TILE
		// iam watching u  Marco 
		// then iam wating for you mazen
		tileM.draw(g2);
		//OBJECT
		for(int i=0 ;i<obj.length;i++){ // in line 43
			if(obj[i]!=null) {// check if the slot is not empty to avoid NullPointer error
				obj[i].draw(g2,this);
			}
		}
		//PLAYER
		player.draw(g2);
		// UI
		ui.draw(g2);
		g2.dispose(); // good for memory (dispose of this graphics context)
		
	}
 public void playMusic(int i) {
	 music.setFile(i);
	 music.play();
	 music.loop();
 }
 public void stopMusic() {
	 music.stop();
 }
 public void playSE(int i) {
	 se.setFile(i);
	 se.play();
 }
}
