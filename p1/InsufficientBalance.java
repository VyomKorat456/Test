package p1;

public class InsufficientBalance extends RuntimeException{
    public InsufficientBalance(String m){
        super(m);
    }
}
