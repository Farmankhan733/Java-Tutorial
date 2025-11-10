
import java.util.Scanner;

// public class loop {
//     public static void main (String[] args){
//         for(int counter = 0; counter < 100; counter = counter + 1) {
//             System.out.println("Hello World");
//         }
//     }
// } 

// public class loop {
//     public static void main (String[] args) {
//         // counter => counter = counter + 1
//         // for(int counter = 0; counter < 11; counter++) {
//         //     System.out.println(counter+" ");
//         // }

//         for(int i = 0; i < 11; i++){
//             System.out.println(i);
//         }
//     }
// }


// public class loop {
//     public static void main (String[] arg) {
//         int i = 0;
//         while(i < 11){
//             System.out.println(i);
//             i = i + 1; // i++;
//         }
//     }
// }

// public class loop {
//     public static void main (String[] arg) {
//         int i = 0; 
//         do{
//            System.out.println(i); 
//            i++;  
//         }while(i < 11);
//     }
// }

// public class loop {
//     public static void main(String[] arg){
//         int i = 12;
//         while(i < 11){
//             System.out.println("Hellooooo");
//         }

//         do { 
//             System.out.println("Hellloooo");
//         } while (i < 11);
//     }
// }

// Print the Sum of first n Natural Numbers.

// public class loop {
//     public static void main(String[] arg) {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();

//         int sum = 0;
//         for(int i = 0; i <= n; i++){
//             sum = sum + i;
//         }
//         System.out.println(sum);
//     }
// }

// Print the table of a number input by the user.

public class loop {
    public static void main(String[] arg){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        for(int i = 1 ; i < 11; i++){
            System.out.println(i*n);
        }
    }
}