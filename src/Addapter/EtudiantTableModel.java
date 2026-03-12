package Addapter;

import DataBase.EtudiantManager;

import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;

public class EtudiantTableModel extends AbstractTableModel {
    ResultSetMetaData rsmd;

    ArrayList<Object[]>data=new ArrayList<>();
    EtudiantManager manager;
    public EtudiantTableModel(ResultSet rs, EtudiantManager manager){
        this.manager=manager;
        try {
            rsmd=rs.getMetaData();
            while(rs.next()){
                Object[] ligne=new Object[rsmd.getColumnCount()];
                for (int i = 0; i < rsmd.getColumnCount(); i++) {
                    ligne[i]=rs.getObject(i+1);

                }
                data.add(ligne);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
    @Override
    public int getRowCount() {
        //retourne nb de ligne
        return data.size();
    }

    @Override
    public int getColumnCount() {
        //retourne nb de colonne
        try {
            return  rsmd.getColumnCount();
        } catch (SQLException e) {
            return 0;
        }
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        return data.get(rowIndex)[columnIndex];
    }

    @Override
    public String getColumnName(int column) {
        try {
            return rsmd.getColumnName(column+1);
        } catch (SQLException e) {
            return null;
        }
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return getColumnName(columnIndex).equalsIgnoreCase("moyenne");
    }

    @Override
    public void setValueAt(Object aValue, int rowIndex, int columnIndex) {

        int cin=(int)data.get(rowIndex)[0];
        String nom=data.get(rowIndex)[1]+"";
        String prenom=data.get(rowIndex)[2]+"";
        double moyenne=Double.parseDouble(aValue+"");

        int a=manager.modifierEtudiant(cin,nom,prenom,moyenne);
        if (a>0){
            data.get(rowIndex)[columnIndex]=aValue;
        }
        else
            JOptionPane.showMessageDialog(null,"Erreur lors de la MAJ");

    }

    public void ajouterEtudiant(int cin, String nom, String prenom, double moyenne) {
        int a=manager.insertEtudiant(cin,nom,prenom,moyenne);
        if (a>0) {
        data.add(new Object[]{cin,nom,prenom,moyenne});
                //rerender
            fireTableDataChanged();
        }
            else{
                JOptionPane.showMessageDialog(null,"Erreur lors de l'inscription");
        }
    }
}