/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteka.so;

import biblioteka.domain.Pozajmica;
import biblioteka.domain.StavkaPozajmice;

/**
 *
 * @author bojan
 */
public class SOPromeniPozajmica extends OpstaSO<Void>{

    @Override
    protected void precondition(Object param) throws Exception {
        if(param == null || !(param instanceof Pozajmica)){
            throw new Exception("Parametri nisu validni!");
        }
    }

    @Override
    protected Void executeOperation(Object param) throws Exception {
        Pozajmica p = (Pozajmica) param;
        for(StavkaPozajmice s: p.getStavke()){
            s.setPozajmica(p);
            dbr.brisiSlog(s);
        }
         for(StavkaPozajmice s: p.getStavke()){
            s.setPozajmica(p);
            dbr.pamtiSlog(s);
        }
        dbr.promeniSlog(p);
        return null;
    }
    
}
