/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteka.view;

import biblioteka.domain.Bibliotekar;
import biblioteka.domain.Pozajmica;
import biblioteka.logic.Controller;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author bojan
 */
public class test {
    public static void main(String[] args) {
        Bibliotekar bibliotekar = new Bibliotekar(5, "Sima","Simic","ss@gmail.com","061/223-1267", "sima");
        Bibliotekar marko = new Bibliotekar();
        marko.setEmail("mm@gmail.com");
        marko.setSifra("marko");
        try {
            ArrayList<Pozajmica> pozajmica = Controller.getInstance().vratiListuPozajmica(new Pozajmica());
            System.err.println(pozajmica.isEmpty() + "");
        } catch (Exception ex) {
            Logger.getLogger(test.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
}
