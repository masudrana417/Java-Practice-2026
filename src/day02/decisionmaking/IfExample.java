package day02.decisionmaking;

public class IfExample {

    public static void main (String [] args){

        int i = 10;

        if(i < 15) {

            //part of if block(immediate one statement after if condition)
            System.out.println("Inside If Block");

        }

            //always execute as it is outside of if block
        System.out.println("10 is less than 15");

            //This statement will be executed as if consider one statement by default
            // again below statement is outside of if block
        System.out.println("I am not in if");

    }
}
