package food_stacking;

import javafx.scene.canvas.GraphicsContext; // drawing tool
import javafx.scene.image.Image;

public class Player { // Represents the player character and handles movement
    private int x;

    private double playerWidth = 70;
    private double playerHeight = 70;

    private int speed;

    private Image playerImage;

    public Player ( int x) {
        this.x = x;
        this.speed = 25;
	
	    Image newImage = new Image("image/whateverthenameoftheimageis");
    }

    public void resetPlayer() {
        // pls do
    }

    public void moveLeft() {
        x -= speed;
        if (x < 0) { // don’t go off screen
            x = 0;
        }
    }

    public void moveRight() {
        x += speed;
        if (x > screenWidth - playerWidth) { // so it don't go off screen on right side
            x = screenWidth - playerWidth;
        }

    }

    public void draw(Graphics g) {
        gc.drawImage(playerImage, x, y, width, height);

    }

    public int getX() {
        return x;
    }

    public double getWidth() {
        return playerWidth;
    }

    public double getHeight() {
        return playerHeight;
    }

}
