/*Define a Calculator class that has two overloaded methods add():
One method takes two integers and returns their sum.

Another method takes two ComplexNumber objects (a class you define with real and imaginary parts) and returns a new ComplexNumber representing their sum.

Demonstrate calling both methods in the main method and display results.
*/
import java.util.*;
class ComplexNumber
{
    int real,imaginary;
    ComplexNumber(int r,int i)
    {
        real=r;
        imaginary=i;
    }
    void display()
    {
        System.out.println(real+" + i"+imaginary);
    }
    ComplexNumber add(ComplexNumber c)
    {
        int r=real+c.real;
        int i=imaginary+c.imaginary;
        ComplexNumber temp=new ComplexNumber(r,i);
        return temp;
    }
    int add(int a,int b)
    {
        return a+b;
    }
    public static void main(String[] args)
    {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter two integers");
        int a=in.nextInt();
        int b=in.nextInt();
        ComplexNumber obj=new ComplexNumber(0,0);
        System.out.println("Sum of integers "+obj.add(a,b));
        System.out.println("Enter real and imaginary part of first complex number");
        int r1=in.nextInt();
        int i1=in.nextInt();
        ComplexNumber c1=new ComplexNumber(r1,i1);
        System.out.println("Enter real and imaginary part of second complex number");
        int r2=in.nextInt();
        int i2=in.nextInt();
        ComplexNumber c2=new ComplexNumber(r2,i2);
        ComplexNumber c3=c1.add(c2);
        System.out.print("Sum of complex numbers ");
        c3.display();
    }
}