package DSAstack;

import java.util.Scanner;

public class MainC {
    public static void main(String[] args) {
        Scanner io = new Scanner(System.in);

        System.out.print("Enter the size of the stack : ");
        int size = io.nextInt();
        Stack s1 = new Stack(size);
        Stack s2 = new Stack(size);

        System.out.print("Enter the Elements : ");
        while(!s1.isFull()){
            int element = io.nextInt();
            s1.push(element);
        }

        while(!s1.isEmpty()){
            int temp = s1.pop();

            if(temp % 2 == 1){
                s2.push(temp);
            }
        }

        while(!s2.isEmpty()){
            System.out.print(s2.pop() + " ");
        }

    }
}
