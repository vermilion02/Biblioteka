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
public class ClanBiblioteke implements Serializable, OpstiDomenskiObjekat{
    private int idClanBiblioteke;
    private String ime;
    private String prezime;
    private String email;
    private String telefon;
    private int clanarina;
    private KategorijaClana kategorijaClana;


    public ClanBiblioteke() {
    }

    public ClanBiblioteke(int idClanBiblioteke, String ime, String prezime, String email, String telefon, int clanarina, KategorijaClana kategorijaClana) {
        this.idClanBiblioteke = idClanBiblioteke;
        this.ime = ime;
        this.prezime = prezime;
        this.email = email;
        this.telefon = telefon;
        this.clanarina = clanarina;
        this.kategorijaClana = kategorijaClana;
    }

    public int getIdClanBiblioteke() {
        return idClanBiblioteke;
    }

    public void setIdClanBiblioteke(int idClanBiblioteke) {
        this.idClanBiblioteke = idClanBiblioteke;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefon() {
        return telefon;
    }

    public void setTelefon(String telefon) {
        this.telefon = telefon;
    }

    public int getClanarina() {
        return clanarina;
    }

    public void setClanarina(int clanarina) {
        this.clanarina = clanarina;
    }

    public KategorijaClana getKategorijaClana() {
        return kategorijaClana;
    }

    public void setKategorijaClana(KategorijaClana kategorijaClana) {
        this.kategorijaClana = kategorijaClana;
    }

    @Override
    public String vratiVrednostiAtributa() {
        return "'" + ime + "', '" + prezime + "', '" + email + "', '" + telefon + "'" + "," + clanarina + "," + kategorijaClana.getIdKategorijaClana();
    }

    @Override
    public String postaviVrednostiAtributa() {
        return "ime = '" + ime + "', prezime = '" + prezime + "'," + "email = '" + email + "', telefon = '" + telefon + "', clanarina = " + clanarina + ", idKategorijaClana = " + kategorijaClana.getIdKategorijaClana();
    }

    @Override
    public String vratiImeKlase() {
        return "ClanBiblioteke";
    }

    @Override
    public boolean napuni(ResultSet rs, ResultSet rs1) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public boolean napuni(ResultSet rs) {
        try {
            this.idClanBiblioteke = rs.getInt("idClanBiblioteke");
            this.ime = rs.getString("ime");
            this.prezime = rs.getString("prezime");
            this.email = rs.getString("email");
            this.kategorijaClana = new KategorijaClana();
            this.kategorijaClana.setIdKategorijaClana(rs.getInt("idKategorijaClana"));
            this.clanarina = rs.getInt("clanarina");
            this.telefon = rs.getString("telefon");
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(ClanBiblioteke.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
    }

    @Override
    public String vratiUslovZaNadjiSlog() {
         StringBuilder sb = new StringBuilder("");
         sb.append(" idClanBiblioteke = ").append(idClanBiblioteke);
         return sb.toString();
    }

    @Override
    public String vratiUslovZaNadjiSlogove() {
   StringBuilder sb = new StringBuilder(" WHERE 1=1");
        
        if(idClanBiblioteke!=0){
            sb.append(" AND idClanBiblioteke = ").append(idClanBiblioteke);
        }
        
         if (ime != null && !ime.isEmpty()) {
        sb.append(" AND ime LIKE '%").append(ime).append("%'");
         }
         
          if (prezime != null && !prezime.isEmpty()) {
        sb.append(" AND prezime LIKE '%").append(prezime).append("%'");
         }
        
           if (email != null && !email.isEmpty()) {
        sb.append(" AND email LIKE '%").append(email).append("%'");
         }
           
          if (telefon != null && !telefon.isEmpty()) {
        sb.append(" AND telefon LIKE '%").append(telefon).append("%'");
         }
          
         if (kategorijaClana != null) {
        sb.append(" AND idKategorijaClana = ").append(kategorijaClana.getIdKategorijaClana());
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
        return "ime, prezime, email, telefon, clanarina, idKategorijaClana";
    }

    @Override
    public void postaviID(int ID) {
        setIdClanBiblioteke(ID);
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

    @Override
    public String toString() {
        return idClanBiblioteke + "| " + ime + " " + prezime;
    }
    
    
    
}
