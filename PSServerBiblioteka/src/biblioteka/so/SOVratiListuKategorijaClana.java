/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteka.so;

import biblioteka.domain.KategorijaClana;
import java.util.ArrayList;

/**
 *
 * @author bojan
 */
public class SOVratiListuKategorijaClana extends OpstaSO<ArrayList<KategorijaClana>> {

    @Override
    protected void precondition(Object param) throws Exception {
             if(param == null || !(param instanceof KategorijaClana)){
            throw new Exception("Parametri nisu validni!");
        }
    }

    @Override
    protected ArrayList<KategorijaClana> executeOperation(Object param) throws Exception {
        return dbr.vratiLisuSvihSlogova((KategorijaClana) param);
    }
    
}
