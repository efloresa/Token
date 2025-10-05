package PkToken;


import com.yoveri.conexion.Conexion;
import java.io.File;
import java.io.FileInputStream;
import java.math.RoundingMode;
import java.net.URL;

import java.sql.*;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.ServletContext;

/**
 *
 * @author cquinzo
 */
public class RegistroAxis {
    
        private Conexion g_conexion;
        public String gs_retorno;
        private String gs_sql;
        private  String ls_valor = "0";   
        
       public RegistroAxis(Conexion p_conexion){       
            if(p_conexion == null){
                System.out.println("Conexion es nula");
            }

            this.g_conexion = p_conexion;
        }

    public String getLs_valor() {
        return ls_valor;
    }

    public void setLs_valor(String ls_valor) {
        this.ls_valor = ls_valor;
    }
        
         
    public String getValorTok(String ps_sql){
        
       
        java.sql.ResultSet  lo_result=null;
        java.sql.PreparedStatement l_prstm = null; 
        try{          
            l_prstm = g_conexion.getConnection().prepareStatement(ps_sql);
            lo_result = l_prstm.executeQuery();
            g_conexion.getConnection().commit();
            while (lo_result.next()) {
                 ls_valor = lo_result.getString(1);    
            }  
        }catch(Exception ex){

        }finally{
           // g_conexion.close();
        }
        return ls_valor;
    }
     
    
    public String setInsertTok(String ps_sql){
        
        String ls_valor = "0";   
        java.sql.ResultSet  lo_result=null;
        java.sql.Statement  l_prstm = null; 
        try{          
            l_prstm = g_conexion.getConnection().createStatement();//prepareStatement(ps_sql);
            l_prstm.executeUpdate(ps_sql);
            g_conexion.getConnection().commit();
            l_prstm.close();           
            //g_conexion.getConnection().commit();
            return "1";
        }catch(Exception ex){
            return "0";
        }finally{
            g_conexion.close();
        }

    }
     
        
        
}
