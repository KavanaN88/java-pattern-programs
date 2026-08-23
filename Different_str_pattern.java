/*
Print the pattern
            **********
            ****  ****
            ***    ***
            **      **
            *        *
            *        *
            **      **
            ***    ***
            ****  ****
            **********

*/

public class Different_str_pattern {

    public static void main(String[] args) {
        int n=5;
        //upper half
        for(int i=n; i>=1; i--) {
            //Left stars
            for(int j=1; j<=i; j++) {
                System.out.print("*");
            }
            //Middle Space
            for(int j=1; j<=2*(n-i); j++){
                System.out.print(" ");
            }
            //Right Stars
            for(int j=1; j<=i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
         //Lower half
        for(int i=1; i<=n; i++) {
            //Left stars
            for(int j=1; j<=i; j++) {
                System.out.print("*");
            }
            //Middle Space
            for(int j=1; j<=2*(n-i); j++){
                System.out.print(" ");
            }
            //Right Stars
            for(int j=1; j<=i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}