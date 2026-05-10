import java.util.Stack;

public class StackLesson{
    int[] stack;

    public static Integer addToStack(Stack<Integer> stack, int number){
        return stack.push(number);
    }

    public static boolean isStackEmpty(Stack<Integer> stack){
        return stack.empty();
    }

    public static Integer removeFromStack(Stack<Integer> stack){
        if (isStackEmpty(stack)) return null;
        return stack.pop();
    }

    public static Integer stackTopNumber(Stack<Integer> stack){
        if (isStackEmpty(stack)) return null;
        return stack.peek();
    }

    public static int getPositionFromTop(Stack<Integer> stack, int number){
        return stack.search(number);
    }

    public static void getStack(Stack<Integer> stack) {
        System.out.println(stack);

    }
}