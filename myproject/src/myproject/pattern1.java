package myproject;

public class pattern1 {
    public static void main(String[] args) {
        char ch = 'a';
        
        // First half (Upper pyramid)
        for (int i = 1; i <= 5; i++) {
            for (int k = 1; k <= 5 - i; k++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                if (ch <= 'z') {
                    System.out.print(ch + " ");
                    ch++;
                }
            }
            System.out.println();
        }

        // Second half (Lower pyramid)
        for (int i = 1; i <= 5; i++) {
            for (int k = 1; k <= 5 - i; k++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                if (ch <= 'z') {
                    System.out.print(ch + " ");
                    ch++;
                }
            }
            System.out.println(); // Moved outside the inner loop
        }
    }
}
