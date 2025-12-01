import java.sql.Connection;
import java.sql.DriverManager;

public class P2 {
    private static volatile P2 instance;
    private Connection connection;

    private P2(){
        try{
            String url = "jdbc";
            String user = "root";
            String pass = "123";

            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(url,user,pass);
        }catch (Exception e){
            e.printStackTrace();
        }
    }
    public static P2 getInstance(){
        if(instance == null){
            synchronized (P2.class){
                if(instance==null){
                    instance = new P2();
                }
            }
        }
        return instance;
    }

    public Connection getConnection(){
        return connection;
    }

    public static void main(String[] args) {
        Connection c1 = P2.getInstance().getConnection();
        Connection c2 = P2.getInstance().getConnection();

        System.out.println(c1 == c2);
    }
}

