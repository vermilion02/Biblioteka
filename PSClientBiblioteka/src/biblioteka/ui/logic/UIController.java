/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteka.ui.logic;

import biblioteka.communication.Communication;
import biblioteka.communication.Operation;
import biblioteka.communication.Request;
import biblioteka.communication.Response;
import biblioteka.communication.ResponseType;
import biblioteka.domain.Bibliotekar;
import biblioteka.domain.ClanBiblioteke;
import biblioteka.domain.KategorijaClana;
import biblioteka.domain.Knjiga;
import biblioteka.domain.Pozajmica;
import biblioteka.domain.RadnaSmena;
import java.util.ArrayList;

/**
 *
 * @author bojan
 */
public class UIController {
    private static UIController instance;

    public UIController() {
    }
    
    
     public static UIController getInstance(){
        if(instance==null){
            instance=new UIController();
        }
        return instance;
    }
     
    public Bibliotekar prijaviBibliotekar(String email, String password) throws Exception{
        Bibliotekar bibliotekar = new Bibliotekar();
        bibliotekar.setEmail(email);
        bibliotekar.setSifra(password);
        
        Request request = new Request(Operation.LOGIN, bibliotekar);
        Response response = Communication.getInstance().prijaviBibliotekara(request);
        
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
            return bibliotekar;
        }
        else{
            throw response.getException();
        }
                
    } 
    
    public void kreirajKnjiga (Knjiga knjiga) throws Exception{
        Request request = new Request(Operation.KREIRAJ_KNJIGA, knjiga);
        Response response = Communication.getInstance().kreirajKnjiga(request);
        
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
            
        }
        else{
            throw response.getException();
        }
    }
    
    public ArrayList<Knjiga> vratiListuSviKnjiga(Knjiga knjiga) throws Exception{
        Request request = new Request(Operation.LISTA_SVI_KNJIGA, knjiga);
        Response response = Communication.getInstance().vratiListuSviKnjiga(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
            return (ArrayList<Knjiga>) response.getResult();
        }
        else{
            throw response.getException();
        }
    }
    
   public void obrisiKnjiga(Knjiga knjiga) throws Exception{
       Request request = new Request(Operation.OBRISI_KNJIGA, knjiga);
       Response response = Communication.getInstance().obrisiKnjiga(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
        }
        else{
            throw response.getException();
        }
   }
   
   public void promeniKnjiga(Knjiga knjiga) throws Exception{
       Request request = new Request(Operation.PROMENI_KNJIGA, knjiga);
       Response response = Communication.getInstance().promeniKnjiga(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
        }
        else{
            throw response.getException();
        }
   }
   
   public void kreirajKategorijaClana(KategorijaClana kategorijaClana) throws Exception{
       Request request = new Request(Operation.KREIRAJ_KATEGORIJA_CLANA, kategorijaClana);
       Response response = Communication.getInstance().kreirajKategorijaClana(request);
       if(response.getResponseType().equals(ResponseType.SUCCESS)){
        }
        else{
            throw response.getException();
        }
   }
   
       public ArrayList<KategorijaClana> vratiListuKategorijaClana(KategorijaClana kategorijaClana) throws Exception{
        Request request = new Request(Operation.VRATI_SVI_KATEGORIJA_CLANA, kategorijaClana);
        Response response = Communication.getInstance().vratiListuKategorijaClana(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
            return (ArrayList<KategorijaClana>) response.getResult();
        }
        else{
            throw response.getException();
        }
    }
       
       
     public void obrisiKategorijaClana(KategorijaClana kategorijaClana) throws Exception{
       Request request = new Request(Operation.OBRISI_KATEGORIJA_CLANA, kategorijaClana);
       Response response = Communication.getInstance().obrisiKategorijaClana(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
        }
        else{
            throw response.getException();
        }
   }
     
     
      public void promeniKategorijaClana(KategorijaClana kategorijaClana) throws Exception{
       Request request = new Request(Operation.PROMENI_KATEGORIJA_CLANA, kategorijaClana);
       Response response = Communication.getInstance().promeniKategorijaClana(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
        }
        else{
            throw response.getException();
        }
   }
      
     public void kreirajClanBiblioteke (ClanBiblioteke clanBiblioteke) throws Exception{
        Request request = new Request(Operation.KREIRAJ_CLAN_BIBLIOTEKE, clanBiblioteke);
        Response response = Communication.getInstance().kreirajClanBiblioteke(request);
        
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
        }
        else{
            throw response.getException();
        }
    }
  
        public ArrayList<ClanBiblioteke> vratiListuClanBiblioteke(ClanBiblioteke clanBiblioteke) throws Exception{
        Request request = new Request(Operation.VRATI_LISTU_CLAN_BIBLIOTEKE,clanBiblioteke);
        Response response = Communication.getInstance().vratiListuClanBiblioteke(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
            return (ArrayList<ClanBiblioteke>) response.getResult();
        }
        else{
            throw response.getException();
        }
    }
        
      public void obrisiClanBiblioteke(ClanBiblioteke clanBiblioteke) throws Exception{
       Request request = new Request(Operation.OBRISI_CLAN_BIBLIOTEKE, clanBiblioteke);
       Response response = Communication.getInstance().obrisiClanBiblioteke(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
        }
        else{
            throw response.getException();
        }
   }     
   
      public void promeniClanBiblioteke(ClanBiblioteke clanBiblioteke) throws Exception{
       Request request = new Request(Operation.PROMENI_CLAN_BIBLIOTEKE,clanBiblioteke);
       Response response = Communication.getInstance().promeniClanBiblioteke(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
        }
        else{
            throw response.getException();
        }
   }
      
      
       public ArrayList<Bibliotekar> vratiListuBibliotekar(Bibliotekar bibliotekar) throws Exception{
        Request request = new Request(Operation.VRATI_LISTU_BIBLIOTEKAR,bibliotekar);
        Response response = Communication.getInstance().vratiListuBibliotekar(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
            return (ArrayList<Bibliotekar>) response.getResult();
        }
        else{
            throw response.getException();
        }
    }
       
       
      public void kreirajPozajmica (Pozajmica pozajmica) throws Exception{
        Request request = new Request(Operation.KREIRAJ_POZAJMICA, pozajmica);
        Response response = Communication.getInstance().kreirajPozajmica(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
            
        }
        else{
            throw response.getException();
        }
    }
      
      
        public ArrayList<Pozajmica> vratiListuPozajmica(Pozajmica pozajmica) throws Exception{
        Request request = new Request(Operation.VRATI_LISTU_POZAJMICA, pozajmica);
        Response response = Communication.getInstance().vratiListuPozajmica(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
            return (ArrayList<Pozajmica>) response.getResult();
        }
        else{
            throw response.getException();
        }
    }
        
        
        public void obrisiPozajmica(Pozajmica pozajmica) throws Exception{
       Request request = new Request(Operation.OBRISI_POZAJMICA, pozajmica);
       Response response = Communication.getInstance().obrisiPozajmica(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
        }
        else{
            throw response.getException();
        }
   }  
        
      public void promeniPozajmica(Pozajmica pozajmica) throws Exception{
       Request request = new Request(Operation.PROMENI_POZAJMICA, pozajmica);
       Response response = Communication.getInstance().promeniPozajmica(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
        }
        else{
            throw response.getException();
        }
   }
      
      
    public void kreirajBibliotekar (Bibliotekar bibliotekar) throws Exception{
        Request request = new Request(Operation.KREIRAJ_BIBLIOTEKAR, bibliotekar);
        Response response = Communication.getInstance().kreirajBibliotekar(request);
        
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
        }
        else{
            throw response.getException();
        }
    }
    
     public void obrisiBibliotekar(Bibliotekar bibliotekar) throws Exception{
       Request request = new Request(Operation.OBRISI_BIBLIOTEKAR, bibliotekar);
       Response response = Communication.getInstance().obrisiBibliotekar(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
        }
        else{
            throw response.getException();
        }
   }
     
       public void promeniBibliotkear(Bibliotekar bibliotekar) throws Exception{
       Request request = new Request(Operation.PROMENI_BIBLIOTEKAR, bibliotekar);
       Response response = Communication.getInstance().promeniPozajmica(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
        }
        else{
            throw response.getException();
        }
   }
       
          public void ubaciRadnaSmena (RadnaSmena radnaSmena) throws Exception{
        Request request = new Request(Operation.UBACI_RADNA_SMENA, radnaSmena);
        Response response = Communication.getInstance().ubaciRadnaSmena(request);
        
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
            
        }
        else{
            throw response.getException();
        }
    }
          
          
       public ArrayList<RadnaSmena> vratiListuRadnaSmena(RadnaSmena radnaSmena) throws Exception{
        Request request = new Request(Operation.VRATI_LISTU_RADNA_SMENA,radnaSmena);
        Response response = Communication.getInstance().vratiListuRadnaSmena(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
            return (ArrayList<RadnaSmena>) response.getResult();
        }
        else{
            throw response.getException();
        }
    }
       
       
      public void obrisiRadnaSmena(RadnaSmena radnaSmena) throws Exception{
       Request request = new Request(Operation.OBRISI_RADNA_SMENA, radnaSmena);
       Response response = Communication.getInstance().obrisiRadnaSmena(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
        }
        else{
            throw response.getException();
        }
   }
      
      
   public void promeniRadnaSmena(RadnaSmena radnaSmena) throws Exception{
       Request request = new Request(Operation.PROMENI_RADNA_SMENA, radnaSmena);
       Response response = Communication.getInstance().promeniRadnaSmena(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
        }
        else{
            throw response.getException();
        }
   }
}
