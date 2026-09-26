import java.util.Scanner;

public class SimpleCalculator {
    @SuppressWarnings("ConvertToTryWithResources")
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print ("Enter 1st Number: ");
        float num1 = sc.nextFloat();
        System.out.print ("Enter 2nd Number: ");
        float num2 = sc.nextFloat();
        System.out.print ("Enter Your Operation (+, -, *, /, %, ^, <>): ");
        String ch = sc.next();

        switch (ch) {
            case ("+") ->
                System.out.printf ("\n%.2f %s %.2f = %.2f", num1, ch, num2, (num1+num2));
            case ("-") ->
                System.out.printf ("\n%.2f %s %.2f = %.2f", num1, ch, num2, (num1-num2));
            case ("*") ->
                System.out.printf ("\n%.2f %s %.2f = %.2f", num1, ch, num2, (num1*num2));
            case ("/") -> {
                if (num2!=0){
                System.out.printf ("\n%.2f %s %.2f = %.2f", num1, ch, num2, (num1/num2));
                }
                else {
                    System.out.print ("Undefined");
                }
            }
            case ("%") ->
                System.out.printf ("\n%.2f %s %.2f = %.2f", num1, ch, num2, (num1%num2));
            case ("^") ->
                System.out.printf ("\n%.2f %s %.2f = %.2f", num1, ch, num2, (Math.pow(num1, num2)));
            case ("<>") -> {
                float temp = num1;
                num1 = num2;
                num2 = temp;
                System.out.printf ("\n%.2f %s %.2f = (%.2f, %.2f)", num1, ch, num2, num1, num2);
            }
            default ->
                System.out.printf ("\n%s is an Invalid Operator !", ch);
        }
        
        sc.close();
    }
}