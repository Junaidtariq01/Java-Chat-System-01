package security;

import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

public class AESUtil {

    private static final String SECRET_KEY =
            "1234567890123456";

    public static String encrypt(String text) {

        try {

            SecretKeySpec key =
                    new SecretKeySpec(
                            SECRET_KEY.getBytes(),
                            "AES");

            Cipher cipher =
                    Cipher.getInstance("AES");

            cipher.init(
                    Cipher.ENCRYPT_MODE,
                    key);

            byte[] encrypted =
                    cipher.doFinal(
                            text.getBytes());

            return Base64.getEncoder()
                    .encodeToString(
                            encrypted);

        } catch (Exception e) {

            e.printStackTrace();
        }

        return text;
    }

    public static String decrypt(String text) {

        try {

            SecretKeySpec key =
                    new SecretKeySpec(
                            SECRET_KEY.getBytes(),
                            "AES");

            Cipher cipher =
                    Cipher.getInstance("AES");

            cipher.init(
                    Cipher.DECRYPT_MODE,
                    key);

            byte[] decoded =
                    Base64.getDecoder()
                            .decode(text);

            return new String(
                    cipher.doFinal(
                            decoded));

        } catch (Exception e) {

            return text;
        }
    }
}