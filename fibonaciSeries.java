import java.util.Scanner;

public class fibonaciSeries {
    public static void main(String args[]){

        // Scanner scanner = new Scanner(System.in);
        int i=0;
        int a=0,b=1,temp;
        

        // do {
            
        //     temp=a+b;
        //     System.out.println(a);
        //     a=b;
        //     b=temp;
        //     i++;

            
        // } while (i<10);


        for (int j = 0; j < 10; j++) {

            b=a+b;

            System.out.println(a);
            a=b;

            
        }

    }
}
