package week2;

class cricket{
    int overs;

    void bowling(){
        System.out.println("Bumrah is bowling "+ overs + " overs");
    }
}

public class cricket_example {
    public static void main(String[] args) {

        cricket obj = new cricket();
        obj.overs = 20;
        obj.bowling();

    }
}
