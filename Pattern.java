public class Pattern {

    public static void main(String[] args) {



        // int n = 5;

        // for (int i = 1; i <= n; i++) {

        //     // printing spacesddd
        //     for (int j = 1; j <= n - i; j++) {
        //         System.out.print(" ");
        //     }

        //     // printing numbers of 1st half
        //     for(int j=i;j >=1;j--){
        //         System.out.print(j + " ");
        //     }

        //     // printing numbers of 2nd half
        //     for(int j=2;j<=i;j++){
        //         System.out.print(j + " ");
        //     }
        //     System.out.println();
        // }



        /*
         * Output:
         *     1 
         *    2 1 2 
         *   3 2 1 2 3 
         *  4 3 2 1 2 3 4 
         * 5 4 3 2 1 2 3 4 5 
         */



        // int n = 5;

        // for (int i = 1; i <= 5; i++) {

        //     //printing spaces
        //     for (int j=1;j<=n-i;j++){
        //         System.out.print(" ");
        //     }

        //     for (int j = 1; j <= i; j++) {
        //        System.out.print(i + " ");
        //     }
        //     System.out.println();

        // }


        /*
         * Output:
         *     1 
         *    2 2 
         *   3 3 3 
         *  4 4 4 4 
         * 5 5 5 5 5 
         */



        // int n=5;

        // for (int i = 1; i <=n; i++) {

        // //printing spaces
        // for (int j=1;j <=n-i;j++){
        // System.out.print(" ");
        // }

        // //printing stars
        // for (int j = 1; j <= n; j++) {
        // System.out.print("*");
        // }
        // System.out.println();

        // }

        /*
         * Output:
         *****
         *****
         *****
         *****
         *****
         * 
         * 
         */

        // int n = 4;

        // for (int i = 1; i <= n; i++) {

        // //printing stars first
        // for (int j = 1; j <= i; j++) {
        // System.out.print("*");
        // }

        // //printing spaces
        // int s=2*(n-i);
        // for(int j=1;j<=s;j++){
        // System.out.print(" ");
        // }

        // //printing stars again
        // for (int j = 1; j <= i; j++) {
        // System.out.print("*");
        // }
        // System.out.println();

        // }

        // for (int i = n; i > 0; i--) {

        // //printing stars first
        // for (int j=i; j>0; j--){
        // System.out.print("*");
        // }

        // //printing spaces
        // int s=2*(n-i);
        // for(int j=1;j<=s;j++){
        // System.out.print(" ");
        // }

        // //printing stars again
        // for (int j = i; j > 0; j--) {
        // System.out.print("*");
        // }
        // System.out.println();

        // }

        /*
         * 
         * //output
         * 
         * *
         ** **
         *** ***
         ********
         ********
         *** ***
         ** **
         * *
         * 
         * 
         */

        // for (int i = 0; i < 5; i++) {

        // for (int j = 0; j <= i; j++) {
        // int n = i + j;
        // if (n % 2 == 0) {
        // System.out.print(1);
        // } else {
        // System.out.print(0);
        // }
        // n++;
        // }
        // System.out.println();

        // }

        /*
         * Output:
         * 1
         * 01
         * 101
         * 0101
         * 10101
         */

        // int number=1;

        // for(int i =0;i<5;i++){

        // for(int j=0;j<=i;j++){
        // System.out.print(number + " ");
        // number++;

        // }
        // System.out.println();

        // }

        /*
         * 
         * 1
         * 2 3
         * 4 5 6
         * 7 8 9 10
         * 11 12 13 14 15
         * 
         */

        // int n = 5; // Number of rows for the pattern

        // for (int i = 0; i <= n-1; i++) {

        // for (int j = 1; j <= n-i; j++) {
        // System.out.print(j);
        // }
        // System.out.println();

        // }

        /*
         * Output:
         * 
         * 1
         * 12
         * 123
         * 1234
         * 12345
         * 
         */

        // for (int i = 1; i <= 5; i++) {

        // for (int j = 1; j <= i; j++) {
        // System.out.print(j);
        // }
        // System.out.println("");

        // }

        /*
         * 1
         * 12
         * 123
         * 1234
         * 12345
         */

        // for (int i = 3; i > 0; i--) {

        // for (int j = 0; j < i; j++) {
        // if (i == 1) {
        // System.out.print("*");
        // } else {
        // System.out.print(" ");
        // }

        // }

        // for (int j = 0; j < (4 - i); j++) {
        // System.out.print("*");
        // }
        // System.out.println("");

        // }

        /*
         * Output:
         *
         **
         ***
         ****
         */

        // for (int i = 4; i > 0; i--) {

        // for (int j = 0; j < i; j++) {
        // System.out.print("*");
        // }
        // System.out.println("");

        // }

        /*
         * 
         * Output:
         ****
         ***
         **
         *
         */

        // for (int i = 1; i < 6; i++) {

        // for (int j = 0; j < i; j++) {
        // System.out.print("*");
        // }
        // System.out.println("");

        // }

        /*
         * Output:
         *
         **
         ***
         ****
         *****
         */

        // for (int i = 0; i < 5; i++) {

        // for (int j = 0; j < 7; j++) {
        // if (i == 0 || i == 4 || j == 0 || j == 6) {
        // System.out.print("*");
        // } else {
        // System.out.print(" ");
        // }

        // }
        // System.out.println("");

        /*
         * output
         *******
         * *
         * *
         * *
         *******
         */

        // }

        // for (int i = 0; i < 5; i++) {

        // for (int j=0;j < 7;j++){
        // System.out.print("*");
        // }
        // System.out.println("");

        // /*
        // output
        // *******
        // *******
        // *******
        // *******
        // *******
        // */

        // }

    }

}
