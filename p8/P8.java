package p8;

public class P8 {
    int registerUser(int i) throws InvalidAgeException{
        if(i<18){
            throw new InvalidAgeException("not valid user");
        }else {
            System.out.println("Valid user");
        }
        return i;
    }

    public static void main(String[] args) {
        P8 p = new P8();
        p.registerUser(20);
    }
}
