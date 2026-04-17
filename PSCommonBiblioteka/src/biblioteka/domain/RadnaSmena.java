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
public class RadnaSmena implements Serializable,OpstiDomenskiObjekat{
    private int idRadnaSmena;
    private String naziv;
    private String vremeOd;
    private String vremeDo;

    public RadnaSmena() {
    }
   
    
    public RadnaSmena(String naziv, String vremeOd, String vremeDo) {
        this.naziv = naziv;
        this.vremeOd = vremeOd;
        this.vremeDo = vremeDo;
    }

    public RadnaSmena(int idRadnaSmena, String naziv, String vremeOd, String vremeDo) {
        this.idRadnaSmena = idRadnaSmena;
        this.naziv = naziv;
        this.vremeOd = vremeOd;
        this.vremeDo = vremeDo;
    }

    public int getIdRadnaSmena() {
        return idRadnaSmena;
    }

    public void setIdRadnaSmena(int idRadnaSmena) {
        this.idRadnaSmena = idRadnaSmena;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public String getVremeOd() {
        return vremeOd;
    }

    public void setVremeOd(String vremeOd) {
        this.vremeOd = vremeOd;
    }

    public String getVremeDo() {
        return vremeDo;
    }

    public void setVremeDo(String vremeDo) {
        this.vremeDo = vremeDo;
    }

    @Override
    public String vratiVrednostiAtributa() {
         return "'" + naziv + "', '" + vremeOd + "', '" + vremeDo + "'";
    }

    @Override
    public String postaviVrednostiAtributa() {
        return "naziv = '" + naziv + "', vremeOd = '" + vremeOd + "'," + "vremeDo = '" + vremeDo + "'";
    }

    @Override
    public String vratiImeKlase() {
        return "RadnaSmena";
    }

    @Override
    public boolean napuni(ResultSet rs, ResultSet rs1) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public boolean napuni(ResultSet rs) {
        try {
            this.idRadnaSmena = rs.getInt("idRadnaSmena");
            this.naziv = rs.getString("naziv");
            this.vremeOd = rs.getString("vremeOd");
            this.vremeDo = rs.getString("vremeDo");
        } catch (SQLException ex) {
            Logger.getLogger(RadnaSmena.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
        return true;
    }

    @Override
    public String vratiUslovZaNadjiSlog() {
         StringBuilder sb = new StringBuilder("");
         sb.append(" idRadnaSmena = ").append(idRadnaSmena);
         return sb.toString();
    }

    @Override
    public String vratiUslovZaNadjiSlogove() {
        StringBuilder sb = new StringBuilder(" WHERE 1=1");
        
        if(idRadnaSmena!=0){
            sb.append(" AND idRadnaSmena = ").append(idRadnaSmena);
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
        return "naziv, vremeOd, vremeDo";
    }

    @Override
    public void postaviID(int ID) {
        setIdRadnaSmena(ID);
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
