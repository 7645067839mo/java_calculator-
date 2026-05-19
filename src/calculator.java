import java.util.Scanner;
public class calculator {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
         char choice ;
        do {
            System.out.println("CALCULATOR");
            double num1=0;
            double num2 = 0;
            System.out.println("Enter first number ");
            num1 = sc.nextDouble();
            System.out.println("+  Addition");
            System.out.println("-  Subtraction");
            System.out.println("*  Multiplication");
            System.out.println("/  Division");
            System.out.println("%  Modulus");
            System.out.println("^  Power");
            System.out.println("r  Square Root");
            System.out.println("s  Sin");
            System.out.println("c  Cos");
            System.out.println("t  Tan");
            System.out.println("chose any operator from floowing one,+,-,/*%");
            char op = sc.next().charAt(0);
            if (op == '+' || op == '-' || op == '-' ||
                    op == '*' || op == '/' || op == '%') {
                System.out.println("Enter 2nd number");
                num2 = sc.nextDouble();
            }
            double radian = Math.toRadians(num1);
            switch (op) {
                case '+':
                    System.out.println("Answer =" + (num1 + num2));//add operation
                    break;

                case '-':
                    System.out.println("Answer =" + (num1 - num2));//substraction operation
                    break;

                case '*':
                    System.out.println("Answer =" + (num1 * num2));//multiplication of number
                    break;


                case '/':
                    if (num2 == 0) {
                        System.out.println("invalid ,,, not divide by  zero");//error handling
                    } else {
                        System.out.println("Answer =" + (num1 / num2));//divide operation
                    }
                    break;

                case '%':
                    System.out.println("Answer =" + (num1 % num2));// to find remainder
                    break;

                case 'r':
                    System.out.println("Answer =" + Math.sqrt(num1));//squre of number
                    break;

                case '^':
                    System.out.println("Answer =" + Math.pow(num1, num2));//pow function
                    break;

                case 's':
                    //double radian = Math.toRadians(num1);
                    System.out.println("Sin = " + Math.sin(radian));//to find sine value
                    break;

                case 'c':
                    //double radian = Math.toRadians(num1);
                    System.out.println("cos = " + Math.cos(radian));//to find cos value
                    break;

                case 't':
                    //double radian = Math.toRadians(num1);
                    System.out.println("tan = " + Math.tan(radian));//to find tan value
                    break;
                default:
                    System.out.println("none of the operator ");
            }
            //ask to user
            System.out.println("do you want to continue(type==y or n)");
            choice = sc.next().charAt(0);
        }

        while(choice=='y'||choice =='Y');
        System.out.println("stop");
    }
}
