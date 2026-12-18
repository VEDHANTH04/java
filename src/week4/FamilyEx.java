package week4;

class Grandmother{
    void money(){
        System.out.println("moneyyyyy");
    }
}
class Mother extends Grandmother{

}
class son extends Mother{
    void money(){
        System.out.println(" more moneyyyyy");
    }
}
public class FamilyEx {
    public static void main(String[] args) {

        son obj = new son();
        obj.money();
    }
}
