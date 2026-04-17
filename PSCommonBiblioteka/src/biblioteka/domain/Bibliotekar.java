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
public class Bibliotekar implements OpstiDomenskiObjekat,Serializable{
    private int idBibliotekar;
    private String ime;
    private String prezime;
    private String email;
    private String telefon;
    private String sifra;

    public Bibliotekar(String ime, String prezime, String email, String telefon, String sifra) {
        this.ime = ime;
        this.prezime = prezime;
        this.email = email;
        this.telefon = telefon;
        this.sifra = sifra;
    }

    public Bibliotekar(int idBibliotekar, String ime, String prezime, String email, String telefon, String sifra) {
        this.idBibliotekar = idBibliotekar;
        this.ime = ime;
        this.prezime = prezime;
        this.email = email;
        this.telefon = telefon;
        this.sifra = sifra;
    }
       public Bibliotekar() {
       }
    
    public int getIdBibliotekar() {
        return idBibliotekar;
    }

    public void setIdBibliotekar(int idBibliotekar) {
        this.idBibliotekar = idBibliotekar;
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

    public String getSifra() {
        return sifra;
    }

    public void setSifra(String sifra) {
        this.sifra = sifra;
    }

        @Override
    public String vratiImeKlase() {
        return "Bibliotekar";
    }
    
    @Override
    public String vratiVrednostiAtributa() {
        return "'" + ime + "', '" + prezime + "', '" + telefon +  "', '" + email + "', '" +  sifra + "'";   
    }

    @Override
    public boolean napuni(ResultSet rs) {
        try {
            this.idBibliotekar = rs.getInt("idBibliotekar");
            this.ime = rs.getString("ime");
            this.prezime = rs.getString("prezime");
            this.email = rs.getString("email");
            this.telefon = rs.getString("telefon");
            this.sifra = rs.getString("sifra");
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(Bibliotekar.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
    }
    
    @Override
    public String vratiUslovZaJednog(){
        return "email = '" + email + "' AND sifra = '" + sifra + "'";
    }
    
    @Override
    public String vratiUslovZaNadjiSlog() {
        StringBuilder sb = new StringBuilder("");
         sb.append(" idBibliotekar = ").append(idBibliotekar);
         return sb.toString();
    }
    
    @Override
    public String postaviVrednostiAtributa() {
         return "ime = '" + ime + "', prezime = '" + prezime + "'," + "email = '" + email + "', telefon = '" + telefon + "'";
    }

    

    @Override
    public boolean napuni(ResultSet rs, ResultSet rs1) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    

    

    @Override
    public String vratiUslovZaNadjiSlogove() {
         StringBuilder sb = new StringBuilder(" WHERE 1=1");
         
         if(idBibliotekar!=0){
              sb.append(" AND idBibliotekar = ").append(idBibliotekar);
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
          
          
         return sb.toString();
         
    }

    @Override
    public String vratiAtributPretrazivanja() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiNaziveAtributa() {
         return "ime, prezime, telefon, email, sifra";
    }

    @Override
    public void postaviID(int ID) {
        setIdBibliotekar(ID);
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
        return idBibliotekar + "| " + ime + " " + prezime;
    }

    

    



}
