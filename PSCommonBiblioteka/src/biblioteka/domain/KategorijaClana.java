/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteka.domain;

import java.io.Serializable;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author bojan
 */
public class KategorijaClana implements Serializable, OpstiDomenskiObjekat{
    private int idKategorijaClana;
    private String naziv;
    private float popust;
    private String opis;
    private int maxKnjiga;

    public KategorijaClana(String naziv, float popust, String opis, int maxKnjiga) {
        this.naziv = naziv;
        this.popust = popust;
        this.opis = opis;
        this.maxKnjiga = maxKnjiga;
    }

    public KategorijaClana(int idKategorijaClana, String naziv, float popust, String opis, int maxKnjiga) {
        this.idKategorijaClana = idKategorijaClana;
        this.naziv = naziv;
        this.popust = popust;
        this.opis = opis;
        this.maxKnjiga = maxKnjiga;
    }

    public KategorijaClana() {
    }
    
    

    public int getIdKategorijaClana() {
        return idKategorijaClana;
    }

    public void setIdKategorijaClana(int idKategorijaClana) {
        this.idKategorijaClana = idKategorijaClana;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public float getPopust() {
        return popust;
    }

    public void setPopust(float popust) {
        this.popust = popust;
    }

    public String getOpis() {
        return opis;
    }

    public void setOpis(String opis) {
        this.opis = opis;
    }

    public int getMaxKnjiga() {
        return maxKnjiga;
    }

    public void setMaxKnjiga(int maxKnjiga) {
        this.maxKnjiga = maxKnjiga;
    }

    @Override
    public String vratiVrednostiAtributa() {
       return "'" + naziv + "', " + popust + ", '" + opis + "' ," + maxKnjiga; 
    }

    @Override
    public String postaviVrednostiAtributa() {
      return "naziv = '" + naziv + "', opis = '" + opis + "'," + "popust = " + popust + ",maxKnjiga = " + maxKnjiga;
    }

    @Override
    public String vratiImeKlase() {
        return "KategorijaClana";
    }

    @Override
    public boolean napuni(ResultSet rs, ResultSet rs1) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public boolean napuni(ResultSet rs) {
        try {
            this.idKategorijaClana = rs.getInt("idKategorijaClana");
            this.naziv = rs.getString("naziv");
            this.popust = rs.getFloat("popust");
            this.maxKnjiga = rs.getInt("maxKnjiga");
            this.opis = rs.getString("opis");
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(KategorijaClana.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }

    }

    @Override
    public String vratiUslovZaNadjiSlog() {
        return "idKategorijaClana = " + idKategorijaClana;
    }

    @Override
    public String vratiUslovZaNadjiSlogove() {
        StringBuilder sb = new StringBuilder(" WHERE 1=1");
        
        if(idKategorijaClana!=0){
            sb.append(" AND idKategorijaClana = ").append(idKategorijaClana);
        }
        
         if (naziv != null && !naziv.isEmpty()) {
        sb.append(" AND naziv LIKE '%").append(naziv).append("%'");
         }
         return sb.toString();
    }

    @Override
    public String vratiAtributPretrazivanja() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiUslovZaJednog() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiNaziveAtributa() {
        return "naziv, popust, opis, maxKnjiga";
    }

    @Override
    public String toString() {
        return naziv;
    }

    @Override
    public int hashCode() {
        int hash = 3;
        return hash;
    }

    @Override
    public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof KategorijaClana)) return false;
    KategorijaClana that = (KategorijaClana) o;
    return this.getIdKategorijaClana() == that.getIdKategorijaClana();
    }

    @Override
    public void postaviID(int ID) {
        setIdKategorijaClana(ID);
    }

    @Override
    public String vratiAlijas() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiJoin() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiSelectZaSlozeniSlog() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    
    
}
