/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteka.so;

import biblioteka.domain.Pozajmica;
import biblioteka.domain.StavkaPozajmice;
import java.util.ArrayList;

/**
 *
 * @author bojan
 */
public class SOVratiListuPozajmica extends OpstaSO<ArrayList<Pozajmica>> {

    @Override
    protected void precondition(Object param) throws Exception {
        if(param == null || !(param instanceof Pozajmica)){
            throw new Exception("Parametri nisu validni!");
        }
    }

    @Override
    protected ArrayList<Pozajmica> executeOperation(Object param) throws Exception {
        ArrayList<Pozajmica> pozajmice = dbr.vratiListuSlozenihSlogova((Pozajmica)param);
        Pozajmica poz = (Pozajmica) param;

        for(Pozajmica p: pozajmice){
            StavkaPozajmice s = new StavkaPozajmice();
            s.setPozajmica(p);
            p.setStavke(dbr.vratiListuSlozenihSlogova(s));
        }
        
       
        return pozajmice;
    }
    
}
