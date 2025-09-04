import java.util.Scanner;

class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double num1, num2, result;
        char operator;
        int flag = 1;
        System.out.println("=== Simple Calculator ===");
        while(flag == 1){
            System.out.print("Enter first number: ");
            num1 = sc.nextDouble();

            System.out.print("Enter an operator (+, -, *, /): ");
            operator = sc.next().charAt(0);

            System.out.print("Enter second number: ");
            num2 = sc.nextDouble();
        
            switch (operator) {
            case '+':
                result = num1 + num2;
                System.out.println("Result = " + result);
                break;
            case '-':
                result = num1 - num2;
                System.out.println("Result = " + result);
                break;
            case '*':
                result = num1 * num2;
                System.out.println("Result = " + result);
                break;
            case '/':
                if (num2 != 0) {
                    result = num1 / num2;
                    System.out.println("Result = " + result);
                } else {
                    System.out.println("Error! Division by zero is not allowed.");
                }
                break;
            default:
                System.out.println("Invalid operator! Please use +, -, * or /.");
            }
        while(true){
            System.out.println("would you like to do one more calculation (1 for yes and 0 for no)");
            int yn;
            yn = sc.nextInt();
            if (yn == 0){
                flag = 0;
                break;
            }else if(yn == 1){
                break;
            }else{
                System.out.println("please enter a valid number:- 1 or 0 only");
            }
            
        }
        
    }
    System.out.println("thank you for using simple calculator");
    sc.close();
}
}