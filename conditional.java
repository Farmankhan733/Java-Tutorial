import java.util.*;

// public class conditional {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int age = sc.nextInt();
        
//         if (age >= 18){
//             System.out.println("Adult");
//         }
//         else {
//             System.out.println("Not Adult");
//         }
        
//     }
// }

    // public class conditional {
    //     public static void main(String[] args) {
    //         Scanner sc = new Scanner(System.in);
    //         int x = sc.nextInt();

    //         if (x % 2 == 0) {
    //             System.out.println("Even");
    //         }
    //         else {
    //             System.out.println("Odd");
    //         }
    //     }
    // }

    // public class conditional {
    //     public static void main(String[] args) {
    //         Scanner sc = new Scanner(System.in);
    //         int a = sc.nextInt();
    //         int b = sc.nextInt();

    //         if (a == b) {
    //             System.out.println("Equal");
    //         }
    //         else if (a > b) {
    //                 System.out.println("a is greater");
    //             }  
    //             else {
    //                 System.out.println("a is lesser");
    //             }     
    //     }
    // }

    // public class conditional {
    //     public static void main(String[] args) {
    //         Scanner sc = new Scanner(System.in);
    //         int button = sc.nextInt();

            // if (button == 1) {
            //     System.out.println("Hello");
            // } else if (button == 2) {
            //     System.out.println("Namaste");
            // } else if (button == 3) {
            //     System.out.println("Bonjour");
            // } else {
            //     System.out.println("Invalid button");
            // }

            // switch (button) {
            //     case 1: System.out.println("Hello");
            //         break;
                
            //     case 2: System.out.println("Namaste");
            //         break;
                
            //     case 3: System.out.println("Bonjour");
            //         break;
            //     default: System.out.println("Invalid Button");
            // }  
             
        // }
    // }

    // public class conditional {
    //     public static void main(String[] args) {
    //         Scanner sc = new Scanner(System.in);
    //         int button = sc.nextInt();
               
    //         switch (button) {
    //             case 1: System.out.println("Hello");
    //                 break;
                
    //             case 2: System.out.println("Namaste");
    //                 break;
                
    //             case 3: System.out.println("Bonjour");
    //                 break;
    //             default: System.out.println("Invalid Button");
    //         }    
    //     }
    // }

    public class conditional {
        public static void main (String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter first number (a): ");
            double a = sc.nextDouble();

            System.out.println("Enter second number (b)");
            double b = sc.nextDouble();

            System.out.println("\n Choose an operation:");
            System.out.println("1 : + (Addition)");
            System.out.println("2 : - (Subtraction)");
            System.out.println("3 : * (Multiplication)");
            System.out.println("4 : / (Division)");
            System.out.println("5 : % (Modulo or Remainder)");

            System.out.println("Enter your choice (1-5): ");
            int choose = sc.nextInt();

            double result = 0;

            switch (choose) {
                case 1 : 
                result = a + b;
                System.out.println("Result: " + result);
                break;
                case 2 : 
                result = a - b;
                System.out.println("Result: " + result);
                break;
                case 3 : 
                result = a * b;
                System.out.println("Result: " + result);
                break;
                case 4 : 
                if (b != 0) {
                    result = a / b;
                    System.out.println("Result: " + result);
                } else {
                    System.out.println("Error: Division by zero is not allowed.");
                }
                break;
                case 5: 
                if (b !=0) {
                    result = a % b;
                    System.out.println("Result: " + result); 
                } else {
                    System.out.println("Error: Division by zero is not allowed.");
                }
                default:
                    System.out.println("Invalid choice! Please choose between 1 and 5");
            }
            

        }
    }

