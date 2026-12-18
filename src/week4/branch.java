package week4;

class Teashop{
    String BranchName;
    String Location;
    int price;

    public Teashop(String branchName, String location, int price) {
        BranchName = branchName;
        Location = location;
        this.price = price;
    }

    public String getBranchName() {
        return BranchName;
    }

    public void setBranchName(String branchName) {
        BranchName = branchName;
    }

    public String getLocation() {
        return Location;
    }

    public void setLocation(String location) {
        Location = location;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }
}

public class branch {
    public static void main(String[] args) {

        Teashop obj = new Teashop("Nilofer","Madhapur",100);
        System.out.println("Branch name : "+obj.BranchName);
        System.out.println("Branch Location : " + obj.Location);
        System.out.println("Price : "+obj.price);

    }
}
