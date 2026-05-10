class MyQueue <Type>{
    private Object[] queue;
    private int size;
    private int front;
    private int back;
// CREATE EXCEPTIONS QUEUE IS FULL & QUEUE IS EMPTY
    public MyQueue(){
        queue = new Object[16];
        front = 0;
        back = 0;
        size = 0;
    }

    public void add(Type item){
        if (size == queue.length){
            throw new IllegalArgumentException("Queue is full");
        }
        queue[back++] = item;
        size++;
    }

    public Type remove(){
        Type item = (Type) queue[front];
        queue[front++] = null;
        size--;
        return item;
    }

    public Type peek(){
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        return (Type) queue[front];
    }

    public boolean isEmpty(){return size == 0;}
}