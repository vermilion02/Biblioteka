/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteka.domain;

import java.io.Serializable;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author bojan
 */
public class Pozajmica implements Serializable,OpstiDomenskiObjekat {
    private int idPozajmice;
    private LocalDate datum;
    private LocalDate rokVracanja;
    private Bibliotekar bibliotekar;
    private ClanBiblioteke clanBiblioteke;
    private String status;
    private ArrayList<StavkaPozajmice> stavke;

    public Pozajmica() {
        stavke = new ArrayList<StavkaPozajmice>();
    }

    public int getIdPozajmice() {
        return idPozajmice;
    }

    public void setIdPozajmice(int idPozajmice) {
        this.idPozajmice = idPozajmice;
    }

    public LocalDate getDatum() {
        return datum;
    }

    public void setDatum(LocalDate datum) {
        this.datum = datum;
    }

    public LocalDate getRokVracanja() {
        return rokVracanja;
    }

    public void setRokVracanja(LocalDate rokVracanja) {
        this.rokVracanja = rokVracanja;
    }

    public Bibliotekar getBibliotekar() {
        return bibliotekar;
    }

    public void setBibliotekar(Bibliotekar bibliotekar) {
        this.bibliotekar = bibliotekar;
    }

    public ClanBiblioteke getClanBiblioteke() {
        return clanBiblioteke;
    }

    public void setClanBiblioteke(ClanBiblioteke clanBiblioteke) {
        this.clanBiblioteke = clanBiblioteke;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public ArrayList<StavkaPozajmice> getStavke() {
        return stavke;
    }

    public void setStavke(ArrayList<StavkaPozajmice> stavke) {
        this.stavke = stavke;
    }

    @Override
    public String vratiVrednostiAtributa() {
    StringBuilder sb = new StringBuilder();
    sb.append("'").append(status).append("', "); 
    sb.append("'").append(datum.toString()).append("', "); 
    sb.append("'").append(rokVracanja.toString()).append("', "); 
    sb.append(bibliotekar.getIdBibliotekar()).append(", "); 
    sb.append(clanBiblioteke.getIdClanBiblioteke()); 
    return sb.toString();
    }

    @Override
    public String postaviVrednostiAtributa() {
        return "status ='" + status + "', idBibliotekar = " + bibliotekar.getIdBibliotekar() + ", idClanBiblioteke = " + clanBiblioteke.getIdClanBiblioteke();
    }

    @Override
    public String vratiImeKlase() {
        return "Pozajmica";
    }

    @Override
    public boolean napuni(ResultSet rs, ResultSet rs1) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public boolean napuni(ResultSet rs) {
       
        try {
            Bibliotekar b = new Bibliotekar();
            b.setIdBibliotekar(rs.getInt("b.idBibliotekar"));
            b.setIme(rs.getString("imeB"));
            b.setPrezime(rs.getString("prezimeB"));
            b.setEmail(rs.getString("emailB"));
            b.setSifra(rs.getString("b.sifra"));
            b.setTelefon(rs.getString("telefonB"));
            
            ClanBiblioteke c = new ClanBiblioteke();
            c.setIdClanBiblioteke(rs.getInt("c.idClanBiblioteke"));
            c.setIme(rs.getString("imeC"));
            c.setPrezime(rs.getString("prezimeC"));
            c.setEmail(rs.getString("emailC"));
            c.setTelefon(rs.getString("telefonC"));
            
            this.idPozajmice = rs.getInt("p.idPozajmice");
            this.datum = rs.getDate("p.datum").toLocalDate();
            this.rokVracanja = rs.getDate("p.rokVracanja").toLocalDate();
            this.status = rs.getString("p.status");
            this.bibliotekar = b;
            this.clanBiblioteke = c;
        } catch (SQLException ex) {
            Logger.getLogger(Pozajmica.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
     
        return true;
    }

    @Override
    public String vratiUslovZaNadjiSlog() {
        StringBuilder sb = new StringBuilder("");
         sb.append(" idPozajmice = ").append(idPozajmice);
         return sb.toString();
    }

    @Override
    public String vratiUslovZaNadjiSlogove() {
        StringBuilder sb = new StringBuilder(" WHERE 1=1 ");
        if(idPozajmice != 0){
            sb.append("AND idPozajmice = ").append(idPozajmice);
        }
        if(datum != null){
           DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
           sb.append(" AND datum = '").append(datum.format(formatter)).append("'");
        }
        
        if(rokVracanja != null){
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            sb.append(" AND rokVracanja = '").append(rokVracanja.format(formatter)).append("'");
        }
        
        if(status != null && !status.isEmpty()){
            //sb.append(" AND status LIKE '%").append(status).append("%'");
             sb.append(" AND status = '").append(status).append("'");
        }
        
        if(bibliotekar!= null && bibliotekar.getIdBibliotekar()!=0){
              sb.append(" AND b.idBibliotekar = ").append(bibliotekar.getIdBibliotekar());
         }
         
          if (bibliotekar!= null && bibliotekar.getIme() != null && !bibliotekar.getIme().isEmpty()) {
         sb.append(" AND b.ime LIKE '%").append(bibliotekar.getIme()).append("%'");
         }
         
        if (bibliotekar!= null && bibliotekar.getPrezime() != null && !bibliotekar.getPrezime().isEmpty()) {
        sb.append(" AND b.prezime LIKE '%").append(bibliotekar.getPrezime()).append("%'");
         }
        
          if(clanBiblioteke != null && clanBiblioteke.getIdClanBiblioteke()!=0){
            sb.append(" AND c.idClanBiblioteke = ").append(clanBiblioteke.getIdClanBiblioteke());
        }
        
         if (clanBiblioteke != null && clanBiblioteke.getIme() != null && !clanBiblioteke.getIme().isEmpty()) {
        sb.append(" AND c.ime LIKE '%").append(clanBiblioteke.getIme()).append("%'");
         }
         
          if ( clanBiblioteke != null && clanBiblioteke.getPrezime() != null && !clanBiblioteke.getPrezime().isEmpty()) {
        sb.append(" AND c.prezime LIKE '%").append(clanBiblioteke.getPrezime()).append("%'");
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
         return "status, datum, rokVracanja, idBibliotekar, idClanBiblioteke";
    }

    @Override
    public void postaviID(int ID) {
       this.idPozajmice = ID;
    }

    @Override
    public String vratiAlijas() {
        return "p";
    }

    @Override
    public String vratiJoin() {
        return "JOIN bibliotekar b ON p.idBibliotekar = b.idBibliotekar " +
               "JOIN clanBiblioteke c ON p.idClanBiblioteke = c.idClanBiblioteke";
    }

    @Override
    public String vratiSelectZaSlozeniSlog() {
        return "p.idPozajmice, p.datum, p.rokVracanja, p.status, " +
           "b.idBibliotekar, b.ime AS imeB, b.prezime AS prezimeB, b.email AS emailB, b.telefon AS telefonB, b.sifra, " +
           "c.idClanBiblioteke, c.ime AS imeC, c.prezime AS prezimeC, c.email AS emailC, c.telefon AS telefonC";
    }
    
    
}
