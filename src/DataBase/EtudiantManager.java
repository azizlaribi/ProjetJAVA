package DataBase;

import java.sql.*;

public class EtudiantManager implements EtudiantDAO{
    Connection con;
    public EtudiantManager(){
        con= DBConnection.makeConnection();
    }
    @Override
    public int insertEtudiant(int cin, String nom, String prenom, Double moyenne) {
        //insertion a la base
        String requete_insertion="insert into etudiant values(?,?,?,?)";
        if(con != null){
            try {
                PreparedStatement ps = con.prepareStatement(requete_insertion);
                ps.setInt(1,cin);
                ps.setString(2,nom);
                ps.setString(3,prenom);
                ps.setDouble(4,moyenne);

                int a = ps.executeUpdate();
                if(a>0){// saret l 'insertion
                    System.out.println("done, inserted!!");
                    return a;
                }
            } catch (SQLException e) {
                System.out.println("Erreur Insertion"+e.getMessage());

            }
        }
        return 0;
    }

    @Override
    public int supprimerEtudiant(int cin) {
        String requete_delete ="delete from etudiant where cin="+cin;
        if(con!=null){
            try{
                Statement st = con.createStatement();//fiha 3 methodes :.execute(req)->boolean fiha (drop , alter)
                // ,.executeupdate(req)-> int fiha (update, insert, delete) ,
                // .executequery(req)->result set fiha (select ..)
                int a = st.executeUpdate(requete_delete);
                if(a>0){
                    System.out.println("done, deleted!!");
                    return a;
                }
            } catch (SQLException e) {
                System.out.println("Erreur Delete"+e.getMessage());

            }


        }
        return 0;
    }

    @Override
    public int modifierEtudiant(int cin, String nom, String prenom, Double moyenne) {
        String requette_modif ="update etudiant set nom=?,prenom=?,moyenne=? where cin=?";
        if(con!=null){
            try{
                PreparedStatement ps = con.prepareStatement(requette_modif);
                ps.setString(1,nom);
                ps.setString(2,prenom);
                ps.setDouble(3,moyenne);
                ps.setInt(4,cin);

                int a = ps.executeUpdate();
                if(a>0){
                    System.out.println("done, modified!!");
                    return a;
                }
            } catch (SQLException e) {
                System.out.println("Erreur Insertion"+e.getMessage());


            }
        }
        return 0;
    }

    @Override
    public ResultSet selectEtudiant(String requete_selection) {
        if(con!=null){
            try {
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(requete_selection);//resultset rs :pointeur
                return rs;
            } catch (SQLException e) {
                System.out.println("erreur de selection"+ e.getMessage());

            }
        }
        else System.out.println("erreur de connxion");
        return null;
    }

    @Override
    public void afficherResultSet(ResultSet rs) {
        if(con!=null){
            try {
                //affichage dans le console
                //affichage des noms de table
                ResultSetMetaData rsmd =rs.getMetaData();
                for (int i=0; i<rsmd.getColumnCount();i++){//nb des colonnes
                    System.out.print(rsmd.getColumnName(i+1) + "\t\t\t");
                }
                System.out.println();

                //affichage de titre des colonnes
                while (rs.next()){
                    for (int i=0; i<rsmd.getColumnCount();i++){
                        System.out.print(rs.getObject(i+1)+ "\t\t\t");
                    }
                    System.out.println();
                }


            } catch (SQLException e) {
                System.out.println("erreur de selection"+e.getMessage());

            }
        }

    }
}
