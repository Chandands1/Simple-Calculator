import java.util.InputMismatchException;
import java.util.Scanner;

public class SimpleCalculator{
    public static void main(String[] args) {
        boolean keepRunning = true;
        Scanner input = new Scanner(System.in);
        System.out.println("Simple Calculator");
        System.out.println("Operation: 1:Add, 2:Substraction, 3:Multiplication, 4:Division");
        while (keepRunning){
            System.out.print("\nChoose Operation (0-4): ");
            int op;
            try{
                op = input.nextInt();
            }catch (InputMismatchException e){
                System.out.println("Enter the valid operation number");
                input.nextLine();
                continue;
            }
            switch (op){
                case 0:
                    System.out.println("Good bye!");
                    keepRunning =false;
                    break;
                case 1: //add
                case 2: //sub
                case 3: //mul
                case 4: //div
                double a, b;
                try{
                    System.out.println("Please Enter the first number...");
                    a = input.nextInt();
                    System.out.println("Please Enter the second number...");
                    b = input.nextInt();
                }catch (InputMismatchException e){
                    System.out.println("Please Enter the valid number ");
                    input.nextLine();
                    break;
                }
                double result;
                switch (op){
                    case 1:
                        result = a + b;
                        System.out.println("The addition is: "+ result);
                        break;
                    case 2:
                        result = a - b;
                        System.out.println("The substraction is: "+ result);
                        break;
                    case 3:
                        result = a * b;
                        System.out.println("The multiplication is: "+ result);
                        break;
                    default:
                        if (b ==0){
                            System.out.println("Error: Division by zero is not allowed.");
                        }else {
                            result = a / b;
                            System.out.println("The division is: "+ result);
                            break;
                        }
                        break;

                }
            }
        }
    }
}