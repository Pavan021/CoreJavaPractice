import java.util.ArrayList;

public class CollectionsImpl {

    public static void main(String[] args)
    {
        ArrayList<String> arrayList = new ArrayList<String>();

        arrayList.add("A");
        arrayList.add("B");
        arrayList.add(2,"C");

        System.out.println(arrayList.indexOf("B"));

        System.out.println(arrayList.remove("B"));

        for(String x : arrayList)
            System.out.println(x);

        System.out.println(arrayList.isEmpty());
    }

}
