package week4;

class vedhanthDad{

    int height(){
        return 510;
    }

}

class vedhanth extends vedhanthDad{

    int height(){
        return 600;
    }

}

public class inheritanceEx {
    public static void main(String[] args) {

        vedhanth obj = new vedhanth();
        System.out.println(obj.height());

    }
}

/*

Inheritance

acquiring properties & methods from class 1 to another class

total 5

single
multi level
hierarchical

java doesn't support multiple & hybrid

 */
