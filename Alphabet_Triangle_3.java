/*
Print the pattern
            E 
            D E 
            C D E 
            B C D E 
            A B C D E
*/

public class Alphabet_Triangle_3 {

    public static void main(String[] args) {
        for(int i=1; i<=5; i++){
            for(int j=5-i+1; j<=5; j++){
                System.out.print((char)('A' + j - 1) + " ");
            }
            System.out.println();
        }
    }
}
