package food_stacking;
import java.util.ArrayList;
import java.util.Stack;

public class GameEngine{
        
    private ArrayList<FallingItem> Items;
    private Player player;
    private BurgerStack Burger;
    private int level;
    private int Score;
    private boolean gameOver;
    private boolean won;
    private String[] recipe;
    private int currentIndex;// what is this?
    private int numColumns;
    private GamePanel UI;
    private boolean finishedone;
    private String[] allItems = {"topBun", "patty", "cheese", "lettuce", "tomato", "X", "bottomBun"};
	private String[] ingredients = {"patty", "cheese", "lettuce", "tomato"};

public GameEngine(int level, int character){
	Items = new ArrayList<>();
	player = new Player(0); 
	Score = 0;
	gameOver = false;
	Burger = new BurgerStack();
	UI = new GamePanel(400,100);
	if (level == 1)
		numColumns = 4;
	else{
		numColumns = 6;}
    currentIndex = 0;
    won = false;
    finishedone = false;
    UI = new GamePanel(400, 100);
}

public void heh(){
    return;
}
public void startGame(){
	gameOver = false;
	won = false;
    return;
}
public void updateGame(){

	if(gameOver){
		return;
	}
    spawnItem();
	if(checkCollisions()){
		Score += 50;
	}
	if(finished()){
        Score += 500;
        Burger.clear();
        generateRecipe(5);// do this for different leves
        finishedone = true; 
	
    }
    for(fallingItem i: Items){
        i.setY(i.getY + 5);	
    }
    tooMuchFood();
    checkWin();
    removeMissedItems();
    gamePanel.repaint(); 

    Boolean points = checkCollisions();
    if(points){
        Score += 100;
    }
}

public void resetGame()
{
	Score = 0;
	level = 1;
	currentIndex = 0;
	
	gameOver = false;
	won = false;
	Items.clear();
	Burger.();
	player.resetPlayer();
}

public void generateRecipe(int length)
{
	String recipe[] = new String[length];
	recipe[0] = “topBun”;
	recipe[length - 1] = “bottomBun”;

	for (int i = 1; i < length - 1; i++)
	{
		int rand = (int) (Math.random() * ingredients.length);
		recipe[i] = ingredients[rand];
	}
	
	currentIndex = 0;
}

public void spawnItem()
{
	int column = (int) (Math.random() * numColumns) + 1;
	String type = "";
    double rand = Math.random();

    if   (rand < 0.6)
        type = recipe[currentIndex];
    else if (rand < 0.85)
    {
        int index = (int) (Math.random() * (allItems.length - 1));
        type = allItems[index];	
    }
    else
        type = "X";

    FallingItem food = new FallingItem(type, column, getSpeed(), columnWidth);
        Items.add(food);
}

public boolean checkCollisions(){
	for(FallingItem food: Items){
        if(food.getY()<20&&food.getY()>2&&player.getX() == food.getX()){
            return handleCollide(food);

        }
    }
    return false;
}
public boolean handleCollide(FallingItem f){
    if(f.getType().equals(“X”)){
        Burger.popIngredient();}
    if(currentIndex>0){
        currentIndex --;
    }	
    return false;

    else{
        Burger.pushIngredient(f.getType());
        currentIndex ++;
        return true;
    }
}
public void tooMuchFood(){
	if(Burger.size()>20){
		while(!Burger.isEmpty()){
			Burger.popIngredient();
		}
    }
}
public boolean finished(){
    return Burger.matchesOrder(recipe);
}
public void increaseDifficulty() {}//do this if we have time later

public void removeMissedItems(){
	for (fallingItem I: Items){
		if(I.getY()>UI.getHeight()){
			Items.remove(I);
		}
	}
}
public void checkWin(){
	if( level == 1&& Score > 600&&finishedone){
		System.out.println("h");
    }
	if(level == 2 && Score>800&&finishedone){
		System.out.println("yay you finished this");
}
}

}






