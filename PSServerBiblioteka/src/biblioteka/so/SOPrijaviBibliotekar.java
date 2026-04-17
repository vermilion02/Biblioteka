/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteka.so;

import biblioteka.domain.Bibliotekar;

/**
 *
 * @author bojan
 */
public class SOPrijaviBibliotekar extends OpstaSO<Bibliotekar> {

    @Override
    protected void precondition(Object param) throws Exception {
        if(param == null || !(param instanceof Bibliotekar)){
            throw new Exception("Parametri nisu validni!");
        }
        
        
    }

    @Override
    protected Bibliotekar executeOperation(Object param) throws Exception {
  
       Bibliotekar prijavljeniBibliotekar = (Bibliotekar) dbr.vratiSlog((Bibliotekar)param);
       return prijavljeniBibliotekar;
    }
    
}
