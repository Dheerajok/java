class NumberSep{

    // public static void main(String[] args) {
    //     int n=1763;
    //     int q;
    //     int r;
    //     int sum=0;


    //     while(n>0){
    //         r=n%10;
    //         q=n/10;
    //         sum+=r;
    //         n=q;
            
    //     }

    //     System.out.println(sum);


      public static void main(String[] args) {
        int n=121;
        int q;
        int r;
        int temp=10;
        int rev=0;


       for (int i = 0; i < 4; i++) {
        r=n%10;
            q=n/10;
            n=q;
            rev+=r;
            System.out.println(rev);
            rev*=temp;
       }

        System.out.print(rev/10);

        if(rev==n){
          System.out.println("its a palendrome number");
        }else{
          System.out.println("its not a palendrom number");
        }




    }


}