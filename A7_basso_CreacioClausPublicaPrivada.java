import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;

public class A7_basso_CreacioClausPublicaPrivada{
    public static void main(String[] args) throws NoSuchAlgorithmException {

    }
    public static KeyPair generarClaus() throws NoSuchAlgorithmException {
    KeyPairGenerator generador = KeyPairGenerator.getInstance("RSA");
    generador.initialize(1024);
    return generador.generateKeyPair();
}
}