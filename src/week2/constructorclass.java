package week2;

class epic{
    String name;
    epic(String name){
        this.name = name;
    }
}

public class constructorclass {
    public static void main(String[] args) {
        epic obj = new epic("vedhanth");
        System.out.println(obj.name);
//        obj.name = "vedhanth";
    }
}

/*

constructor

it is a special type of method (but not a method)
no return type
name should be same as class
it is used to initialize the object
it is called when an object is created
1
 */
