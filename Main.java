import java.util.Scanner;

public class Main {
    public void main(String[] args) {
        Stack stack1 = new Stack();
        while (true) {
            String n = System.lineSeparator();
            Scanner input = new Scanner(System.in);
            System.out.println("Stack Command" + n + "1:push" + n + "2:pop" + n + "3:peek" + n +  "4:size" + n + "5:IsEmpty");
            int x = input.nextInt();
            if (x == 1) {
                System.out.println("Add Number");
                int i = input.nextInt();
                stack1.push(i);
            } else if (x == 2) {
                stack1.pop();
            } else if (x == 3) {
                System.out.println(stack1.peek());
            } else if (x == 4) {
                System.out.println(stack1.size());
            } else if (x == 5) {
                System.out.println(stack1.isEmpty());
            }
        }
    }
}