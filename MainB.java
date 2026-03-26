package DSAstack;
import java.util.Scanner;
public class MainB {
    public static void main(String[] args) {
        Scanner io = new Scanner(System.in);
        System.out.print("Enter Stack size : ");
        int size = io.nextInt();
        Stack s1 = new Stack(size);
        Stack s2 = new Stack(size);

        System.out.print("Enter the values for stack : ");
        while(!s1.isFull()){
            int element = io.nextInt();
            s1.push(element);
        }

        System.out.print("Enter the remove value : ");
        int remove = io.nextInt();
        while(!s1.isEmpty()){
           int temp = s1.pop();
            if(remove != temp){
               s2.push(temp);
           }
        }

        while (!s2.isEmpty()){
            System.out.print(s2.pop() + " ");
        }
    }
}
