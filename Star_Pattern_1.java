/*
Print the pattern
            *   *
            ** **
            *****
            ** **
            *   *
*/

public class Star_Pattern_1 {
    public static void main(String[] args) {

        int n = 5;

        for (int i = 1; i <= n; i++) {

            int stars;

            if (i <= 3) {
                stars = i;
            } else {
                stars = 6 - i;
            }

            // Left stars
            for (int j = 1; j <= stars; j++) {
                System.out.print("*");
            }

            // Middle spaces
            for (int j = 1; j <= 2 * (3 - stars) + 1; j++) {
                System.out.print(" ");
            }

            // Right stars
            for (int j = 1; j <= stars; j++) {
                System.out.print("*");
            }

            System.out.println();
        }
    }
}