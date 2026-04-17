/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package biblioteka.domain;
import java.sql.*; 
/**
 *
 * @author bojan
 */
public interface OpstiDomenskiObjekat {
    
  
    String vratiVrednostiAtributa();
    String postaviVrednostiAtributa();
    String vratiImeKlase();
    boolean napuni(ResultSet rs, ResultSet rs1);
    boolean napuni(ResultSet rs);
    String vratiUslovZaNadjiSlog();
    String vratiUslovZaNadjiSlogove();
    String vratiAtributPretrazivanja();
    String vratiUslovZaJednog();
    String vratiNaziveAtributa();
    void postaviID(int ID);
    String vratiAlijas();
    String vratiJoin();
    String vratiSelectZaSlozeniSlog();
}
