package p10;

public class Execute {
    public static void main(String[] args) {
         Thread t1 = new P10();
         Thread t2 = new P101();
         t1.start();
         t2.start();
    }
}
