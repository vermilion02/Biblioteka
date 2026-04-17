/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteka.tableModles;

import biblioteka.domain.Knjiga;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author bojan
 */
public class KnjigeTableModel extends AbstractTableModel{
    
    List<Knjiga> knjige = new ArrayList<Knjiga>();

    public KnjigeTableModel(List<Knjiga> knjige) {
        this.knjige = knjige;
    }
    
    
    @Override
    public int getRowCount() {
        if(knjige == null) return 0;
        return knjige.size();
    } 

    @Override
    public int getColumnCount() {
        return 5;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Knjiga knjiga = knjige.get(rowIndex);
        switch(columnIndex){
            case 0: return knjiga.getIdKnjiga();
            case 1: return knjiga.getNaziv();
            case 2: return knjiga.getAutor();
            case 3: return knjiga.getZanr();
            case 4: return knjiga.getIzdavac();
            default: throw new AssertionError();
        }
    }

    @Override
    public String getColumnName(int column) {
        switch(column){
            case 0: return "ID";
            case 1: return "Naziv";
            case 2: return "Autor";
            case 3: return "Zanr";
            case 4: return "Izdavac";
            default: throw new AssertionError();
        }
    }
 
 public void removeKnjiga(int row){
     knjige.remove(row);
     fireTableDataChanged();
 }
 
 public void updateKnjiga(int row, Knjiga promenjenaKnjiga){
    knjige.set(row, promenjenaKnjiga);
     fireTableRowsUpdated(row, row);
 }
    
 public Knjiga getKnjige(int row){
     return knjige.get(row);
 }
    
}
