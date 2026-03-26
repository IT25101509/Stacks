package DSAstack;

import java.util.Scanner;

public class MainA {
    public static void main(String[] args) {
        Scanner io = new Scanner(System.in);
        System.out.print("Enter size of the stack : ");
        int size = io.nextInt();
        Stack s1 = new Stack(size);
        Stack s2 = new Stack(size);

        System.out.print("Enter the elements to stack : ");
        while (!s1.isFull()){
            int elements = io.nextInt();
            s1.push(elements);
        }

        while(!s1.isEmpty()){
            s2.push(s1.pop());
        }
        System.out.print("Cube array : ");
        while(!s2.isEmpty()){
           int temp = s2.pop();
           int cube = temp*temp*temp;
           System.out.print(cube + " ");
        }
    }
}
