/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteka.so;

import biblioteka.domain.Bibliotekar;
import java.util.ArrayList;

/**
 *
 * @author bojan
 */
public class SOVratiListuBibliotekar extends OpstaSO<ArrayList<Bibliotekar>> {

    @Override
    protected void precondition(Object param) throws Exception {
         if(param == null || !(param instanceof Bibliotekar)){
            throw new Exception("Parametri nisu validni!");
        }
    }

    @Override
    protected ArrayList<Bibliotekar> executeOperation(Object param) throws Exception {
        ArrayList<Bibliotekar> bibliotekari = dbr.vratiLisuSvihSlogova((Bibliotekar)param);
        return bibliotekari;
    }
    
}
