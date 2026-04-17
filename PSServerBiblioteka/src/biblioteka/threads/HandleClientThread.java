/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteka.threads;

import biblioteka.communication.Operation;
import biblioteka.communication.Receiver;
import biblioteka.communication.Request;
import biblioteka.communication.Response;
import biblioteka.communication.ResponseType;
import biblioteka.communication.Sender;
import biblioteka.domain.Bibliotekar;
import biblioteka.domain.ClanBiblioteke;
import biblioteka.domain.KategorijaClana;
import biblioteka.domain.Knjiga;
import biblioteka.domain.Pozajmica;
import biblioteka.domain.RadnaSmena;
import biblioteka.logic.Controller;
import java.io.IOException;
import java.net.Socket;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author bojan
 */
public class HandleClientThread extends Thread{
    private Socket socket;

    public HandleClientThread(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
       
        while (!socket.isClosed()){
            try {
                
                Request request = (Request) new Receiver(socket).receive();
                Response response = handleRequest(request);
                
                (new Sender(socket)).send(response);
               
            } catch (Exception ex) {
               
                System.out.println("Klijent se odvezao ili je doslo do greske");
                break;
            }
        }
        
        try {
            socket.close();
        } catch (IOException ex) {
            Logger.getLogger(HandleClientThread.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public Socket getSocket() {
        return socket;
    }

    private Response handleRequest(Request request) {
        Operation operation = request.getOperation();
        switch(operation){
            case LOGIN:
                return login(request);
            case KREIRAJ_KNJIGA:
                return kreirajKnjiga(request);
            case LISTA_SVI_KNJIGA:
                return vratiListaSviKnjiga(request);
            case OBRISI_KNJIGA:
                return obrisiKnjiga(request);
            case PROMENI_KNJIGA:
                return promeniKnjiga(request);
            case KREIRAJ_KATEGORIJA_CLANA:
                return kreirajKategorijaClana(request);
            case VRATI_SVI_KATEGORIJA_CLANA:
                return vratiSviKategorijaClana(request);
            case OBRISI_KATEGORIJA_CLANA:
                return obrisiKategorijaClana(request);
            case PROMENI_KATEGORIJA_CLANA:
                return promeniKategorijaClana(request);
            case KREIRAJ_CLAN_BIBLIOTEKE:
                return kreirajClanBiblioteke(request);
            case VRATI_LISTU_CLAN_BIBLIOTEKE:
                return vratiListuClanBiblioteke(request);
            case OBRISI_CLAN_BIBLIOTEKE:
                return obrisiClanBiblioteke(request);
            case PROMENI_CLAN_BIBLIOTEKE:
                return promeniClanBiblioteke(request);
            case VRATI_LISTU_BIBLIOTEKAR:
                return vratiListuBibliotekar(request);
            case KREIRAJ_POZAJMICA:
                return kreirajPozajmica(request);
            case VRATI_LISTU_POZAJMICA:
                return vratiListuPozajmica(request);
            case OBRISI_POZAJMICA:
                return obrisiPozajmica(request);
            case PROMENI_POZAJMICA:
                return promeniPozajmica(request);
            case KREIRAJ_BIBLIOTEKAR:
                return kreirajBibliotekar(request);
            case OBRISI_BIBLIOTEKAR:
                return obrisiBibliotekar(request);
            case PROMENI_BIBLIOTEKAR:
                return promeniBibliotekar(request);
            case UBACI_RADNA_SMENA:
                return ubaciRadnaSmena(request);
            case VRATI_LISTU_RADNA_SMENA:
                return vratiListuRadnaSmena(request);
            case OBRISI_RADNA_SMENA:
                return obrisiRadnaSmena(request);
            case PROMENI_RADNA_SMENA:
                return promeniRadnaSmena(request);
                
        }
        return null;
    }

    private Response login(Request request) {
       Response response = new Response();
       Bibliotekar bibliotekar = (Bibliotekar) request.getArgument();
       
        try {
            bibliotekar = Controller.getInstance().prijaviBibliotekar(bibliotekar);
            
            System.out.println("Bibliotekar uspesno prijavljen!");
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(bibliotekar);
        }  
        catch (Exception ex) {
            System.out.println("Bibliotekar nije uspsesno prijavljen!");
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response kreirajKnjiga(Request request) {
         Response response = new Response();
         Knjiga knjiga = (Knjiga) request.getArgument();
         
        try {
            Controller.getInstance().kreirajKnjiga(knjiga);
            System.out.println("Uspesno kreirana knjiga!");
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(null);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response vratiListaSviKnjiga(Request request) {
         Response response = new Response();
         Knjiga knjiga = (Knjiga) request.getArgument();
         ArrayList<Knjiga> listaSviKnjiga;
         
        try {
            listaSviKnjiga = Controller.getInstance().vratiListuSviKnjiga(knjiga);
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(listaSviKnjiga);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response obrisiKnjiga(Request request) {
         Response response = new Response();
         Knjiga knjiga = (Knjiga) request.getArgument();
         
        try {
            Controller.getInstance().obrisiKnjgia(knjiga);
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(null);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response promeniKnjiga(Request request) {
         Response response = new Response();
         Knjiga knjiga = (Knjiga) request.getArgument();
         
        try {
            Controller.getInstance().promeniKnjiga(knjiga);
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(null);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        
        return response;
    }

    private Response kreirajKategorijaClana(Request request) {
         Response response = new Response();
         KategorijaClana kategorijaClana= (KategorijaClana) request.getArgument();
         
        try {
            Controller.getInstance().kreirajKategorijaClana(kategorijaClana);
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(null);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
         return response;
    }

    private Response vratiSviKategorijaClana(Request request) {
         Response response = new Response();
         KategorijaClana kategorijaClana = (KategorijaClana) request.getArgument();
         ArrayList<KategorijaClana> listaSviKategorija;
         
        try {
            listaSviKategorija = Controller.getInstance().vratiListuKategorijaClana(kategorijaClana);
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(listaSviKategorija);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response obrisiKategorijaClana(Request request) {
         Response response = new Response();
         KategorijaClana kategorijaClana = (KategorijaClana) request.getArgument();
         
        try {
            Controller.getInstance().obrisiKategorijaClana(kategorijaClana);
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(null);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response promeniKategorijaClana(Request request) {
         Response response = new Response();
         KategorijaClana kategorijaClana = (KategorijaClana) request.getArgument();
         
        try {
            Controller.getInstance().promeniKategorijaClana(kategorijaClana);
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(null);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        
        return response;    
        
    }

    private Response kreirajClanBiblioteke(Request request) {
         Response response = new Response();
         ClanBiblioteke clanBiblioteke = (ClanBiblioteke) request.getArgument();
         
        try {
            Controller.getInstance().kreirajClanBiblioteke(clanBiblioteke);
            System.out.println("Uspesno kreiran clan biblioteke!");
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(null);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response vratiListuClanBiblioteke(Request request) {
         Response response = new Response();
         ClanBiblioteke clanBiblioteke= (ClanBiblioteke) request.getArgument();
         ArrayList<ClanBiblioteke> listaClanova;
         
        try {
            listaClanova = Controller.getInstance().vratiListuClanBiblioteke(clanBiblioteke);
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(listaClanova);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response obrisiClanBiblioteke(Request request) {
         Response response = new Response();
        ClanBiblioteke clanBiblioteke = (ClanBiblioteke) request.getArgument();
         
        try {
            Controller.getInstance().obrisiClanBiblioteke(clanBiblioteke);
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(null);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response promeniClanBiblioteke(Request request) {
         Response response = new Response();
         ClanBiblioteke clanBiblioteke =  (ClanBiblioteke) request.getArgument();
         
        try {
            Controller.getInstance().promeniClanBiblioteke(clanBiblioteke);
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(null);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        
        return response;    
    }

    private Response vratiListuBibliotekar(Request request) {
         Response response = new Response();
         Bibliotekar bibliotekar = (Bibliotekar) request.getArgument();
         ArrayList<Bibliotekar> listaBibliotekara;
         
        try {
            listaBibliotekara = Controller.getInstance().vratiListuBibliotekar(bibliotekar);
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(listaBibliotekara);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response kreirajPozajmica(Request request) {
         Response response = new Response();
         Pozajmica pozajmica = (Pozajmica) request.getArgument();
         
        try {
            Controller.getInstance().kreirajPozajmica(pozajmica);
            System.out.println("Uspesno kreirana pozajmica!");
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(null);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response vratiListuPozajmica(Request request) {
         Response response = new Response();
         Pozajmica pozajmica = (Pozajmica) request.getArgument();
         ArrayList<Pozajmica> listaPozajmica;
         
        try {
            listaPozajmica = Controller.getInstance().vratiListuPozajmica(pozajmica);
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(listaPozajmica);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response obrisiPozajmica(Request request) {
      Response response = new Response();
      Pozajmica pozajmica = (Pozajmica) request.getArgument();
         
        try {
            Controller.getInstance().obrisiPozajmica(pozajmica);
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(null);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    
    }

    private Response promeniPozajmica(Request request) {
         Response response = new Response();
         Pozajmica pozajmica = (Pozajmica) request.getArgument();
         
        try {
            Controller.getInstance().promeniPozajmica(pozajmica);
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(null);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        
        return response;
    }

    private Response kreirajBibliotekar(Request request) {
         Response response = new Response();
         Bibliotekar bibliotekar = (Bibliotekar) request.getArgument();
         
        try {
            Controller.getInstance().kreirajBibliotekar(bibliotekar);
            System.out.println("Uspesno kreiran bibliotekar!");
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(null);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response obrisiBibliotekar(Request request) {
         Response response = new Response();
         Bibliotekar bibliotekar = (Bibliotekar) request.getArgument();
         
        try {
            Controller.getInstance().obrisiBibliotekar(bibliotekar);
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(null);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response promeniBibliotekar(Request request) {
         Response response = new Response();
         Bibliotekar bibliotekar = (Bibliotekar) request.getArgument();
         
        try {
            Controller.getInstance().promeniBibliotekar(bibliotekar);
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(null);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        
        return response;
    }

    private Response ubaciRadnaSmena(Request request) {
         Response response = new Response();
         RadnaSmena radnaSmena = (RadnaSmena) request.getArgument();
         
        try {
            Controller.getInstance().ubaciRadnaSmena(radnaSmena);
            System.out.println("Uspesno kreirana radna smena!");
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(null);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response vratiListuRadnaSmena(Request request) {
          Response response = new Response();
         RadnaSmena radnaSmena = (RadnaSmena) request.getArgument();
         ArrayList<RadnaSmena> listaRadnihSmena;
         
        try {
            listaRadnihSmena = Controller.getInstance().vratiListuRadnaSmena(radnaSmena);
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(listaRadnihSmena);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response obrisiRadnaSmena(Request request) {
         Response response = new Response();
         RadnaSmena radnaSmena = (RadnaSmena) request.getArgument();
         
        try {
            Controller.getInstance().obrisiRadnaSmena(radnaSmena);
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(null);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response promeniRadnaSmena(Request request) {
         Response response = new Response();
         RadnaSmena radnaSmena = (RadnaSmena) request.getArgument();
         
        try {
            Controller.getInstance().promeniRadnaSmena(radnaSmena);
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(null);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        
        return response;
    }

    
    
    
    
}
