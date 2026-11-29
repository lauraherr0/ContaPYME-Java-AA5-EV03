package co.contapyme;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

final class Claves {
    private static final SecureRandom AZAR = new SecureRandom();
    private static final int ITERACIONES = 600_000;

    static String hash(String clave) throws GeneralSecurityException {
        // Cada cuenta recibe una sal aleatoria de 128 bits.
        byte[] sal = new byte[16];
        AZAR.nextBytes(sal);
        return Base64.getEncoder().encodeToString(sal) + ":" +
            Base64.getEncoder().encodeToString(derivar(clave, sal));
    }

    static boolean coincide(String clave, String guardada) throws GeneralSecurityException {
        String[] partes = guardada.split(":", 2);
        var decodificador = Base64.getDecoder();
        return MessageDigest.isEqual(derivar(clave, decodificador.decode(partes[0])),
            decodificador.decode(partes[1]));
    }

    private static byte[] derivar(String clave, byte[] sal) throws GeneralSecurityException {
        var parametros = new PBEKeySpec(clave.toCharArray(), sal, ITERACIONES, 256);
        try {
            return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(parametros).getEncoded();
        } finally {
            parametros.clearPassword();
        }
    }
}
