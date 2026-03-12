package Addapter;

import DataBase.ArticleManager;

import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;

public class ArticleTableModel extends AbstractTableModel {
    ResultSetMetaData rsmd;
    ArrayList<Object[]> data = new ArrayList<>();
    ArticleManager manager;

    public ArticleTableModel(ResultSet rs, ArticleManager manager) {
        this.manager = manager;
        try {
            rsmd = rs.getMetaData();
            while (rs.next()) {
                Object[] ligne = new Object[rsmd.getColumnCount()];
                for (int i = 0; i < rsmd.getColumnCount(); i++) {
                    ligne[i] = rs.getObject(i + 1);
                }
                data.add(ligne);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int getRowCount() {
        return data.size();
    }

    @Override
    public int getColumnCount() {
        try {
            return rsmd.getColumnCount();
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
            return rsmd.getColumnName(column + 1);
        } catch (SQLException e) {
            return null;
        }
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return getColumnName(columnIndex).equalsIgnoreCase("nom") || getColumnName(columnIndex).equalsIgnoreCase("quantite");
    }

    @Override
    public void setValueAt(Object aValue, int rowIndex, int columnIndex) {
        int idArticle = (int) data.get(rowIndex)[0];
        String nom = data.get(rowIndex)[1] + "";
        double quantite = Double.parseDouble(data.get(rowIndex)[2] + "");
        String description = data.get(rowIndex)[3] + "";

        if (columnIndex == 1) {
            nom = aValue + "";
        } else if (columnIndex == 2) {
            quantite = Double.parseDouble(aValue + "");
        }

        int a = manager.modifierArticle(idArticle, nom, quantite, description);
        if (a > 0) {
            data.get(rowIndex)[columnIndex] = aValue;
        } else {
            JOptionPane.showMessageDialog(null, "Erreur lors de la MAJ");
        }
    }

    public void ajouterArticle(int idArticle, String nom, double quantite, String description) {
        int a = manager.insertArticle(idArticle, nom, quantite, description);
        if (a > 0) {
            data.add(new Object[]{idArticle, nom, quantite, description});
            fireTableDataChanged();
        } else {
            JOptionPane.showMessageDialog(null, "Erreur lors de l'inscription");
        }
    }
}
