package food_stacking;


import javafx.scene.layout.Pane;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;


import javafx.animation.AnimationTimer;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;


public class GamePanel extends Pane {
   private Canvas canvas;
   private GraphicsContext gc;
   private GameEngine game;
   int screenWidth, screenHeight;


   // true = menu screen, false = game screen
   private boolean onHome = true;


   // play choices
   private int level = 1;
   private int character = 1;


   public GamePanel(int width, int height) {
       screenWidth = width;
       screenHeight = height;
      
       // the drawing tool
       canvas = new Canvas(screenWidth, screenHeight);
       gc = canvas.getGraphicsContext2D();
       // adds the canvas to screen
       getChildren().add(canvas);
       // allows keyboard input
       setFocusTraversable(true);
       setOnKeyPressed( e-> {
           // MENU
           if (onHome) {


               //lvl
               if (e.getCode() == KeyCode.DIGIT1) level = 1;
               if (e.getCode() == KeyCode.DIGIT2) level = 2;


               //char
               if (e.getCode() == KeyCode.C) character = 1;
               if (e.getCode() == KeyCode.L) character = 2;
               if (e.getCode() == KeyCode.G) character = 3;


               // start game
               if (e.getCode() == KeyCode.ENTER) {
                   game = new GameEngine(level, character);
                   onHome = false;
               }
           }


           // GAME
           else {
               if (e.getCode() == KeyCode.LEFT) {
                   game.getPlayer().moveLeft();
               }


               if (e.getCode() == KeyCode.RIGHT) {
                   game.getPlayer().moveRight();
               }
           }
       });


       startLoop();
}


@Override
public void handle(long now) { //loops teh game over and over again, overrides animationtimer method
   update();
   draw();  
}


private void update() {
   // only updates game when game is running
   if (!onHome) {
       game.updateGame();
   }
}


private void draw() {


   //-----------menu screen-----------
   if (onHome) {


       // background stuff
       gc.setFill(Color.BEIGE);
       gc.fillRect(0, 0, screenWidth, screenHeight);


       // title
       gc.setFill(Color.BLACK);
       gc.setFont(new Font(40));
       gc.fillText("Food Stacking", 210, 110);


       // instructions
       gc.setFont(new Font(20));
       gc.fillText("Press 1 or 2 for Level", 200, 200);
       gc.fillText("Press C / L / G for Character", 200, 250);


       gc.fillText("Level: " + level, 200, 300);
       gc.fillText("Character: " + character, 200, 330);
       gc.fillText("Press ENTER to Start", 200, 400);
   }


   //----------game screen----------
   else {


       // clears the screen
       gc.setFill(Color.LIGHTBLUE);
       gc.fillRect(0, 0, screenWidth, screenHeight);


       // Draw everything from GameEngine
       game.draw(gc);
   }
}
}



