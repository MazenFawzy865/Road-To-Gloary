package entity;

import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import main.GamePanel;
import main.KeyHandler;

public class Player extends Entity {
	
	GamePanel gp;
	KeyHandler KeyH;
	public final int screenX;
	public final int screenY;
	 public int hasKey=0;
	
	
	public Player (GamePanel gp , KeyHandler KeyH)  {
		
		this.gp=gp;
		this.KeyH=KeyH;
		screenX=gp.screenWidth/2-(gp.tileSize/2);
		screenY=gp.screenHeight/2-(gp.tileSize/2);
		solidArea =new Rectangle(8,16,32,32);
		solidAreaDefaultX= solidArea.x;
		solidAreaDefaultY =solidArea.y;
		setDefaultValues();
		getPlayerImage();
		
		
	}
	
	public void setDefaultValues() {
	
		worldX = gp.tileSize*23;
		worldY = gp.tileSize*21;
	  speed = 4;
	  direction = "down";   // any direction  
	}
	
	public void getPlayerImage () {
		
		try {
			
		    up1 = ImageIO.read(getClass().getResourceAsStream("/player/boy_up_1.png"));
		    up2 = ImageIO.read(getClass().getResourceAsStream("/player/boy_up_2.png"));
		    down1 = ImageIO.read(getClass().getResourceAsStream("/player/boy_down_1.png"));
		    down2 = ImageIO.read(getClass().getResourceAsStream("/player/boy_down_2.png"));
		    right1 = ImageIO.read(getClass().getResourceAsStream("/player/boy_right_1.png"));
		    right2 = ImageIO.read(getClass().getResourceAsStream("/player/boy_right_2.png"));
		    left1 = ImageIO.read(getClass().getResourceAsStream("/player/boy_left_1.png"));
		    left2 = ImageIO.read(getClass().getResourceAsStream("/player/boy_left_2.png"));
			
			
		} catch (IOException e) {
			 e.printStackTrace(); 
		}
	}
	
	public void update () {
		
		if (KeyH.upPressed == true || KeyH.downPressed == true
				||KeyH.leftPressed == true || KeyH.rightPressed == true)    // this condition to stop the moving animation while not pressing any key
	 {
			if(KeyH.upPressed == true) {
				direction ="up";
				
			}
			else if (KeyH.downPressed == true) {
				direction ="down";
				
			}
			else if (KeyH.leftPressed == true) {
				direction ="left";
				
			}
			else if (KeyH.rightPressed == true) {
				direction ="right";
				
			}
			//check tile collision
			collisionOn=false;
			gp.cChecker.checkTile(this);
			
			//check object collision
			
		
		int objIndex =gp.cChecker.checkObject(this, true);
			pickUpObject(objIndex);
			//if collision is false , player can move
			if (collisionOn==false) {
				switch(direction) {
				case"up": worldY -= speed; break;
				case"down": worldY += speed; break;
				case"right": worldX  += speed; break;
				case"left":worldX -= speed; break;
				
				}
			}
			
			spriteCounter++;		// This update method is called 60 time per sec (becuse it's inside the game loop) so in every frame  
		 if(spriteCounter > 12 )    // update() will be called and increase the spriteCounter	by 1 and when it hits 12 it changes the sprite 1 --> 2 or 2 --> 1 
		  {							// (player image changes in every 12 frames and will draw it on screen making the movement annimation)
				if(spriteNum == 1 ) {
					spriteNum = 2;
				}
				else if (spriteNum == 2 ) {
					spriteNum = 1;
				}
				spriteCounter = 0 ;
		   
		  }
	   }
	}
	
	public void pickUpObject(int i) {
		if(i!=999) {
			String objectName =gp.obj[i].name;
			switch(objectName) {
			case"Key"->{
				gp.playSE(1);
				hasKey++;
				gp.obj[i]= null;
				System.out.println("Key:"+hasKey);
				gp.ui.showMessage("أحلى مفتاح على أحلى لاعب");
			}
			case "Door" ->{
				if(hasKey>0) {
					gp.obj[i]=null;
					hasKey--;
					gp.playSE(3);
gp.ui.showMessage("خش برجلك اليمين");
				
				
				System.out.println("Key:"+hasKey);}
			else {
				gp.ui.showMessage("المفايتح ينجم");

			}}
			case "Boots" ->{
				gp.playSE(2);
				speed+=2;
				gp.obj[i]=null;
				gp.ui.showMessage("امسكوا الحصااااان");

			}
			case "Chest" ->{
				gp.ui.gameFinished =true;
				gp.stopMusic();
				gp.playSE(4);
			}
			}
		}
	}
	public void draw (Graphics2D g2) {
		// g2.setColor(Color.white); // Set drawing color for objects g2.fillRect(x, y,
		// gp.tileSize, gp.tileSize); // Draw a rectangle and fill it with a specified  color
		 
		 
		
		BufferedImage image = null;
		
		switch (direction) {
		case "up":
			if(spriteNum ==1 ) {
				image = up1;
			}
			if(spriteNum ==2 ) {
				image = up2;
			}
			break;
			
		case "down":
			if(spriteNum == 1 ) {
				image = down1;
			}
			if(spriteNum == 2 ) {
				image = down2;
			}
			break;
			
		case "left":
			if(spriteNum == 1 ) {
				image = left1;
			}
			if(spriteNum == 2 ) {
				image = left2;
			}
			break;
			
		case "right":
			if(spriteNum == 1 ) {
				image = right1;
			}
			if(spriteNum == 2 ) {
				image = right2;
			}
			break;
			
		}
		g2.drawImage( image, screenX, screenY, gp.tileSize, gp.tileSize, null);  // drawImage() : draw an image on Screen
	}																 // null :	called ImageObserver					
}









