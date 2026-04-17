/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteka.tableModles;

import biblioteka.domain.ClanBiblioteke;
import biblioteka.domain.Pozajmica;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author bojan
 */
public class PozajmiceTableModel extends AbstractTableModel {
    List<Pozajmica> pozajmice = new ArrayList<Pozajmica>();

    public PozajmiceTableModel(List<Pozajmica> pozajmice ) {
        this.pozajmice = pozajmice;
    }
    
    
    @Override
    public int getRowCount() {
        if(pozajmice == null) return 0;
        return pozajmice.size();
    }

    @Override
    public int getColumnCount() {
        return 6;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Pozajmica pozajmica = pozajmice.get(rowIndex);
        switch(columnIndex){
            case 0: return pozajmica.getIdPozajmice();
            case 1: return pozajmica.getDatum();
            case 2: return pozajmica.getRokVracanja();
            case 3: return pozajmica.getStatus();
            case 4: return pozajmica.getBibliotekar();
            case 5: return pozajmica.getClanBiblioteke();
            default: throw new AssertionError();
        }
        
    }

    @Override
    public String getColumnName(int column) {
        switch(column){
            case 0: return "ID";
            case 1: return "Datum kreiranja";
            case 2: return "Rok vracanja";
            case 3: return "Status";
            case 4: return "Bibliotekar";
            case 5: return "Clan biblioteke";
            default: throw new AssertionError();
        }
    }
    
   public void removePozajmica(int row){
     pozajmice.remove(row);
     fireTableDataChanged();
    }
 
 public void updatePozajmica(int row, Pozajmica promenjenaPozajmica){
     pozajmice.set(row, promenjenaPozajmica);
     fireTableRowsUpdated(row, row);
 }
    
    public Pozajmica getPozajmica(int row){
        return pozajmice.get(row);
    }
}
