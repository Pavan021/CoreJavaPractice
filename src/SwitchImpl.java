public class SwitchImpl {
    public static void main(String[] args)
    {
        int month = 1;
        switch(month){
            case 1 :
            case 2 :
            case 3 :
                System.out.println("Helloo March");    //Hello March
            case 4 :
                System.out.println("Hello April");    //Hello April
                break;
            case 5:
            case 6:
            default:
                System.out.println("No Maches found");
        }
        System.out.println("Out of Switch statement");      //out
    }
}
