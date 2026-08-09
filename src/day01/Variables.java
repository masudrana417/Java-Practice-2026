package day01;

public class Variables {

    //instance variable
    public String geek;
    public int i;
    public Integer I;

    public Variables(){
        //Default Constructor initializing Instance Variable
        this.geek = "Sweta Dash";
    }

    //Static Variable
    public static String name = "Masud Rana";


    public static void main(String[] args) {

        //object creation
        Variables example = new Variables();

        //instance
        System.out.println("Name is: "+ example.geek);
        System.out.println("Default value for int is: " + example.i);
        System.out.println("Default for Integer is: "+ example.I);

        //Declared Local variable
        int data = 10;
        //This variable is local to this main method only
        System.out.println("Local variable: " + data);

        //x is a local variable
        int x =11;
        //message is also local variable
        String message = "Hello, World.";

        System.out.println("x: "+ x);
        System.out.println("Message: "+ message);

        if(x > 5){
            //result is a local variable
            String result = "x is greater than 5";
            System.out.println(result);
        }

        for(int i = 0; i < 3; i++) {
            String loopMessage = "Iteration: "+ i;
            System.out.println(loopMessage);
        }

        //static
        System.out.println("Static Name is: " + name);
        //static int c = 0;
        //above the line, when uncommented, will throw an error as static variables cannot be declared locally.

    }


}
