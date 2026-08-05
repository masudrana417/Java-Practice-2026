package day01.operators;

public class InstanceOfOperator {
    public static void main(String[] args) {
        //InstanceOf operator
        Person obj1 = new Person();
        Person obj2 = new Boy();//As obj is of type person,
        // it is not an instance of Boy or interface

        System.out.println("obj1 instance of Person: "
                + (obj1 instanceof Person));

        System.out.println("obj1 instance of Boy: "
                + (obj1 instanceof Boy));

        System.out.println("obj1 instanceof MyInterface: "
                + (obj1 instanceof MyInterface));

        System.out.println("obj2 instanceof Person: "
                + (obj2 instanceof Person));

        System.out.println("obj2 instanceof Boy: "
                + (obj2 instanceof Boy));

        System.out.println("obj2 instanceof MyInterface: "
                + (obj2 instanceof MyInterface));

    }
}

    class Person{
    }
    class Boy extends Person implements MyInterface {
    }
    interface MyInterface {
    }

