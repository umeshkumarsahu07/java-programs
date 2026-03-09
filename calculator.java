package firstprogram;
import java.util.*;

class calc{
	int a,b;
public calc(int a,int b)
{
	this.a=a;
	this.b=b;
}
public void sum(int a,int b)
{
	System.out.println("the sum of a="+a+"and b="+b+"is"+(a+b));
}
public void sub(int a,int b)
{
	System.out.println("the sub of a="+a+"and b="+b+"is"+(a-b));
}
public void mul(int a,int b)
{
	System.out.println("the mul of a="+a+"and b="+b+"is"+(a*b));
}
public void div(int a,int b)
{
	System.out.println("the div of a="+a+"and b="+b+"is"+(a/b));
}
public void mod(int a,int b)
{
	System.out.println("the mod of a="+a+"and b="+b+"is"+(a%b));
}
}


public class calculator 
{
  public static void main(String[] u)
  {
	Scanner sc=new Scanner(System.in);
		System.out.println("enter the number to find the operation");
		int a=sc.nextInt();
		int b=sc.nextInt();
	calc c1=new calc(a,b);
	c1.sum(a, b);
	c1.sub(a, b);
	c1.mul(a,b);
	c1.div(a, b);
	c1.mod(a, b);
  }
}
