package week5;

class worker{
    int id;
    String name;

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "worker{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }

    public void setId(int id) {
        this.id = id;
    }

    public worker(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

public class toStringExample {
    public static void main(String[] args) {

        worker obj = new worker(1,"Jon Snow");
        System.out.println(obj);

    }
}
