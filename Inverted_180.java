/*
Print the pattern
   *
  **
 ***
****

*/


public class Inverted_180 {

    public static void main(String[] args) {
        for(int i=1; i<=4; i++){
            //Print space
            for(int j=1; j<=4-i; j++){ 
                System.out.print("  ");
            }
            for(int j=1; j<=i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}