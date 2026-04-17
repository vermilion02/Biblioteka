/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package biblioteka.db;

import biblioteka.domain.OpstiDomenskiObjekat;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 *
 * @author bojan
 */
public interface DBRepository<T, K> {
    default public void connect() throws SQLException, IOException{
        DbConnectionFactory.getInstance().getConnection();
    }
    
    default public void disconnect() throws SQLException, IOException{
        DbConnectionFactory.getInstance().getConnection().close();
    }
    
    default public void commit() throws SQLException, IOException{
        DbConnectionFactory.getInstance().getConnection().commit();
    }
    
    default public void rollback() throws SQLException, IOException{
        DbConnectionFactory.getInstance().getConnection().rollback();
    }
    
    
    
    void pamtiSlog(T t) throws Exception;
    T vratiSlog(T t) throws Exception;
    ArrayList<T> vratiLisuSvihSlogova(T t) throws Exception;
    void brisiSlog(T t) throws Exception;
    void promeniSlog(T t) throws Exception;
    ArrayList<T> vratiListuSlozenihSlogova(T t) throws Exception;
}
