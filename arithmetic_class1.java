import java.util.*;
class arithmetic
{
    int add(int a, int b)
    {
        int sum=a+b;
        return sum;
    }
    int sub(int a, int b)
    {
        int diff=a-b;
        return diff;
    }
    int mul(int a, int b)
    {
        int res=a*b;
        return res;
    }
    int div(int a, int b)
    {
        int res=a/b;
        return res;
    }
    public static void main()
    {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the 2 nos");
        int a=in.nextInt();
        int b=in.nextInt();
        arithmetic obj=new arithmetic();
        System.out.println("The sum is "+obj.add(a,b));
        System.out.println("The diff is "+obj.sub(a,b));
        System.out.println("The product is "+obj.mul(a,b));
        System.out.println("The remainder is "+obj.div(a,b));  
    }
} 