/*
Print the pattern
        1        1
        12      21
        123    321
        1234  4321
        1234554321

*/

public class Mirror_Triangle_Pattern {
        public static void main(String[] args) {
                int n=5;
                
                for(int i=1; i<=n; i++){
                        //Left numbers
                        for(int j=1; j<=i; j++){
                                System.out.print(j);
                        }
                        //Middle spaces
                        for(int j=1; j<=2*(n-i); j++){
                                System.out.print(" ");
                        }
                        //Right number
                        for(int j=i; j>=1; j--){
                                System.out.print(j);
                        }
                        System.out.println();
                }
        }
}