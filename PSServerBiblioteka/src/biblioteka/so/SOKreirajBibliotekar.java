/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteka.so;

import biblioteka.db.DBBroker;
import biblioteka.domain.Bibliotekar;

/**
 *
 * @author bojan
 */
public class SOKreirajBibliotekar extends OpstaSO<Void>{

   

    
    
    @Override
    protected void precondition(Object param) throws Exception {
        if(param == null || !(param instanceof Bibliotekar)){
            throw new Exception("Parametri nisu validni!");
        }
    }

    @Override
    protected Void executeOperation(Object param) throws Exception {
            dbr.pamtiSlog((Bibliotekar) param);
            return null;
    }
    
}
