/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteka.tableModles;

import biblioteka.domain.Knjiga;
import biblioteka.domain.StavkaPozajmice;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author bojan
 */
public class StavkaTableModel extends AbstractTableModel {
    List<StavkaPozajmice> stavke = new ArrayList<StavkaPozajmice>();

    public StavkaTableModel(List<StavkaPozajmice> stavke) {
        this.stavke = stavke;
    }
    
    
    @Override
    public int getRowCount() {
        if(stavke == null) return 0;
        return stavke.size();
    }

    @Override
    public int getColumnCount() {
        return 4;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        StavkaPozajmice stavka = stavke.get(rowIndex);
        switch(columnIndex){
            case 0: return stavka.getRb();
            case 1: return stavka.getKnjiga().getIdKnjiga() + "| " + stavka.getKnjiga().getNaziv() + ", " + stavka.getKnjiga().getAutor();
            case 2: return stavka.getStatus();
            case 3: return stavka.getDatumVracanja();
            default: throw new AssertionError();
            
        }
    }

    @Override
    public String getColumnName(int column) {
        switch(column){
            case 0: return "Redni broj";
            case 1: return "Knjiga";
            case 2: return "Status";
            case 3: return "Datum vracanja";
            default: throw new AssertionError();
        }
    }
    
  public void removeStavka(int row){
     stavke.remove(row);
     fireTableDataChanged();
 }
 
 public void updateStavka(int row, StavkaPozajmice promenjenaStavka){
    stavke.set(row, promenjenaStavka);
     fireTableRowsUpdated(row, row);
 }
    
 public StavkaPozajmice getStavka(int row){
     return stavke.get(row);
 }
 
  public void addStavka(StavkaPozajmice s) {
        stavke.add(s);
        fireTableDataChanged();
    }
    
}
