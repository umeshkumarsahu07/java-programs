package firstprogram;
import java.util.*;
class Rest
{   
	Scanner sc=new Scanner(System.in);
	String items[];
	int prices[];
	int n;
	
	public void getname()
	{
		System.out.println("enter the number of food");
		n=sc.nextInt();
		sc.nextLine();
		
		items=new String[n];
		prices=new int[n];
		
		for(int i=0;i<n;i++)
		{
			System.out.println("enter the item name:");
			items[i]=sc.nextLine();
			
			System.out.println("\n enter the price:");
			prices[i]=sc.nextInt();
			sc.nextLine();
			
		}
		
	}
	public void display()
	{
		System.out.println("the items and prices are:");
		for(int i=0;i<n;i++)
		{
			System.out.println((i+1)+":"+items[i]+"--"+prices[i]);
		}
		
	}
}


public class RestaurantBillingSyatem 
  {
	public static void main(String[] u)
	{
		Scanner sc=new Scanner(System.in);
		Rest r=new Rest();
		r.getname();
		r.display();
		
		System.out.println("select the item sir/ma'am");
		int item=sc.nextInt();
		System.out.println("ara yar quantity toh dalo ji:");
		int quantity=sc.nextInt();
		
		int total=r.prices[item-1]*quantity;
		float gst=total*0.05f;
		float finalbill=total+gst;
		System.out.println("choosed item:"+r.items[item-1]+"total:"+total+"\ngst:"+gst+"\nfinalbill:"+finalbill);
	}
}
