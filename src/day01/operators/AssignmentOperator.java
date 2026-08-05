package day01.operators;

public class AssignmentOperator {
    public static void main (String [] args){
        int f = 7;

        System.out.println("Add and assign: " + (f +=3));
        System.out.println("Subtract and assign: " + (f -=2));
        System.out.println("Multiply and assign: " + (f *= 4));
        System.out.println("Divide and assign: " + (f /= 3));
        System.out.println("Modula and assign: " + (f %= 2));
    }
}
