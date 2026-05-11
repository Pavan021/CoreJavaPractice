public class LoopImpl {
    public static void main(String[] args) {
        /*
        int a = 10;
        while (a < 20) {
            System.out.println("Hello");
            a++;
        }

         */
    /*
        int b = 20;
        int c = 30;
        while(b<c)
            int d = 200;          should not be declaration without Curly braces
     */

        /*
        final int x=10,y=20;

        while(x<y)
            System.out.println("Printing");
        System.out.println("Waiting!");              UnReachable Statement

         */

        //For Loop
/*
        for(System.out.println("Hi"); a<=10; a++)        //Valid
            System.out.println("Hello");

        for(i=10;;System.out.println("hii"))            // Valid and Infinite loop
            System.out.println("Hellooo");

*/
        // For Vs Fo each loop
        /*
        int[] arr = {10,20,30,40};
        for (int a = 0; a < arr.length; a++ )
            System.out.println("number is "+ arr[a]);

        for(int x : arr)                // for Each loop
            System.out.println(x);

         */

        // Switch Statement
        int month1 =10;
        switch(month1){
            case 1 :
                System.out.println("jan");
                break;
            case 2 :
                System.out.println("feb");
                break;
            default :
                System.out.println("No months found");
        }

        int month =10;
        switch(month){
            case 1 :
                System.out.println("jan");
                break;
            case 2 :
                System.out.println("feb");
                break;
            default :
                System.out.println("No months found");
        }







    }
}
