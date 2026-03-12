package DataBase;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    public static Connection makeConnection(){
        System.out.println("Start Test database...");
        //chargement driver
        try {
            Class.forName(DBConfig.NOM_DRIVER);
            System.out.println("Driver ok");
        } catch (ClassNotFoundException e) {
            System.out.println("Erreur driver"+e.getMessage());
        }

        //cnx a la base
        Connection con =null;
        try {
            con = DriverManager.getConnection(
                    DBConfig.URL_DB,
                    DBConfig.USERNAME,
                    DBConfig.PASSWORD);
            System.out.println("Connected...");
        } catch (SQLException e) {
            System.out.println("Erreur de connexion"+ e.getMessage());
        }
        return con;
    }
}
