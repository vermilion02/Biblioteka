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
public class Knjiga implements Serializable, OpstiDomenskiObjekat {
    private int idKnjiga;
    private String naziv;
    private String autor;
    private String zanr;
    private String izdavac;

    public Knjiga(String naziv, String autor, String zanr, String izdavac) {
        this.naziv = naziv;
        this.autor = autor;
        this.zanr = zanr;
        this.izdavac = izdavac;
    }

    public Knjiga(int idKnjiga, String naziv, String autor, String zanr, String izdavac) {
        this.idKnjiga = idKnjiga; 
        this.naziv = naziv;
        this.autor = autor;
        this.zanr = zanr;
        this.izdavac = izdavac;
    }

    public Knjiga() {
    }
    
    

    public int getIdKnjiga() {
        return idKnjiga;
    }

    public void setIdKnjiga(int idKnjiga) {
        this.idKnjiga = idKnjiga;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getZanr() {
        return zanr;
    }

    public void setZanr(String zanr) {
        this.zanr = zanr;
    }

    public String getIzdavac() {
        return izdavac;
    }

    public void setIzdavac(String izdavac) {
        this.izdavac = izdavac;
    }
    
    

    @Override
    public String vratiVrednostiAtributa() {
        return "'" + naziv + "', '" + autor + "', '" + zanr + "', '" + izdavac + "'";
    }

    @Override
    public String postaviVrednostiAtributa() {
         return "naziv = '" + naziv + "', autor = '" + autor + "'," + "zanr = '" + zanr + "', izdavac = '" + izdavac + "'";
    }

    @Override
    public String vratiImeKlase() {
        return "Knjiga";
    }

    @Override
    public boolean napuni(ResultSet rs, ResultSet rs1) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public boolean napuni(ResultSet rs) {
        try {
            this.idKnjiga = rs.getInt("idKnjiga");
            this.naziv = rs.getString("naziv");
            this.autor = rs.getString("autor");
            this.zanr = rs.getString("zanr");
            this.izdavac = rs.getString("izdavac");
            return true;

        } catch (SQLException ex) {
            Logger.getLogger(Knjiga.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }

    }

    @Override
    public String vratiUslovZaNadjiSlog() {
         StringBuilder sb = new StringBuilder("");
         sb.append(" idKnjiga = ").append(idKnjiga);
         return sb.toString();
         
    }

    @Override
    public String vratiUslovZaNadjiSlogove() {
        StringBuilder sb = new StringBuilder(" WHERE 1=1");
        
        if(idKnjiga!=0){
            sb.append(" AND idKnjiga = ").append(idKnjiga);
        }
        
         if (naziv != null && !naziv.isEmpty()) {
        sb.append(" AND naziv LIKE '%").append(naziv).append("%'");
         }
         
          if (autor != null && !autor.isEmpty()) {
        sb.append(" AND autor LIKE '%").append(autor).append("%'");
         }
        
           if (zanr != null && !zanr.isEmpty()) {
        sb.append(" AND zanr LIKE '%").append(zanr).append("%'");
         }
           
          if (izdavac != null && !izdavac.isEmpty()) {
        sb.append(" AND izdavac LIKE '%").append(izdavac).append("%'");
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
        return "naziv, autor, zanr, izdavac";
    }

    @Override
    public String toString() {
        return "ID: " + idKnjiga + ", naziv: " + naziv + ", autor: " + autor + ", zanr: " + zanr + ", izdavac: " + izdavac;
    }

    @Override
    public void postaviID(int ID) {
        setIdKnjiga(ID);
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
