package day01;

public class HelloWorld {
    public static void main (String [] args){
        System.out.println("Hello Masud");
        System.out.println ("rana");

       if(args.length > 0) {
           System.out.println(args[1]);
       } else {
           System.out.println("No Command Line arguments found.");
       }
    }
}
