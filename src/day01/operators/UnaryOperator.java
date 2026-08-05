package day01.operators;

public class UnaryOperator {
    public static void main (String [] args){
        //unary operator
        int u = 10;
        int o = 10;

        //Using unary operator
        System.out.println("Post Increment: " + (u++));
        System.out.println("Pre Increment: " + (++u));
        System.out.println("Post Decrement: " + (o--));
        System.out.println("Pre Decrement: " + (--o));
    }
}
