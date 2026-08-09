package day02.decisionmaking;

public class ContinueExample {

    public static void main (String [] args){

        for (int i = 0; i < 10; i++) {

            //If the number is even skip and continue
            if(i % 2 == 0)
                continue;

            //If the is odd, print it
//            System.out.println(i + "");
            System.out.println(i);
        }
    }
}
