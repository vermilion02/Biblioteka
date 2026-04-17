/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteka.tableModles;

import biblioteka.domain.KategorijaClana;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author bojan
 */
public class KategorijeTableModel extends AbstractTableModel{
    
     List<KategorijaClana> kategorije= new ArrayList<KategorijaClana>();

    public KategorijeTableModel(List<KategorijaClana> kategorije) {
        this.kategorije = kategorije;
    }
     
    @Override
    public int getRowCount() {
        if(kategorije == null) return 0;
        return kategorije.size();
    }

    @Override
    public int getColumnCount() {
        return 5;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
         KategorijaClana kategorija = kategorije.get(rowIndex);
        switch(columnIndex){
            case 0: return kategorija.getIdKategorijaClana();
            case 1: return kategorija.getNaziv();
            case 2: return Math.round(kategorija.getPopust() * 100) + "%";
            case 3: return kategorija.getMaxKnjiga();
            case 4: return kategorija.getOpis();
            default: throw new AssertionError();
        }
    }

    @Override
    public String getColumnName(int column) {
             switch(column){
            case 0: return "ID";
            case 1: return "Naziv";
            case 2: return "Popust";
            case 3: return "Maksimalni broj knjiga";
            case 4: return "Opis";
            default: throw new AssertionError();
        }
    }
    
     public void removeKategorija(int row){
     kategorije.remove(row);
     fireTableDataChanged();
 }
 
 public void updateKategorija(int row, KategorijaClana promenjenaKategorija){
    kategorije.set(row, promenjenaKategorija);
     fireTableRowsUpdated(row, row);
 }
    
  public KategorijaClana getKategorije(int row){
     return kategorije.get(row);
 }
  
  
}
