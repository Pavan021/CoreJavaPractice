public class TypeCasting {
    public static void main(String[] args)
    {

        //Implicit TypeCasting
        byte x = 100;
        int y = x ;      // Compiler

        System.out.println(y);

        char z = 'd';
        int num = z;   // Ascii Value
        System.out.println(num);


        //Explicit Typecasting / Narrowing/ Downcasting

        float a = 3.2789f;
        int b = (int) a;   // Programmer


    }

}
