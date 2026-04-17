/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteka.domain;

import java.io.Serializable;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author bojan
 */
public class StavkaPozajmice implements Serializable,OpstiDomenskiObjekat{
    private Pozajmica pozajmica;
    private int rb;
    private LocalDate datumVracanja;
    private Knjiga knjiga;
    private String status = "pozajmljena";


    public StavkaPozajmice(Pozajmica pozajmica, LocalDate datumVracanja, Knjiga knjiga) {
        this.pozajmica = pozajmica;
        this.datumVracanja = datumVracanja;
        this.knjiga = knjiga;
    }

    public StavkaPozajmice(Pozajmica pozajmica, int rb, LocalDate datumVracanja, Knjiga knjiga) {
        this.pozajmica = pozajmica;
        this.rb = rb;
        this.datumVracanja = datumVracanja;
        this.knjiga = knjiga;
    }

    public StavkaPozajmice() {
    }
    
    

    public Pozajmica getPozajmica() {
        return pozajmica;
    }

    public void setPozajmica(Pozajmica pozajmica) {
        this.pozajmica = pozajmica;
    }

    public int getRb() {
        return rb;
    }

    public void setRb(int rb) {
        this.rb = rb;
    }

    public LocalDate getDatumVracanja() {
        return datumVracanja;
    }

    public void setDatumVracanja(LocalDate datumVracanja) {
        this.datumVracanja = datumVracanja;
    }

    public Knjiga getKnjiga() {
        return knjiga;
    }

    public void setKnjiga(Knjiga knjiga) {
        this.knjiga = knjiga;
    }
    
    
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String vratiVrednostiAtributa() {
    StringBuilder sb = new StringBuilder();
    sb.append(pozajmica.getIdPozajmice()).append(", ");
    sb.append(rb).append(", ");
    sb.append("'").append(status).append("', ");
    sb.append(datumVracanja != null ? "'" + datumVracanja.toString() + "'" : "NULL").append(", ");
    sb.append(knjiga.getIdKnjiga());
  
    return sb.toString();    
    }

    @Override
    public String postaviVrednostiAtributa() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiImeKlase() {
        return "StavkaPozajmice";
    }

    @Override
    public boolean napuni(ResultSet rs, ResultSet rs1) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public boolean napuni(ResultSet rs) {
        try {
            Knjiga k = new Knjiga();
            k.setIdKnjiga(rs.getInt("k.idKnjiga"));
            k.setNaziv(rs.getString("k.naziv"));
            k.setAutor(rs.getString("k.autor"));
            k.setZanr(rs.getString("k.zanr"));
            k.setIzdavac(rs.getString("k.izdavac"));
            
            this.rb = rs.getInt("sp.rb");
            this.knjiga = k;
            this.status = rs.getString("sp.status");
            Date datumProvara = rs.getDate("sp.datumVracanja");
            if(datumProvara != null){
                this.datumVracanja = rs.getDate("sp.datumVracanja").toLocalDate();
            }
            else{
                this.datumVracanja = null;
            }
        } catch (SQLException ex) {
            Logger.getLogger(StavkaPozajmice.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
        return true;
    }

    @Override
    public String vratiUslovZaNadjiSlog() {
            StringBuilder sb = new StringBuilder("");
         sb.append(" idPozajmice = ").append(pozajmica.getIdPozajmice());
         return sb.toString();
    }

    @Override
    public String vratiUslovZaNadjiSlogove() {
        StringBuilder sb = new StringBuilder(" WHERE sp.idPozajmice = " + pozajmica.getIdPozajmice());
        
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
         return "idPozajmice, rb, status ,datumVracanja, idKnjiga";
    }

    @Override
    public void postaviID(int ID) {
        setRb(ID);
    }

    @Override
    public String vratiAlijas() {
        return "sp";
    }

    @Override
    public String vratiJoin() {
        return "JOIN knjiga k ON k.idKnjiga = sp.idKnjiga";
    }

    @Override
    public String vratiSelectZaSlozeniSlog() {
       return  "sp.idPozajmice, sp.rb, sp.status, sp.datumVracanja, " +
               "k.idKnjiga, k.naziv, k.autor, k.zanr, k.izdavac";
    }

    
    
    
    
    
    
}
