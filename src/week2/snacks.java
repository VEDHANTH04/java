package week2;
class chatbandaar{
    int puri;
    int cutlet;

    void cutletmaking(){
        System.out.println(cutlet);
    }
    void purimaking(){
        System.out.println(puri);
    }
}
class snacks {
    public static void main(String[] args) {
        chatbandaar obj = new chatbandaar();
        obj.cutlet = 10;
        obj.puri = 30;
        obj.cutletmaking();
        obj.purimaking();
    }
}
