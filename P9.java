public class P9 {
    int AgeOfStudent (int i){
        int age = 18;
        try{
            if(age<i){
                System.out.println("it's valid user");
                return i;
            }
        }catch (Exception e){
            System.out.println("not valid user");
        }
        finally {
            return i;
        }
    }
    public static void main(String[] args) {
        P9 p = new P9();
        p.AgeOfStudent(10);
    }
}
