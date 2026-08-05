package day01.operators;

public class ArithmeticOperators {
    public static void main (String [] args){


        //Declare and initialize variables
        int num1 = 500;
        int num2 = 100;

        //(+) addition operator
//        int sum = num1 + num2;
        System.out.println("The sum is: " + (num1+num2));

        //(-) Subtraction operator
        int diff = num1 - num2;
        System.out.println("The different is:" + diff);


        //Arithmetic operator on integer
        int a = 10;
        int b = 3;

        //Arithmetic operator on strings
        String n1 ="15";
        String n2 = "25";

        //Convert String to integers
        int a1 = Integer.parseInt(n1);
        int b1 = Integer.parseInt(n2);

        System.out.println ("a + b = " + (a + b));
        System.out.println ("A - B = " + (a - b));
        System.out.println ("A * B = " + (a * b));
        System.out.println ("A / B = " + (a / b));
        System.out.println ("A % B = " + (a % b));
        System.out.println("a1 + b1 = " + (a1 + b1));

    }

}
