package food_stacking;

import java.awt.Graphics;
import java.awt.Image;

public class FallingItem // Represents an ingredient or “hazard” that falls from the top of the screen
{
    private String type;
    private int x;
    private int y;
    private int speed;
    private int column;
    private int columnWidth;
    private Image image;

    public FallingItem(String type, int column, int speed, int columnWidth) {
        this.type = type;
        this.column = column;
        this.speed = speed;
        x = column * columnWidth;
        y = 0;
    }

    public void fall() {
        y += speed;
    }

    public void draw(Graphics g) {
        g.drawImage(image, x, y, null);
    }

    public String getType() {
        return type;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setY(int newY) {
        y = newY;
    }
}
