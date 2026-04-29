package food_stacking;
import java.util.Stack;

public class BurgerStack { //Uses a Stack to store burger ingredients in order and adds/removes it when needed
    private Stack<String> burger;

    public BurgerStack() {
        burger = new Stack<String>();
    }

    public void pushIngredient(String item) {
        burger.push(item);
    }

    public void popIngredient() {
        if (!burger.isEmpty())
            burger.pop();
    }

    public String peekTop() {
        if (!burger.isEmpty())
            return burger.peek();

        return null;
    }

    public int size() {
        return burger.size();
    }

    public boolean isEmpty() {
        return burger.isEmpty();
    }

    public void clear() {
        burger.clear();
    }

    public boolean matchesOrder(String[] order) {
        if (burger.size() != order.length)
            return false;
        for (int i = 0; i < order.length; i++) {
            if (!order[i].equals(burger.get(i)))
                return false;
        }

        return true;
    }

}