/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteka.tableModles;

import biblioteka.domain.ClanBiblioteke;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author bojan
 */
public class ClanoviTableModel extends AbstractTableModel{
    List<ClanBiblioteke> clanovi = new ArrayList<>();

    public ClanoviTableModel(List<ClanBiblioteke> clanovi) {
        this.clanovi = clanovi;
    }
    
    @Override
    public int getRowCount() {
        if(clanovi == null) return 0;
        return clanovi.size();
    }

    @Override
    public int getColumnCount() {
        return 7;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        ClanBiblioteke clan = clanovi.get(rowIndex);
        switch(columnIndex){
            case 0: return clan.getIdClanBiblioteke();
            case 1: return clan.getIme();
            case 2: return clan.getPrezime();
            case 3: return clan.getEmail();
            case 4: return clan.getTelefon();
            case 5: return clan.getKategorijaClana().getNaziv();
            case 6: return clan.getClanarina();
            default: throw new AssertionError();
        }
    }

    @Override
    public String getColumnName(int column) {
            switch(column){
            case 0: return "ID";
            case 1: return "Ime";
            case 2: return "Prezime";
            case 3: return "Email";
            case 4: return "Telefon";
            case 5: return "Kategorija";
            case 6: return "Članarina";
            default: throw new AssertionError();
        }
    }
    
     public void removeClan(int row){
     clanovi.remove(row);
     fireTableDataChanged();
 }
 
 public void updateClan(int row, ClanBiblioteke promenjenClan){
    clanovi.set(row, promenjenClan);
     fireTableRowsUpdated(row, row);
 }
    
 public ClanBiblioteke getClan(int row){
     return clanovi.get(row);
 }
    
}
