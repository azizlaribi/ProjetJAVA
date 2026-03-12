package DataBase;

import java.sql.*;

public class ArticleManager implements ArticleDAO {
    Connection con;
    public ArticleManager() {
        con = DBConnection.makeConnection();
    }

    @Override
    public int insertArticle(int idArticle, String nom, double quantite, String description) {
        String requete_insertion = "insert into article values(?,?,?,?)";
        if (con != null) {
            try {
                PreparedStatement ps = con.prepareStatement(requete_insertion);
                ps.setInt(1, idArticle);
                ps.setString(2, nom);
                ps.setDouble(3, quantite);
                ps.setString(4, description);
                int a = ps.executeUpdate();
                if (a > 0) {
                    System.out.println("done, inserted!!");
                    return a;
                }
            } catch (SQLException e) {
                System.out.println("Erreur Insertion" + e.getMessage());
            }
        }
        return 0;
    }

    @Override
    public int supprimerArticle(int idArticle) {
        String requete_delete = "delete from article where idArticle=" + idArticle;
        if (con != null) {
            try {
                Statement st = con.createStatement();
                int a = st.executeUpdate(requete_delete);
                if (a > 0) {
                    System.out.println("done, deleted!!");
                    return a;
                }
            } catch (SQLException e) {
                System.out.println("Erreur Delete" + e.getMessage());
            }
        }
        return 0;
    }

    @Override
    public int modifierArticle(int idArticle, String nom, double quantite, String description) {
        String requete_modif = "update article set nom=?,quantite=?,description=? where idArticle=?";
        if (con != null) {
            try {
                PreparedStatement ps = con.prepareStatement(requete_modif);
                ps.setString(1, nom);
                ps.setDouble(2, quantite);
                ps.setString(3, description);
                ps.setInt(4, idArticle);
                int a = ps.executeUpdate();
                if (a > 0) {
                    System.out.println("done, modified!!");
                    return a;
                }
            } catch (SQLException e) {
                System.out.println("Erreur Insertion" + e.getMessage());
            }
        }
        return 0;
    }

    @Override
    public ResultSet selectArticle(String requete) {
        if (con != null) {
            try {
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(requete);
                return rs;
            } catch (SQLException e) {
                System.out.println("erreur de selection" + e.getMessage());
            }
        } else System.out.println("erreur de connxion");
        return null;
    }

    @Override
    public void afficherResultSet(ResultSet rs) {
        if (con != null) {
            try {
                ResultSetMetaData rsmd = rs.getMetaData();
                for (int i = 0; i < rsmd.getColumnCount(); i++) {
                    System.out.print(rsmd.getColumnName(i + 1) + "\t\t\t");
                }
                System.out.println();
                while (rs.next()) {
                    for (int i = 0; i < rsmd.getColumnCount(); i++) {
                        System.out.print(rs.getObject(i + 1) + "\t\t\t");
                    }
                    System.out.println();
                }
            } catch (SQLException e) {
                System.out.println("erreur de selection" + e.getMessage());
            }
        }
    }
}
