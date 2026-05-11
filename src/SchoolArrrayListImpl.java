import java.util.ArrayList;

public class SchoolArrrayListImpl {
    public static void main(String[] args)
    {
        ArrayList<StudentArrayListImpl> Students = new ArrayList<StudentArrayListImpl>();

        StudentArrayListImpl s1 = new StudentArrayListImpl("Pavan", 001);
        Students.add(s1);

        StudentArrayListImpl s2 = new StudentArrayListImpl("Ramya", 002);
        Students.add(s2);

        StudentArrayListImpl s3 = new StudentArrayListImpl("Bhaskar", 003);
        Students.add(s3);

        StudentArrayListImpl s4 = new StudentArrayListImpl("John", 004);
        Students.add(s4);


        for (StudentArrayListImpl x : Students)
            System.out.println(x.getName()+ " "+ x.getRollNumber());

        if(Students.remove(s4))
            System.out.println("John has been removed !");

        Students.set(2,s1);

        for (StudentArrayListImpl x : Students)
            System.out.println(x.getName()+ " "+ x.getRollNumber());

        Students.clear();
        if(Students.isEmpty())
            System.out.println("School has been shut down!");

    }
}
