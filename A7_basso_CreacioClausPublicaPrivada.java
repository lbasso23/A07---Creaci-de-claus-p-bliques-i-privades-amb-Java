import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.PrivateKey;
import java.util.Base64;

public class A7_basso_CreacioClausPublicaPrivada{
    public static void main(String[] args) throws NoSuchAlgorithmException {

        // Generem un parell de claus (pública i privada)
        KeyPair parell = generarClaus();

        // Obtenim la clau pública del parell de claus generat
        PublicKey clauPublica = parell.getPublic();

        // Guardem la clau pública a una array de bytes i la pasem a bytes amb el getEncoded()
        byte[] bytesPublica = clauPublica.getEncoded();

        // Converteix els bytes de la clau pública a un text en Base64
        String publicaBase64 = Base64.getEncoder().encodeToString(bytesPublica);

        // Mostrem la clau pública en Base64
        System.out.println("Clau pública en Base64: " + publicaBase64);

        // Obtenim la clau privada del parell de claus generat
        PrivateKey clauPrivada = parell.getPrivate();

        // Guardem la clau privada a una array de bytes i la pasem a bytes amb el getEncoded()
        byte[] bytesPrivada = clauPrivada.getEncoded();

        // Converteix els bytes de la clau privada a un text en Base64
        String privadaBase64 = Base64.getEncoder().encodeToString(bytesPrivada);

        // Mostrem la clau privada en Base64
        System.out.println("Clau privada en Base64: " + privadaBase64);

    }
    public static KeyPair generarClaus() throws NoSuchAlgorithmException {
    KeyPairGenerator generador = KeyPairGenerator.getInstance("RSA");
    generador.initialize(1024);
    return generador.generateKeyPair();
}
}