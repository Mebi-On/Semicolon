public class MyStack <Type>{
    private Object[] stack;
    private int size;

    public MyStack() {
        stack = new Object[16];
        size = 0;
    }

    public void push( Type item) {
        if (size == stack.length) resize();
        stack[size++] = item;

    }

    public Type pop() {
        if (isEmpty()) throw new IllegalStateException("Stack is empty");
        Type item = (Type) stack[--size];
        stack[size] = null;
        return item;
    }

    public Type peek() {
        if (isEmpty()) throw new IllegalStateException("Stack is empty");
        Type peek = (Type) stack[size - 1];
        return peek;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    private void resize() {
        Object[] newArray = new Object[stack.length + 3];
        System.arraycopy(stack, 0, newArray, 0, size);
        stack = newArray;
    }
}