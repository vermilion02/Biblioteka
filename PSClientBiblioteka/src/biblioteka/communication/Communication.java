/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteka.communication;

import java.net.Socket;

/**
 *
 * @author bojan
 */
public class Communication {
    private static Communication instance;
    private Socket socket;
    
    private Communication(){
        
    }
    
    public static Communication getInstance(){
        if (instance == null) instance = new Communication();
        return instance;
    }
    
    public void setSocket(Socket socket) {
        this.socket = socket;
    }
    
    public Response prijaviBibliotekara(Request request) throws Exception{
        new Sender(socket).send(request);
        System.out.println("Zahtev za prijavom na sistem je poslat...");
        return (Response) new Receiver(socket).receive();
    }
    
    public Response kreirajKnjiga(Request request) throws Exception{
        new Sender(socket).send(request);
        System.out.println("Zahtev za kreiranje knjige poslat...");
        return (Response) new Receiver(socket).receive();
    }
    
    public Response vratiListuSviKnjiga(Request request) throws Exception{
        new Sender(socket).send(request);
        System.out.println("Zahtev za svim knjigama poslat...");
         return (Response) new Receiver(socket).receive();
    }
    
    public Response obrisiKnjiga(Request request) throws Exception{
        new Sender(socket).send(request);
        System.out.println("Zahtev za brisanjem knjige poslat...");
        return (Response) new Receiver(socket).receive();
    }
    
    public Response promeniKnjiga(Request request) throws Exception{
        new Sender(socket).send(request);
        System.out.println("Zahtev za promenom knjige poslat...");
        return (Response) new Receiver(socket).receive();
    }
    
    public Response kreirajKategorijaClana(Request request) throws Exception{
        new Sender(socket).send(request);
        System.out.println("Zahtev za kreiranjem kategorije poslat...");
        return (Response) new Receiver(socket).receive();
    }
    
     public Response vratiListuKategorijaClana(Request request) throws Exception{
        new Sender(socket).send(request);
        System.out.println("Zahtev za svim kategorijama poslat...");
         return (Response) new Receiver(socket).receive();
    }
     
        public Response obrisiKategorijaClana(Request request) throws Exception{
        new Sender(socket).send(request);
        System.out.println("Zahtev za brisanjem kategorije poslat...");
        return (Response) new Receiver(socket).receive();
    }
        
       public Response promeniKategorijaClana(Request request) throws Exception{
        new Sender(socket).send(request);
        System.out.println("Zahtev za promenom kategorije poslat...");
        return (Response) new Receiver(socket).receive();
    }
       
       public Response kreirajClanBiblioteke(Request request) throws Exception{
        new Sender(socket).send(request);
        System.out.println("Zahtev za kreiranje clana poslat...");
        return (Response) new Receiver(socket).receive();
    }
       
       public Response vratiListuClanBiblioteke(Request request) throws Exception{
        new Sender(socket).send(request);
        System.out.println("Zahtev za svim clanovima poslat...");
         return (Response) new Receiver(socket).receive();
        }
       
        public Response obrisiClanBiblioteke(Request request) throws Exception{
        new Sender(socket).send(request);
        System.out.println("Zahtev za brisanjem clana poslat...");
        return (Response) new Receiver(socket).receive();
    }
    
          public Response promeniClanBiblioteke(Request request) throws Exception{
        new Sender(socket).send(request);
        System.out.println("Zahtev za promenom clana poslat...");
        return (Response) new Receiver(socket).receive();
    }
          
          
      public Response vratiListuBibliotekar(Request request) throws Exception{
        new Sender(socket).send(request);
        System.out.println("Zahtev za svim bibliotekarima poslat...");
         return (Response) new Receiver(socket).receive();
        }
      
      public Response kreirajPozajmica(Request request) throws Exception{
        new Sender(socket).send(request);
        System.out.println("Zahtev za kreiranje pozajmice poslat...");
        return (Response) new Receiver(socket).receive();
    }
      
           public Response vratiListuPozajmica(Request request) throws Exception{
        new Sender(socket).send(request);
        System.out.println("Zahtev za svim pozajmicama poslat...");
         return (Response) new Receiver(socket).receive();
        }
           
         public Response obrisiPozajmica(Request request) throws Exception{
        new Sender(socket).send(request);
        System.out.println("Zahtev za brisanjem pozajmice poslat...");
        return (Response) new Receiver(socket).receive();
    }
    
        public Response promeniPozajmica(Request request) throws Exception{
        new Sender(socket).send(request);
        System.out.println("Zahtev za promenom pozajmice poslat...");
        return (Response) new Receiver(socket).receive();
    }
        
        public Response kreirajBibliotekar(Request request) throws Exception{
        new Sender(socket).send(request);
        System.out.println("Zahtev za kreiranjem bibliotekara poslat...");
        return (Response) new Receiver(socket).receive();
    }
        
        public Response obrisiBibliotekar(Request request) throws Exception{
        new Sender(socket).send(request);
        System.out.println("Zahtev za brisanjem bibliotekara poslat...");
        return (Response) new Receiver(socket).receive();
    }
        
       public Response promeniBibliotekar(Request request) throws Exception{
        new Sender(socket).send(request);
        System.out.println("Zahtev za promenom bibliotekara poslat...");
        return (Response) new Receiver(socket).receive();
    }
       
       
       public Response ubaciRadnaSmena(Request request) throws Exception{
        new Sender(socket).send(request);
        System.out.println("Zahtev za ubacivanjem radne smene poslat...");
        return (Response) new Receiver(socket).receive();
    }
       
       public Response vratiListuRadnaSmena(Request request) throws Exception{
        new Sender(socket).send(request);
        System.out.println("Zahtev za svim radnim smenama poslat...");
         return (Response) new Receiver(socket).receive();
    }
       
      public Response obrisiRadnaSmena(Request request) throws Exception{
        new Sender(socket).send(request);
        System.out.println("Zahtev za brisanjem radne smene poslat...");
        return (Response) new Receiver(socket).receive();
    } 
      
    public Response promeniRadnaSmena(Request request) throws Exception{
        new Sender(socket).send(request);
        System.out.println("Zahtev za promenom radne smene poslat...");
        return (Response) new Receiver(socket).receive();
    }
    public Socket getSocket() {
        return socket;
    }
    
    
}
