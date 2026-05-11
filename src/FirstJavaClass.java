public class FirstJavaClass {
    public static void main(String[] args)
    {
        //Single line Comment
        System.out.println("Welcome Back!!!");

        /* Multi line comment

        int firstVariable =10;

        int secondVariable=20;

        System.out.println("First Variable :"+ firstVariable);

        int total = firstVariable+ secondVariable;

        System.out.println("Total:" + total);

        firstVariable = 4;
        System.out.println("First Variable :"+ firstVariable);

        System.out.println("Total :"+ total);

         */

        // DataTypes

        /*
        byte byteMax = 127;
        byte byteMin = -128;

        short MaxShort = 32767;
        short MinShort = -32768;

        int intMax = 2_147_483_647;   // _ Supported post java 7
        int intMin = -2_147_483_648;

        Long longMax = 9_223_372_036_854_775_807L;
        Long longMin = -9_223_372_036_854_775_808L;

        // Float and Double

        float var1 = 3.14F;

        double var2 = 3.7584949;   // d is Optional

        System.out.println(var2);

        char Section ='C';

        boolean isPossible = true;

        System.out.println(isPossible);

         */

        //--------PreIncrement and PostIncrement

        int x = 100;
        int y = x++;
        int z = ++x;

        System.out.println("X:" +x);
        System.out.println("Y:" +y);
        System.out.println("Z:" +z);

        int n1 = 100;
        int n2,n3;

        n2 = ++n1;
        n3 = (n1++ + --n2);

        System.out.println("n1:"+ n1);   // 102
        System.out.println("n2:"+ n2);   // 100
        System.out.println("n3:"+ n3);   // 101 + 100 = 201

        int num = 200;
        System.out.println("n3:"+ ++num);   // 201
        System.out.println("n3:"+ num--);   // 201
        System.out.println("n3:"+ num);     // 200

    }
}
