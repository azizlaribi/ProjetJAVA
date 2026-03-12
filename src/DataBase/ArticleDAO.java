package DataBase;

import java.sql.ResultSet;

public interface ArticleDAO {
    public int insertArticle(int idArticle, String nom, double quantite, String description);
    public int supprimerArticle(int idArticle);
    public int modifierArticle(int idArticle, String nom, double quantite, String description);
    public ResultSet selectArticle(String requete);
    public void afficherResultSet(ResultSet rs);
}
