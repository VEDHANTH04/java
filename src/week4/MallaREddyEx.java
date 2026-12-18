package week4;

class MallaReddy{
    int id;
    String name;

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public MallaReddy(int id, String name) {
        this.id = id;
        this.name = name;
    }


}

public class MallaREddyEx {
    public static void main(String[] args) {

        MallaReddy obj = new MallaReddy(1,"vedhanth");
        System.out.println(obj.getId());
        System.out.println(obj.name);
    }
}
