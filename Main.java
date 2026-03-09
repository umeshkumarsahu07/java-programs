package firstprogram;
import java.util.*;
class days
{
public void dayss(int n)
{
switch(n)
{
case 1:
System.out.println("day-1=sunday");
break;
case 2:
System.out.println("day--2=monday");
break;
case 3:
System.out.println("day--3=tuesday");
break;
case 4:
System.out.println("day--4=wednesday");
break;
case 5:
System.out.println("day--5=thrusday");
break;
case 6:
System.out.println("day--6=friday");
break;
case 7:
System.out.println("day--7=saturday");
break;
default:
System.out.println("yam h ham");
break;
}
}
}
class Main
{
public static void main(String u[])
{
Scanner sc=new Scanner(System.in);
System.out.println("enter the number");
int n=sc.nextInt();
days dm=new days();
dm.dayss(n);
}
}
