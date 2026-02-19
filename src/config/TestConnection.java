package config;



import java.sql.Connection;

public class TestConnection {

    public static void main(String[] args) {

        try {
            Connection con = DbConfig.getConnection();
            System.out.println("Database working");
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
