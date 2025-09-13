package Placements;
import java.util.Scanner;
public class BitwiseOperator { // Swapping two numbers using temp variable
    // takes more space than compared to this Bitwise Opeartor
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println("Before Swapping the numbers are: " + a +" "+ b);
        a = a ^ b;
        b = a ^ b;
        a = a ^ b;
        System.out.println("After Swapping numbers are : " + a +" "+ b);
    }
}
