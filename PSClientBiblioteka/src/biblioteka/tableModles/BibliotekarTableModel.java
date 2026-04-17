/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteka.tableModles;

import biblioteka.domain.Bibliotekar;
import biblioteka.domain.ClanBiblioteke;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author bojan
 */
public class BibliotekarTableModel extends AbstractTableModel{
    List <Bibliotekar> bibliotekari = new ArrayList<Bibliotekar>();

    public BibliotekarTableModel(List <Bibliotekar> bibliotekari) {
        this.bibliotekari = bibliotekari;
    }
    
    
    
    @Override
    public int getRowCount() {
        if(bibliotekari == null) return 0;
        return bibliotekari.size();
    }

    @Override
    public int getColumnCount() {
        return 5;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Bibliotekar bibliotekar = bibliotekari.get(rowIndex);
        switch (columnIndex) {
            case 0: return bibliotekar.getIdBibliotekar();
            case 1: return bibliotekar.getIme();
            case 2: return bibliotekar.getPrezime();
            case 3: return bibliotekar.getTelefon();
            case 4: return bibliotekar.getEmail();
            default:
                throw new AssertionError();
        }
    }

    @Override
    public String getColumnName(int column) {
        switch(column){
            case 0: return "ID";
            case 1: return "Ime";
            case 2: return "Prezime";
            case 3: return "Telefon";
            case 4: return "Email";
            default:
                throw new AssertionError();
        }
    }
    
    
    public void removeBibliotekar(int row){
     bibliotekari.remove(row);
     fireTableDataChanged();
 }
 
 public void updateBibliotekar(int row, Bibliotekar promenjeniBibliotekar){
    bibliotekari.set(row, promenjeniBibliotekar);
     fireTableRowsUpdated(row, row);
 }
    
 public Bibliotekar getBibliotekar(int row){
     return bibliotekari.get(row);
 }
    
}
