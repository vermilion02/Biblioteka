/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteka.logic;

import biblioteka.domain.Bibliotekar;
import biblioteka.domain.ClanBiblioteke;
import biblioteka.domain.KategorijaClana;
import biblioteka.domain.Knjiga;
import biblioteka.domain.Pozajmica;
import biblioteka.domain.RadnaSmena;
import biblioteka.so.OpstaSO;
import biblioteka.so.SOKreirajBibliotekar;
import biblioteka.so.SOKreirajClanBiblioteke;
import biblioteka.so.SOKreirajKategorijaClana;
import biblioteka.so.SOKreirajKnjiga;
import biblioteka.so.SOKreirajPozajmica;
import biblioteka.so.SOObrisiBibliotekar;
import biblioteka.so.SOObrisiClanBiblioteke;
import biblioteka.so.SOObrisiKategorijaClana;
import biblioteka.so.SOObrisiKnjiga;
import biblioteka.so.SOObrisiPozajmica;
import biblioteka.so.SOObrisiRadnaSmena;
import biblioteka.so.SOPrijaviBibliotekar;
import biblioteka.so.SOPromeniBibliotekar;
import biblioteka.so.SOPromeniClanBiblioteke;
import biblioteka.so.SOPromeniKategorijaClana;
import biblioteka.so.SOPromeniKnjiga;
import biblioteka.so.SOPromeniPozajmica;
import biblioteka.so.SOPromeniRadnaSmena;
import biblioteka.so.SOUbaciRadnaSmena;
import biblioteka.so.SOVratiListuBibliotekar;
import biblioteka.so.SOVratiListuClanBiblioteke;
import biblioteka.so.SOVratiListuKategorijaClana;
import biblioteka.so.SOVratiListuKnjiga;
import biblioteka.so.SOVratiListuPozajmica;
import biblioteka.so.SOVratiLisuRadnaSmena;
import java.util.ArrayList;

/**
 *
 * @author bojan
 */
public class Controller {
    private static Controller instance;
    private Bibliotekar prijavljeni;

    public Controller() {
    }
    
     public static Controller getInstance() {
        if (instance == null) {
            instance = new Controller();
        }
        return instance;
    }
    
   public Bibliotekar prijaviBibliotekar(Bibliotekar bibliotekar) throws Exception{
       OpstaSO prijaviBibliotekarSO = new SOPrijaviBibliotekar();
       Bibliotekar bibliotekarP = (Bibliotekar) prijaviBibliotekarSO.execute(bibliotekar);
       prijavljeni = bibliotekarP;
       return bibliotekarP;
   }
     
    public void kreirajBibliotekar(Bibliotekar bibliotekar) throws Exception{
        OpstaSO kreirajBibliotekarSO = new SOKreirajBibliotekar();
        kreirajBibliotekarSO.execute(bibliotekar);
    }
    
    public void kreirajKnjiga(Knjiga knjiga) throws Exception{
        OpstaSO kreirajKnjigaSO = new SOKreirajKnjiga();
        kreirajKnjigaSO.execute(knjiga);
    }
    
    public ArrayList<Knjiga> vratiListuSviKnjiga(Knjiga knjiga) throws Exception{
        OpstaSO vratiListuSviKnjigaSO = new SOVratiListuKnjiga();
        return (ArrayList<Knjiga>) vratiListuSviKnjigaSO.execute(knjiga);
    }
    
    public void obrisiKnjgia(Knjiga knjiga) throws Exception{
        OpstaSO obrisiKnjigaSO = new SOObrisiKnjiga();
        obrisiKnjigaSO.execute(knjiga);
    }
    
    public void promeniKnjiga(Knjiga knjiga) throws Exception{
        OpstaSO promeniKnjigaSO = new SOPromeniKnjiga();
        promeniKnjigaSO.execute(knjiga);
    }
    
    public void kreirajKategorijaClana(KategorijaClana kategorijaClana) throws Exception{
        OpstaSO kreirajKategorijaClanaSO = new SOKreirajKategorijaClana();
        kreirajKategorijaClanaSO.execute(kategorijaClana);
    }
    
      public ArrayList<KategorijaClana> vratiListuKategorijaClana(KategorijaClana kategorijaClana) throws Exception{
        OpstaSO vratiListuKategorijaClanaSO = new SOVratiListuKategorijaClana();
        return (ArrayList<KategorijaClana>) vratiListuKategorijaClanaSO.execute(kategorijaClana);
    }
      
     public void obrisiKategorijaClana(KategorijaClana kategorijaClana) throws Exception{
        OpstaSO obrisiKategorijaClanaSO = new SOObrisiKategorijaClana();
        obrisiKategorijaClanaSO.execute(kategorijaClana);
    }
     
     public void promeniKategorijaClana (KategorijaClana kategorijaClana) throws Exception{
        OpstaSO promeniKategorijaClanaSO = new SOPromeniKategorijaClana();
        promeniKategorijaClanaSO.execute(kategorijaClana);
    }
     
    public void kreirajClanBiblioteke(ClanBiblioteke clanBiblioteke) throws Exception{
        OpstaSO kreirajClanBibiliotekeSO = new SOKreirajClanBiblioteke();
        kreirajClanBibiliotekeSO.execute(clanBiblioteke);
    }
    
        public ArrayList<ClanBiblioteke> vratiListuClanBiblioteke(ClanBiblioteke clanBiblioteke) throws Exception{
        OpstaSO vratiListuClanBibliotekeSO = new SOVratiListuClanBiblioteke();
        return (ArrayList<ClanBiblioteke>) vratiListuClanBibliotekeSO.execute(clanBiblioteke);
    }
        
       public void obrisiClanBiblioteke(ClanBiblioteke clanBiblioteke) throws Exception{
        OpstaSO obrisiClanBibliotekeSO = new SOObrisiClanBiblioteke();
        obrisiClanBibliotekeSO.execute(clanBiblioteke);
    }
       
        public void promeniClanBiblioteke(ClanBiblioteke clanBiblioteke) throws Exception{
        OpstaSO promeniClanBibliotekeSO = new SOPromeniClanBiblioteke();
        promeniClanBibliotekeSO.execute(clanBiblioteke);
    }
        
        
     public ArrayList<Bibliotekar> vratiListuBibliotekar(Bibliotekar bibliotekar ) throws Exception{
        OpstaSO vratiListuBibliotekarSO = new SOVratiListuBibliotekar();
        return (ArrayList<Bibliotekar>) vratiListuBibliotekarSO.execute(bibliotekar);
    }
     
      public void kreirajPozajmica(Pozajmica pozajmica) throws Exception{
        OpstaSO kreirajPozajmicaSO = new SOKreirajPozajmica();
        pozajmica.setBibliotekar(prijavljeni);
        kreirajPozajmicaSO.execute(pozajmica);
    }
      
      public ArrayList<Pozajmica> vratiListuPozajmica(Pozajmica pozajmica) throws Exception{
        OpstaSO vratiListuPozajmicaSO = new SOVratiListuPozajmica();
        return (ArrayList<Pozajmica>) vratiListuPozajmicaSO.execute(pozajmica);
    }
      
       public void obrisiPozajmica(Pozajmica pozajmica) throws Exception{
        OpstaSO obrisiPozajmicaSO = new SOObrisiPozajmica();
        obrisiPozajmicaSO.execute(pozajmica);
    }
       
         public void promeniPozajmica(Pozajmica pozajmica) throws Exception{
        OpstaSO promeniPozajmicaSO = new SOPromeniPozajmica();
        promeniPozajmicaSO.execute(pozajmica);
    }
         
       public void obrisiBibliotekar(Bibliotekar bibliotekar) throws Exception{
        OpstaSO obrisiBibliotekarSO = new SOObrisiBibliotekar();
        obrisiBibliotekarSO.execute(bibliotekar);
    }
    
      public void promeniBibliotekar(Bibliotekar bibliotekar) throws Exception{
        OpstaSO promeniBibliotekarSO = new SOPromeniBibliotekar();
        promeniBibliotekarSO.execute(bibliotekar);
    }
      
       public void ubaciRadnaSmena(RadnaSmena radnaSmena) throws Exception{
        OpstaSO ubaciRadnaSmenaSO = new SOUbaciRadnaSmena();
        ubaciRadnaSmenaSO.execute(radnaSmena);
    }
       
      public ArrayList<RadnaSmena> vratiListuRadnaSmena(RadnaSmena radnaSmena) throws Exception{
        OpstaSO vratiListuRadnaSmenaSO = new SOVratiLisuRadnaSmena();
        return (ArrayList<RadnaSmena>) vratiListuRadnaSmenaSO.execute(radnaSmena);
    }
      
      public void obrisiRadnaSmena(RadnaSmena radnaSmena) throws Exception{
        OpstaSO obrisiRadnaSmenaSO = new SOObrisiRadnaSmena();
        obrisiRadnaSmenaSO.execute(radnaSmena);
    }
      
       public void promeniRadnaSmena(RadnaSmena radnaSmena) throws Exception{
        OpstaSO promeniRadnaSmenaSO = new SOPromeniRadnaSmena();
        promeniRadnaSmenaSO.execute(radnaSmena);
    }
}
