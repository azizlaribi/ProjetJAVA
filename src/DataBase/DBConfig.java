package DataBase;

public class DBConfig {
    public static final String NOM_DRIVER="com.mysql.cj.jdbc.Driver";
    public static final String IPServuer="localhost";
    public static final String PORT="3306";
    public static final String NOM_DB="tpjavadb";
    public static final String URL_DB="jdbc:mysql://"+IPServuer+":"+PORT+"/"+NOM_DB;
    public static final String USERNAME="root";
    public static final String PASSWORD="";
}
