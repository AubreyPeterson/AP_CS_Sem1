/*
    Lecture note example - Input!!
*/
import java.util.Scanner;
class LectureInput{
    public static void main(String args[]) {
Scanner sc = new Scanner(System.in);
double item1price = 16.50;
double item2price = 20.50;
double item3price = 15.75;
System.out.println("Here's our menu");
System.out.println("1. 🥐 Croissant - " + item1price);
System.out.println("2. 🧇 Waffles - " + item2price);
System.out.println("3. 🍳 over easy eggs - " + item3price);

//System.out.println(" ");
//System.out.println("whats the name for the order?");
String name = new sc.nextLn();

System.out.println("How many croissants would you like?");
int quant1 = sc.nextInt();
System.out.println("How many Waffles would you like?");
int quant2 = sc.nextInt();
System.out.println("How many over easy eggs would you like?");
int quant3 = sc.nextInt();
double totalitem1 = item1price*quant1;
double totalitem2 = item2price*quant2;
double totalitem3 = item3price*quant3;
double total= totalitem1 + totalitem2 + totalitem3;
double grandtotal = total + tip
System.out.println(" ");
System.out.println("your receipt:");
System.out.println("Croissant - " + totalitem1);
System.out.println("Waffles - " + totalitem2);
System.out.println("Over easy eggs - " + totalitem3);
System.out.print("tip: ");
double tipPercent = sc.nextDouble();
System.out.println("-------------------------------");
System.out.println("Your grandtotal: " + grandtotal );
System.out.println(" ");

double tipPercent = sc.nextDouble();

double tip= total * (tipPercent/100);
	}
}
