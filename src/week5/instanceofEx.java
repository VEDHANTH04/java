package week5;

class Ammamma{

}
class Amma extends Ammamma{

}
class daughter extends Amma{

}
class instanceofEx {
    static void main(String[] args) {
        daughter obj = new daughter();

        System.out.println(obj instanceof daughter);
        System.out.println(obj instanceof Ammamma);
        System.out.println(obj instanceof Amma);

        Ammamma obj1 = new Amma();

        System.out.println();

        System.out.println(obj1 instanceof daughter);
        System.out.println(obj1 instanceof Ammamma);
        System.out.println(obj1 instanceof Amma);
    }
}

/*
 instancof is an operator used to check whether an object belongs
 to a particular class,subclass or implements a particular interface.

 instanceof checks the actual object type,
 not just the reference variable type.
 */
