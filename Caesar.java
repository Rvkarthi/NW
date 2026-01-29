import java.util.Scanner;

public class Caesar {
    public static final String ALPHABET = "abcdefghijklmnopqrstuvwxyz";

    // Helper method to handle both encryption and decryption
    private static String transform(String text, int shiftKey) {
        text = text.toLowerCase();
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            int charPosition = ALPHABET.indexOf(text.charAt(i));
            // Math.floorMod handles both positive and negative wrapping automatically
            int keyVal = Math.floorMod(charPosition + shiftKey, 26);
            result.append(ALPHABET.charAt(keyVal));
        }
        return result.toString();
    }

    public static String encrypt(String plainText, int shiftKey) {
        return transform(plainText, shiftKey);
    }

    public static String decrypt(String cipherText, int shiftKey) {
        // Decrypting is just encrypting with a negative shift
        return transform(cipherText, -shiftKey);
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter the String for Encryption: ");
            String message = sc.next();
            
            System.out.println(encrypt(message, 6));
            System.out.println(decrypt(encrypt(message, 3), 3));
        }
    }
}