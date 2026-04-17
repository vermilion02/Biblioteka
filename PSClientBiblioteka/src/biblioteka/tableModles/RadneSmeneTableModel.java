/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteka.tableModles;

import biblioteka.domain.Knjiga;
import biblioteka.domain.RadnaSmena;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author bojan
 */
public class RadneSmeneTableModel extends AbstractTableModel {

     List<RadnaSmena> smene = new ArrayList<RadnaSmena>();

    public RadneSmeneTableModel(List<RadnaSmena> smene) {
        this.smene = smene;
    }
     
     
    @Override
    public int getRowCount() {
        if(smene == null) return 0;
        return smene.size();
    }

    @Override
    public int getColumnCount() {
        return 4;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        RadnaSmena smena = smene.get(rowIndex);
        switch(columnIndex){
            case 0: return smena.getIdRadnaSmena();
            case 1: return smena.getNaziv();
            case 2: return smena.getVremeOd();
            case 3: return smena.getVremeDo();
            default: throw new AssertionError();
        }
    }

    @Override
    public String getColumnName(int column) {
         switch(column){
            case 0: return "ID";
            case 1: return "Naziv";
            case 2: return "Vreme od";
            case 3: return "Vreme do";
            default: throw new AssertionError();
        }
    }
    
    public void removeRadnaSmena(int row){
     smene.remove(row);
     fireTableDataChanged();
 }
 
 public void updateRadnaSmena(int row, RadnaSmena promenjenaSmena){
     smene.set(row, promenjenaSmena);
     fireTableRowsUpdated(row, row);
 }
    
 public RadnaSmena getRadnaSmena(int row){
     return smene.get(row);
 }
    
    
}
