package systemdesign;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class Hashing {
    public static void main(String[] args) throws NoSuchAlgorithmException{
        String original = "root";

        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] hashBytes = messageDigest.digest(original.getBytes());

        StringBuilder hexString = new StringBuilder();
        for (byte b: hashBytes){
            hexString.append(String.format("%02x", b));
        }

        System.out.println("SHA-256 hash: " + hexString.toString());
    }
}
