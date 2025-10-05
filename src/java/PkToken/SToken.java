
package PkToken;

import java.security.MessageDigest;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import org.apache.commons.codec.binary.Base64;




public class SToken {  

        public SToken()
        {}
    
        public String Encriptar(String texto, String secret) {

                String secretKey = secret; //llave para encriptar datos
                String base64EncryptedString = "";

                try {

                    MessageDigest md = MessageDigest.getInstance("SHA");
                    byte[] digestOfPassword = md.digest(secretKey.getBytes("utf-8"));
                    byte[] keyBytes = Arrays.copyOf(digestOfPassword, 24);

                    SecretKey key = new SecretKeySpec(keyBytes, "DESede");
                    Cipher cipher = Cipher.getInstance("DESede");
                    cipher.init(Cipher.ENCRYPT_MODE, key);

                    byte[] plainTextBytes = texto.getBytes("utf-8");
                    byte[] buf = cipher.doFinal(plainTextBytes);
                    byte[] base64Bytes = Base64.encodeBase64(buf);
                    base64EncryptedString = new String(base64Bytes);

                } catch (Exception ex) {
                }
                return base64EncryptedString;
        }

        public  String Desencriptar(String textoEncriptado, String secret) throws Exception {

                String secretKey = secret; //llave para desenciptar datos
                String base64EncryptedString = "";

                try {
                    byte[] message = Base64.decodeBase64(textoEncriptado.getBytes("utf-8"));
                    MessageDigest md = MessageDigest.getInstance("SHA");
                    byte[] digestOfPassword = md.digest(secretKey.getBytes("utf-8"));
                    byte[] keyBytes = Arrays.copyOf(digestOfPassword, 24);
                    SecretKey key = new SecretKeySpec(keyBytes, "DESede");

                    Cipher decipher = Cipher.getInstance("DESede");
                    decipher.init(Cipher.DECRYPT_MODE, key);

                    byte[] plainText = decipher.doFinal(message);

                    base64EncryptedString = new String(plainText, "UTF-8");

                } catch (Exception ex) {
                }
                return base64EncryptedString;
        }
        
        
        
        
public byte[] cifra(String sinCifrar, String clave) throws Exception {

	final byte[] bytes = sinCifrar.getBytes("UTF-8");

	final Cipher aes = obtieneCipher(true,clave);

	final byte[] cifrado = aes.doFinal(bytes);

	return cifrado;

}



public String descifra(byte[] cifrado,String clave) throws Exception {

	final Cipher aes = obtieneCipher(false,clave);

	final byte[] bytes = aes.doFinal(cifrado);

	final String sinCifrar = new String(bytes, "UTF-8");

	return sinCifrar;

}



private Cipher obtieneCipher(boolean paraCifrar, String clave) throws Exception {

	final String frase = clave;

	final MessageDigest digest = MessageDigest.getInstance("SHA");

	digest.update(frase.getBytes("UTF-8"));

	final SecretKeySpec key = new SecretKeySpec(digest.digest(), 0, 16, "AES");



	final Cipher aes = Cipher.getInstance("AES/ECB/PKCS5Padding");//AES/ECB/PKCS5Padding

	if (paraCifrar) {

		aes.init(Cipher.ENCRYPT_MODE, key);

	} else {

		aes.init(Cipher.DECRYPT_MODE, key);

	}



	return aes;

}
        


    private static String strkey = "Blowfish";
    private static Base64 base64 = new Base64(true);

    //encrypt using blowfish algorithm
    public  String encrypt(String Data){
        try {
            SecretKeySpec key = new SecretKeySpec(strkey.getBytes("UTF8"), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(Cipher.ENCRYPT_MODE, key);
            String trama = base64.encodeToString(cipher.doFinal(Data.getBytes("UTF8")));
            char character = trama.charAt(trama.length()-1);
            int ascii = (int) character;
            if(ascii == 10){
                trama = trama.substring(0, trama.length()-2);
            }
            return trama;
        } catch (Exception ex) {
          System.out.println(ex.toString());
        }
        return "";

    }


    public  String decrypt(String encrypted){
        try {
            byte[] encryptedData = base64.decodeBase64(encrypted);
            SecretKeySpec key = new SecretKeySpec(strkey.getBytes("UTF8"), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(Cipher.DECRYPT_MODE, key);
            byte[] decrypted = cipher.doFinal(encryptedData);
            return new String(decrypted);
        } catch (Exception ex) {
              System.out.println(ex.toString());
        }
        return "";

    }

}
