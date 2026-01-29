import java.util.Scanner;

public class PlayfairCipher {
    private char[][] charTable;
    private Point[] positions;

    // Simple inner class to store coordinates
    private static class Point {
        int row, col;
        Point(int r, int c) { this.row = r; this.col = c; }
    }

    public PlayfairCipher(String key) {
        createTable(key);
    }

    private void createTable(String key) {
        charTable = new char[5][5];
        positions = new Point[26];
        String s = prepareKey(key + "abcdefghiklmnopqrstuvwxyz"); // 'j' is omitted
        
        int len = s.length();
        for (int i = 0, k = 0; i < len; i++) {
            char c = s.charAt(i);
            // If character not yet in positions array, add it to matrix
            if (positions[c - 'a'] == null) {
                charTable[k / 5][k % 5] = c;
                positions[c - 'a'] = new Point(k / 5, k % 5);
                k++;
            }
        }
    }

    // Cleans key: removes non-letters, treats J as I
    private String prepareKey(String key) {
        StringBuilder sb = new StringBuilder();
        for (char c : key.toLowerCase().toCharArray()) {
            if (c == 'j') c = 'i';
            if (c >= 'a' && c <= 'z') sb.append(c);
        }
        return sb.toString();
    }

    // Formats text: J->I, inserts X between doubles, pads end with X
    private String formatText(String text) {
        StringBuilder sb = new StringBuilder();
        char[] letters = prepareKey(text).toCharArray();
        
        for (int i = 0; i < letters.length; i++) {
            char c = letters[i];
            sb.append(c);
            // If next char is same, insert 'x'
            if (i + 1 < letters.length && letters[i + 1] == c) {
                sb.append('x');
            }
        }
        // If odd length, pad with 'x'
        if (sb.length() % 2 != 0) sb.append('x');
        return sb.toString();
    }

    public String encrypt(String text) {
        StringBuilder sb = new StringBuilder();
        String src = formatText(text);

        for (int i = 0; i < src.length(); i += 2) {
            char a = src.charAt(i);
            char b = src.charAt(i + 1);
            
            Point p1 = positions[a - 'a'];
            Point p2 = positions[b - 'a'];
            
            int r1 = p1.row, c1 = p1.col;
            int r2 = p2.row, c2 = p2.col;

            if (r1 == r2) { // Same Row
                c1 = (c1 + 1) % 5;
                c2 = (c2 + 1) % 5;
            } else if (c1 == c2) { // Same Column
                r1 = (r1 + 1) % 5;
                r2 = (r2 + 1) % 5;
            } else { // Rectangle
                int temp = c1;
                c1 = c2;
                c2 = temp;
            }
            sb.append(charTable[r1][c1]).append(charTable[r2][c2]);
        }
        return sb.toString();
    }
    
    // Optional: Helper to visualize the matrix
    public void printMatrix() {
        System.out.println("--- Key Matrix ---");
        for(char[] row : charTable) {
            for(char c : row) System.out.print(c + " ");
            System.out.println();
        }
        System.out.println("------------------");
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter a keyword: ");
            String keyword = sc.next();
            
            PlayfairCipher pf = new PlayfairCipher(keyword);
            pf.printMatrix();

            System.out.print("Enter message to encrypt: ");
            String message = sc.next();
            
            // Note: The logic now automatically handles odd lengths and 'J's
            System.out.println("Encryption: " + pf.encrypt(message));
        }
    }
}