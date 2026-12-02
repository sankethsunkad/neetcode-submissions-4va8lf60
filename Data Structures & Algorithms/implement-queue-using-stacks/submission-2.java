class MyQueue {
    Stack<Integer> mainStack;
    Stack<Integer> aux;
    public MyQueue() {
        mainStack = new Stack<>();
        aux = new Stack<>();
    }
    
    public void push(int x) {
        mainStack.push(x);
    }
    
    public int pop() {
        while(!mainStack.isEmpty()) {
            aux.push(mainStack.pop());
        }
        int res = -1;
        if(!aux.isEmpty()) {
            res = aux.pop();
        }

        while(!aux.isEmpty()) {
            mainStack.push(aux.pop());
        }
        return res;
    }
    
    public int peek() { 
        while(!mainStack.isEmpty()) {
            aux.push(mainStack.pop());
        }
        int res = -1;
        if(!aux.isEmpty()) {
            res = aux.peek();
        }

        while(!aux.isEmpty()) {
            mainStack.push(aux.pop());
        }
        return res;
    }
    
    public boolean empty() {
        return mainStack.isEmpty();
    }
}

/**
 * Your MyQueue object will be instantiated and called as such:
 * MyQueue obj = new MyQueue();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.peek();
 * boolean param_4 = obj.empty();
 */