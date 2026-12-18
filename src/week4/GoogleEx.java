package week4;

class GoogleAccount{
    int id;
    private String password;

    public int getId() {
        return id;
    }

    public GoogleAccount(int id, String password) {
        this.id = id;
        this.password = password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}

public class GoogleEx {
    public static void main(String[] args) {

        GoogleAccount obj = new GoogleAccount(101,"Vedhanth");
        System.out.println(obj.getId());
        obj.setPassword("12345");


    }
}
