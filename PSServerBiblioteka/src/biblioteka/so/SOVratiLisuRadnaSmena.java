/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteka.so;

import biblioteka.domain.RadnaSmena;
import java.util.ArrayList;

/**
 *
 * @author bojan
 */
public class SOVratiLisuRadnaSmena extends OpstaSO<ArrayList<RadnaSmena>>{

    @Override
    protected void precondition(Object param) throws Exception {
        if(param == null || !(param instanceof RadnaSmena)){
            throw new Exception("Parametri nisu validni!");
        }
    }

    @Override
    protected ArrayList<RadnaSmena> executeOperation(Object param) throws Exception {
            return dbr.vratiLisuSvihSlogova((RadnaSmena)param);
    }
    
}
