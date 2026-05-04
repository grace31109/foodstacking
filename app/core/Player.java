package food_stacking;

import javafx.scene.canvas.GraphicsContext; // drawing tool
import javafx.scene.image.Image;

public class Player { // Represents the player character and handles movement
    private int column;

    private int playerWidth = 70;
    private int playerHeight = 70;
    private int x;
    private int speed;
    private int columnWidth;
    private int screenWidth;
    private int character;
    private Image playerImage;

    public Player (int Character, int collumn, int columnWidth, int speed, int screenwidth) {
        column = collumn;
        this.columnWidth = columnWidth;
        x = 0;
        this.speed = speed;
        this.screenWidth = screenwidth;
        character = Character;
	    playerImage = new Image("image/whateverthenameoftheimageis");
    }

    public void resetPlayer() {
        x = 0;
        column = 0;
    }

    public void moveLeft() {
        x -= speed;
        if (x < 0) { // don’t go off screen
            x = 0;
        }
        column = (int) x/columnWidth;
    }
    public int getColumn(){
        return (int) x/columnWidth;
    }

    public void moveRight() {
        x += speed;
        if (x > screenWidth - playerWidth) { // so it don't go off screen on right side
            x = screenWidth - playerWidth;
        }
        column = (int) x/columnWidth;

    }

    public void draw(Graphics g) {
        g.drawImage(playerImage, x, 0, playerWidth, playerHeight);//what is gc?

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
