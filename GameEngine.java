
import java.util.ArrayList;

import food_stacking.FallingItem;

public class GameEngine{
        
    private ArrayList<FallingItem> Items;
    private Player player;
    private BurgerStack Burger;

    private int level;
    private int speed;
    private int Score;
    private int highScore =0;
    private boolean gameOver;
    private boolean won;

    private String[] recipe;
<<<<<<< HEAD
    private int numFoodfill;

    private int currentIndex;
    
=======
    private int currentIndex;
    private int numColumns;
>>>>>>> 20dc2a4e69ec25c897dc8db730de37c5efbcac9f
    private GamePanel UI;
    private boolean finishedone;
    private String[] allItems = {"topBun", "patty", "cheese", "lettuce", "tomato", "bottomBun"};
	private String[] ingredients = {"patty", "cheese", "lettuce", "tomato"};
    
    private int gamewidth;
    private int columnWidth;
    private int numColumns;

public GameEngine(int level, int character){
	Items = new ArrayList<>();
	player = new Player(0); 
	Score = 0;
    this.level = level;
	gameOver = false;
    won = false;
    finishedone = false;

	Burger = new BurgerStack();

	UI = new GamePanel(400,100);
	if (level == 1)
		numColumns = 4;
	else{
		numColumns = 6;}
    speed = level * 5;
    currentIndex = 0;
    gamewidth = 400;
    UI = new GamePanel(gamewidth, 100);
    columnWidth = gamewidth/numColumns;
    numFoodfill = 4 + level;
}

public int getColumnWidth(){
    return columnWidth;
}
public int getGameWidth(){
    return gamewidth;
}
public int getHighScore(){
    return highScore;
}
public int getSpeed(){
    return speed;
}
public GamePanel getUI(){
    return UI;
}

public void startGame(){
	gameOver = false;
	won = false;
    generateRecipe(numFoodfill);
    return;
}
public void updateGame(){

	if(gameOver){
		return;
	}
    int spawnnumb;
    if( level<3){
        spawnnumb = level;
    }
    else{
        spawnnumb = 3;
    }
    for(int i = 0; i<spawnnumb; i++){
        spawnItem();}

    for(FallingItem i: Items){
        i.setY(i.getY() + speed);	//change with speed
    }
    
	if(checkCollisions()){
		Score += 50;
	}
	if(finished()){
        Score += 500;
        Burger.clear();
        generateRecipe(numFoodfill);// do this for different leves
        finishedone = true; 
	
    }
    tooMuchFood();
    checkWin();
    removeMissedItems();
    UI.repaint(); 

    Boolean points = finished();
    if(points){
        Score += 100;
    }
}

public void resetGame()
{
	if(Score>highScore){
        highScore = Score;
    }    Score = 0;
	level = 1;
	currentIndex = 0;
	
	gameOver = false;
	won = false;
	Items.clear();
	Burger.clear();
	player.resetPlayer();
}

public void generateRecipe(int length)
{
	String recipe[] = new String[length];
	recipe[0] = "topBun";
	recipe[length - 1] = "bottomBun";

	for (int i = 1; i < length - 1; i++)
	{
		int rand = (int) (Math.random() * ingredients.length);
		recipe[i] = ingredients[rand];
	}
	
	currentIndex = 0;
}

public void spawnItem()
{
<<<<<<< HEAD
	int column = (int) (Math.random() * numColumns); //changed so column starts at 0;
=======
	int column = (int) (Math.random() * numColumns);
>>>>>>> 20dc2a4e69ec25c897dc8db730de37c5efbcac9f
	String type = "";
    double rand = Math.random();

    if   (rand < 0.6)
        type = recipe[currentIndex];
    else if (rand < 0.85)
    {
        int index = (int) (Math.random() * (allItems.length));
        type = allItems[index];	
    }
    else
        type = "X";

    FallingItem food = new FallingItem(type, column, speed, columnWidth);
        Items.add(food);
}

public boolean checkCollisions(){
	for(int i = Items.size()-1; i>=0; i--){
        FallingItem food = Items.get(i);
        if(food.getY()<20&&food.getY()>2&&player.getColumn() == food.getColumn()){
            Items.remove(i);
            return handleCollide(food);

        }
    }
    return false;
}
public boolean handleCollide(FallingItem f){
    if(f.getType().equals("X")){
        Burger.popIngredient();
        if(currentIndex>0){
            currentIndex --;
        }
        return false;
    	
    }

    else{
        Burger.pushIngredient(f.getType());
        currentIndex ++;
        return true;
    }
}
public void tooMuchFood(){
	if(Burger.size()>20){
		while(!Burger.isEmpty()){
			Burger.popIngredient();//maybe change to imediately lose
		}
    }
}
public boolean finished(){
    return Burger.matchesOrder(recipe);
}
public void increaseDifficulty() {
    level ++;
}//do this if we have time later

public void removeMissedItems(){
	for (int i = Items.size() -1; i>=0; i --){
		if(Items.get(i).getY()>UI.getHeight()){
			Items.remove(i);
		}
	}
}
public void checkWin(){
	if( level == 1&& Score > 600&&finishedone){
		System.out.println("h");
        gameOver = true;
    }
	if(level == 2 && Score>800&&finishedone){
		gameOver = true;
        System.out.println("yay you finished this");
}
}

}






