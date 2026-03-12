package DataBase;

import java.sql.ResultSet;

public interface EtudiantDAO {
    public int insertEtudiant(int cin , String nom , String prenom , Double moyenne);
    public int supprimerEtudiant(int cin);
    public  int modifierEtudiant(int cin , String nom , String prenom , Double moyenne);
    public ResultSet selectEtudiant(String requete_selection);
    public void afficherResultSet(ResultSet rs);
}
