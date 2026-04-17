/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteka.so;

import biblioteka.domain.ClanBiblioteke;
import biblioteka.domain.KategorijaClana;

/**
 *
 * @author bojan
 */
public class SOObrisiClanBiblioteke extends OpstaSO<Void>{

    @Override
    protected void precondition(Object param) throws Exception {
        if(param == null || !(param instanceof ClanBiblioteke)){
            throw new Exception("Parametri nisu validni!");
        }
    }

    @Override
    protected Void executeOperation(Object param) throws Exception {
        dbr.brisiSlog((ClanBiblioteke)param);
        return null;
    }
    
}
