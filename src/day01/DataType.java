package day01;

public class DataType {

    public static void main(String[] args) {

        // declaring two int variables
        int a = 10;
        int b = 20;
        System.out.println(a + b);

        //boolean
        //typically 1 byte 8 bits
        boolean b1 = true;
        boolean b2 = false;

        System.out.println("Is Java Fun?" + b1);
        System.out.println("Is fish tasty?" + b2);

        //byte
        //1 byte 8 bits
        byte age = 20;
        byte temperature = -15;

        System.out.println("age :" + age);
        System.out.println("Temperature :" + temperature);


        //short
        //2 bytes
        short number_of_student = 10000;
        short temperate = -3000;

        System.out.println("Number of Students: " + number_of_student);
        System.out.println("Temperature: " + temperate);

        //int
        //4 bytes
        int population = 100000;
        int distance = 20000000;

        System.out.println("Population: " + population);
        System.out.println("Distance: " + distance);

        //long
        //8 bytes
        long worldPopulation = 78000000055555555L;
        long lightYearDistance = 92300000000777777L;

        System.out.println("World Population: " + worldPopulation);
        System.out.println("Light Year Distance: " + lightYearDistance);

        //float
        //4 bytes
        float valueOfPie = 3.141592653589793f;
        float gravity = 9.81f;

        System.out.println("Value of Pi: "+ valueOfPie);
        System.out.println("Gravity: "+ gravity);


        //double
        //8 bytes
        double valueOfPi = 3.999999000009998888888888;
        double avogadroNumber = 6.2222233344444e42;

        System.out.println("Value of Pi: "+ valueOfPi);
        System.out.println("Avogadro's Number: "+ avogadroNumber);

        //char
        //2 bytes (Unicode Character)
        char grade = 'A';
        char symbol = '$';

        System.out.println("Grade: "+ grade);
        System.out.println("Symbol: "+ symbol);


//Non-Primitive(Reference) Data Types

        //String
        String name = "Muhammad";
        String message = "Hello, World";

        System.out.println("Name: "+ name);
        System.out.println("Message: "+ message);

        //Class
        class Car {
            String model;
            int year;

            Car(String model, int year){
                this.model = model;
                this.year = year;
            }

            void display() {
                System.out.println(model+":"+year);
            }

        }

        Car myCar = new Car("Toyota",2020);
        myCar.display();


        //Object
//        Class Car{
//            String model;
//            int year;
//
//            //Constructor to initialize the Car object
//            Car(String model, int year){
//                this.model=model;
//                this.year=year;
//            }
//        }
//
//        //Create an object of the Car Class
//        Car myCar = new Car ("Honda", 2021);
//        //Acess and print the object's properties
//        System.out.println("Car model: "+myCar.model);
//        System.out.println("Car Year: "+myCar.year);


        //Interface
        interface Animal {
            void sound();
        }

        class Dog implements Animal{
            public void sound(){
                System.out.println("Woof hooow");
            }
        }

        Dog myDog = new Dog();
        myDog.sound();

        //Array
        int[] number = {1,2,3,4,5,};
        String[] fruit = {"Apple", "Orange", "Banana"};

        System.out.println ("First Number: " + number[0]);
        System.out.println("Second Fruit: "+ fruit[2]);
    }
}