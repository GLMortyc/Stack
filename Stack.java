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
        System.out.println(s.get(0));
        return s.get(0);
    }
    int size(){
        System.out.println(s.size());
        return s.size();
    }
    boolean isEmpty(){
        System.out.println(s.isEmpty());
        return s.isEmpty();
    }
}

