import java.util.ArrayList;

public class Stack {
    ArrayList<Integer> s = new ArrayList<Integer>();
    public void push(int element){
        s.add(0, element);
    }
    public int pop(){
        return s.remove(0);
    }
    int peek(){
        return s.get(0);
    }
    int size(){
        return s.size();
    }
    boolean isEmpty(){
        return s.isEmpty();
    }
}

