/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package PkToken;

import com.yoveri.conexion.Conexion;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import javax.jws.WebService;
import javax.jws.WebMethod;
import javax.jws.WebParam;


/**
 *
 * @author cquinzo
 */
@WebService(serviceName = "TokenWs")
public class TokenWs {

    private static final String tokenstr = "jdbc/ATMTOKEN";
    private static final String GSDATASOURCE = "jdbc/AXISVTWEB";

    @WebMethod(operationName = "GetToken")
    public String GetToken(
            @WebParam(name = "serie") String serie,
            @WebParam(name = "param1") String param1,
            @WebParam(name = "param2") String param2,
            @WebParam(name = "param3") String param3,
            @WebParam(name = "param4") String param4,
            @WebParam(name = "param5") String param5) throws Exception {
       
        String[] parts = new String[2]; // tokenstr.split("-");
        String part1 = parts[0]; // 123
        String part2 = parts[1]; // 654321
        
        part1="3Mkptyu84rtu";
        part2="ATMTokenPa$$w0rd";
        
        int val=0;
        Date myDate =  new Date();
        String texto= new SimpleDateFormat("ddMMyyyy").format(myDate);
        
        
        if (serie.equals(part1))
        {
          val=1;
        }       
        
        String datos="";
        if (val==1)
        {
              Conexion db_con = null;
              db_con = new Conexion(GSDATASOURCE);
              RegistroAxis a  = new RegistroAxis(db_con);
              String sec= a.getValorTok("select   SVT.SVT_S_EX_ACCESOS.NEXTVAL from dual");
             
              datos = sec + ",'"+ param1+"','"+param2+"','"+param3+"','"+param4+"','"+param5+"'";
              String can = "insert into SVT.SVT_EX_ACCESOS (id_acceso,tipo_identificacion,identificacion,nombre_completo,correo_eletronico,login_web) values ("+datos+")";
              String as = a.setInsertTok(can);
              //return sec+"-"+ can;
              //return sec;
              String res = "";
              if (as.equals("0"))
              {
                    res = "0";
              }
              else
              {
                    res = new SToken().encrypt(sec);
              }
              
               
              return res;
        }
        else
        {
          return "Error";
        }
        
    }
    
  
    
    
    
}
