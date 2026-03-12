package DataBase;

import java.sql.*;

public class TestDB {
    public static void main(String[] args) {
        //selection de requete de la base
        String requete_selection ="select * from etudient ";
        EtudiantManager manager = new EtudiantManager();
        ResultSet rs =manager.selectEtudiant(requete_selection);
        manager.afficherResultSet(rs);
        manager.supprimerEtudiant(14448260);
        manager.modifierEtudiant(1233,"nnn","fghj",11.25);








    }
}
