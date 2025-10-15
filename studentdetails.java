/*
Develop a Java program to create a class Student with
members usn, name, an array credits and an array marks.
Include methods to accept and display details and a
method to calculate SGPA of a student.
*/
import java.util.*;
class student
{
    String name,usn;
    int arr[],credits[];
    void input(String n, String u,int a[], int c[])
    {
        name=n;
        usn=u;
        arr=a;
        credits=c;
    }
    double calc()
    {
        double sum=0,sgpa=0;
        int totalcredits=0;
        for(int i=0;i<arr.length;i++)
        {
            int temp=0;
            if(arr[i]>=90)
                temp=10;
            else if(arr[i]>=80)
                temp= 9;
            else if(arr[i]>=70)
                temp= 8;
            else if(arr[i]>=60)
                temp= 7;
            else if(arr[i]>=50)
                temp= 6;
            else if(arr[i]>=40)
                temp= 5;
            else
                temp=0;
            sum=sum+(temp*credits[i]);
            totalcredits=totalcredits+credits[i];
        }
        sgpa=sum/totalcredits;
        return sgpa;
    }
    void display()
    {
        System.out.println("Name "+name);
        System.out.println("USN "+usn);
        for(int i=0;i<arr.length;i++)
        {
            System.out.println("Marks "+arr[i]);
        }
        System.out.println("Sgpa "+ calc());
    }
    public static void main(String[] args)
    {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter Name and USN");
        String name = in.nextLine();
        String usn = in.next();
        System.out.println("Enter the no of subjects");
        int n=in.nextInt();
        int arr[]=new int[n];
        int credits[]=new int[n];
        System.out.println("Enter marks and credits");
        for(int i=0;i<n;i++)
        {
            arr[i]=in.nextInt();
            credits[i]=in.nextInt();
        }
        student obj=new student();
        obj.input(name,usn,arr,credits);
        obj.display();
    }
}