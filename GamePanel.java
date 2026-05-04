package food_stacking;

import javafx.scene.layout.Pane;

import javax.swing.plaf.PanelUI;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;

public class GamePanel extends PanelUI {
    private Canvas canvas;
    private GraphicContext ahhh;
    private GameEngine game;
    int screenWidth, screenHeight;

    private boolean homepage = true;

    public GamePanel(int width, int height) {
        screenWidth = width;
        screenHeight = height;
    }

    canvas=new Canvas(screenWidth,screenHeight);

    game=new GameEngine(1)

    setOnKeyPressed(e->

    { // input from keyboard
	//MENU 
            if (onHome) {
			if (e.getCode() == KeyCode.DIGIT1) //lvl
				level = 1;
			if (e.getCode() == KeyCode.DIGIT2) 
				level = 2;

			if (e.getCode() == KeyCode.A) //char
				character = 1;
			if (e.getCode() == KeyCode.S) 
				character = 2;
			if (e.getCode() == KeyCode.D) 
				character = 3;

			if (e.getCode() == KeyCode.ENTER) 
				character = 3;
}

paintComponent(Graphics g)  //draw player, items, and burger stack

keyPressed(KeyEvent e)  //detect arrow key presses

keyReleased(KeyEvent e) // detect key releases
// r = right , l = left;

keyTyped(KeyEvent e)

public int getheight(){
    return 1; //pls fix
}
public int getWidth(){
    return 1; //pls fix
}
}
