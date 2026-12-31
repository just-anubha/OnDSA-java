class MyStack {

    Queue<Integer> value = new ArrayDeque<>();

    public MyStack() {

    }

    public void push(int x) {

        value.offer(x);

        int currentSize = value.size();

        for (int i = 0; i < currentSize - 1; i++) {
            int temp = value.poll();
            value.offer(temp);
        }
    }

    public int pop() {

        if (value.isEmpty()) {
            return -1;
        }

        return value.poll(); 
    }

    public int top() {

        if (value.isEmpty()) {
            return -1;
        }

        return value.peek();
    }

    public boolean empty() {

        return value.isEmpty();
    }
}