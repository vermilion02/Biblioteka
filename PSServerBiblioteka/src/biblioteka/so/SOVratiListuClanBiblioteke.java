/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteka.so;

import biblioteka.domain.ClanBiblioteke;
import biblioteka.domain.KategorijaClana;
import java.util.ArrayList;

/**
 *
 * @author bojan
 */
public class SOVratiListuClanBiblioteke extends OpstaSO<ArrayList<ClanBiblioteke>> {
   
    @Override
    protected void precondition(Object param) throws Exception {
        if(param == null || !(param instanceof ClanBiblioteke)){
            throw new Exception("Parametri nisu validni!");
        }
    }

    @Override
    protected ArrayList<ClanBiblioteke> executeOperation(Object param) throws Exception {
         ArrayList<KategorijaClana> kategorije = (new SOVratiListuKategorijaClana()).execute(new KategorijaClana());
         ArrayList<ClanBiblioteke> clanovi = dbr.vratiLisuSvihSlogova((ClanBiblioteke)param);
         for(ClanBiblioteke c: clanovi){
             for(KategorijaClana kategorija: kategorije){
                 if(c.getKategorijaClana().getIdKategorijaClana() == kategorija.getIdKategorijaClana()){
                     c.setKategorijaClana(kategorija);
                     break;
                 }
             }
         }
         return clanovi;
    }

    

  
    
}
