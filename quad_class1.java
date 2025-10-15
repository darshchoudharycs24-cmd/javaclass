import java.util.*;
class quadratic
{
    void calcroots(int a, int b,int c)
    {
        if(a==0 && b==0)
        {
            System.out.println("No roots");
            return;
        }
        if(a==0)
        {
            // linear equation bx + c = 0 => x = -c/b
            double root = -((double)c)/b;
            System.out.println("Single root = " + root);
            return;
        }

        double A = a;
        double B = b;
        double C = c;
        double d = B*B - 4*A*C;
        if (d == 0)
        {
            double root = -B/(2*A);
            System.out.println("Equal root = " + root);
        }
        else if (d > 0)
        {
            double r1 = (-B + Math.sqrt(d)) / (2*A);
            double r2 = (-B - Math.sqrt(d)) / (2*A);
            System.out.println("Root 1 = " + r1);
            System.out.println("Root 2 = " + r2);
        }
        else
        {
            double real = -B/(2*A);
            double imag = Math.sqrt(-d)/(2*A);
            System.out.println("Imag Root 1 = " + real + " + i" + imag);
            System.out.println("Imag Root 2 = " + real + " - i" + imag);
        }
    }
    public static void main()
    {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the coefficients a b c:");
        int a=in.nextInt();
        int b=in.nextInt();
        int c=in.nextInt();
        quadratic obj=new quadratic();
        obj.calcroots(a,b,c);
    }
} 