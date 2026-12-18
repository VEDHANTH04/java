package week2;

 class student {
    int roll_no = 543;
    int age = 20;

    void study(){
        System.out.println("Vedhanth is studying");
    }
    void display(){
        System.out.println("Vedhanth is "+ age + " years old");
        System.out.println("Vedhanth roll no is "+ roll_no);

    }
}
public class obj_class{
    public static void main (String[] args){
        student obj = new student ();
        obj.display();
        obj.study();
    }
}