public class CharStack {
    private char[] data;
    private int top;

    public CharStack(int capacity) {
        this.data = new char[capacity];
        this.top = -1;
    }

    public void push(char c) {
        if (isFull()) {
            throw new IllegalStateException("Stack is full");
        }
        top++;
        data[top] = c;
    }

    public char pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }
        char value = data[top];
        top--;
        return value;
    }

    public char peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }
        return data[top];
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == data.length - 1;
    }
}

